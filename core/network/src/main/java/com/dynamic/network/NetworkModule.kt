package com.dynamic.network

import android.content.Context
import com.dynamic.data.local.NoteDao
import com.dynamic.data.local.NoteEntity
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Protocol
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody
import org.json.JSONArray
import org.json.JSONObject
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import java.io.InputStream
import javax.inject.Singleton
import okio.Buffer

@InstallIn(SingletonComponent::class)
@Module
object NetworkModule {

    @Provides
    @Singleton
    fun provideMockInterceptor(
        @ApplicationContext context: Context,
        noteDao: NoteDao
    ): Interceptor {
        return Interceptor { chain ->
            val request = chain.request()
            val path = request.url.encodedPath
            val method = request.method

            if (method == "POST" && path.contains("add_note")) {
                val copy = request.newBuilder().build()
                val buffer = Buffer()
                copy.body?.writeTo(buffer)
                val bodyStr = buffer.readUtf8()
                
                try {
                    val noteJson = JSONObject(bodyStr)
                    val idStr = noteJson.optString("id", "")
                    val id = idStr.toIntOrNull() ?: 0
                    val entity = NoteEntity(
                        id = id,
                        content = noteJson.optString("content", ""),
                        title = noteJson.optString("title", ""),
                        tag = noteJson.optString("tag", ""),
                        color = noteJson.optString("color", "")
                    )
                    runBlocking {
                        noteDao.insertNote(entity)
                    }
                } catch (e: Exception) { }

                return@Interceptor Response.Builder()
                    .code(200)
                    .message("OK")
                    .request(request)
                    .protocol(Protocol.HTTP_1_1)
                    .body("{}".toResponseBody(null))
                    .build()
            }

            val fileName = when {
                path.contains("flow/") -> {
                    val journey = path.substringAfterLast("/")
                    "${journey}_flow.json"
                }
                path.contains("screen/") -> {
                    val screenId = path.substringAfterLast("/")
                    "${screenId}.json"
                }
                else -> "default.json"
            }

            var jsonString = try {
                val inputStream: InputStream = context.assets.open("json/$fileName")
                inputStream.bufferedReader().use { it.readText() }
            } catch (e: Exception) {
                "{}"
            }

            if (fileName == "dashboard.json") {
                try {
                    val allNotes = noteDao.getAllNotes()
                    val dashboardObj = JSONObject(jsonString)
                    val components = dashboardObj.optJSONArray("components")
                    if (components != null) {
                        for (i in 0 until components.length()) {
                            val comp = components.getJSONObject(i)
                            if (comp.optString("type") == "note_list") {
                                val itemsArray = JSONArray()
                                allNotes.forEach { note -> 
                                    val noteObj = JSONObject()
                                    noteObj.put("id", note.id)
                                    noteObj.put("content", note.content)
                                    noteObj.put("title", note.title)
                                    noteObj.put("tag", note.tag)
                                    noteObj.put("color", note.color)
                                    itemsArray.put(noteObj)
                                }
                                comp.put("items", itemsArray)
                            }
                        }
                    }
                    jsonString = dashboardObj.toString()
                } catch (e: Exception) { }
            }

            Response.Builder()
                .code(200)
                .message("OK")
                .request(request)
                .protocol(Protocol.HTTP_1_1)
                .body(jsonString.toResponseBody(null))
                .addHeader("content-type", "application/json")
                .build()
        }
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(mockInterceptor: Interceptor): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(mockInterceptor)
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://fake.api/")
            .client(okHttpClient)
            .addConverterFactory(MoshiConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): ApiService {
        return retrofit.create(ApiService::class.java)
    }
}
