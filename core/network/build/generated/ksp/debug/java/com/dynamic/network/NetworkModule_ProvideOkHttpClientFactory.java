package com.dynamic.network;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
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
public final class NetworkModule_ProvideOkHttpClientFactory implements Factory<OkHttpClient> {
  private final Provider<Interceptor> mockInterceptorProvider;

  public NetworkModule_ProvideOkHttpClientFactory(Provider<Interceptor> mockInterceptorProvider) {
    this.mockInterceptorProvider = mockInterceptorProvider;
  }

  @Override
  public OkHttpClient get() {
    return provideOkHttpClient(mockInterceptorProvider.get());
  }

  public static NetworkModule_ProvideOkHttpClientFactory create(
      Provider<Interceptor> mockInterceptorProvider) {
    return new NetworkModule_ProvideOkHttpClientFactory(mockInterceptorProvider);
  }

  public static OkHttpClient provideOkHttpClient(Interceptor mockInterceptor) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideOkHttpClient(mockInterceptor));
  }
}
