package com.dynamic.network;

import android.content.Context;
import com.dynamic.data.local.NoteDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import okhttp3.Interceptor;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class NetworkModule_ProvideMockInterceptorFactory implements Factory<Interceptor> {
  private final Provider<Context> contextProvider;

  private final Provider<NoteDao> noteDaoProvider;

  public NetworkModule_ProvideMockInterceptorFactory(Provider<Context> contextProvider,
      Provider<NoteDao> noteDaoProvider) {
    this.contextProvider = contextProvider;
    this.noteDaoProvider = noteDaoProvider;
  }

  @Override
  public Interceptor get() {
    return provideMockInterceptor(contextProvider.get(), noteDaoProvider.get());
  }

  public static NetworkModule_ProvideMockInterceptorFactory create(
      Provider<Context> contextProvider, Provider<NoteDao> noteDaoProvider) {
    return new NetworkModule_ProvideMockInterceptorFactory(contextProvider, noteDaoProvider);
  }

  public static Interceptor provideMockInterceptor(Context context, NoteDao noteDao) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideMockInterceptor(context, noteDao));
  }
}
