package com.dynamic.data.di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class DataModule_ProvideDatabaseKeyFactory implements Factory<byte[]> {
  @Override
  public byte[] get() {
    return provideDatabaseKey();
  }

  public static DataModule_ProvideDatabaseKeyFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static byte[] provideDatabaseKey() {
    return Preconditions.checkNotNullFromProvides(DataModule.INSTANCE.provideDatabaseKey());
  }

  private static final class InstanceHolder {
    private static final DataModule_ProvideDatabaseKeyFactory INSTANCE = new DataModule_ProvideDatabaseKeyFactory();
  }
}
