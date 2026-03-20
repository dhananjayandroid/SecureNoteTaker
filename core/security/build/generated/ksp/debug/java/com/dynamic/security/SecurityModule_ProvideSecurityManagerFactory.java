package com.dynamic.security;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class SecurityModule_ProvideSecurityManagerFactory implements Factory<SecurityManager> {
  private final Provider<Context> contextProvider;

  public SecurityModule_ProvideSecurityManagerFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public SecurityManager get() {
    return provideSecurityManager(contextProvider.get());
  }

  public static SecurityModule_ProvideSecurityManagerFactory create(
      Provider<Context> contextProvider) {
    return new SecurityModule_ProvideSecurityManagerFactory(contextProvider);
  }

  public static SecurityManager provideSecurityManager(Context context) {
    return Preconditions.checkNotNullFromProvides(SecurityModule.INSTANCE.provideSecurityManager(context));
  }
}
