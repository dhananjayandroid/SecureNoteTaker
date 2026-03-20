package com.dynamic.data.di;

import android.content.Context;
import com.dynamic.data.local.NoteDatabase;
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
public final class DataModule_ProvideNoteDatabaseFactory implements Factory<NoteDatabase> {
  private final Provider<Context> contextProvider;

  private final Provider<byte[]> dbKeyProvider;

  public DataModule_ProvideNoteDatabaseFactory(Provider<Context> contextProvider,
      Provider<byte[]> dbKeyProvider) {
    this.contextProvider = contextProvider;
    this.dbKeyProvider = dbKeyProvider;
  }

  @Override
  public NoteDatabase get() {
    return provideNoteDatabase(contextProvider.get(), dbKeyProvider.get());
  }

  public static DataModule_ProvideNoteDatabaseFactory create(Provider<Context> contextProvider,
      Provider<byte[]> dbKeyProvider) {
    return new DataModule_ProvideNoteDatabaseFactory(contextProvider, dbKeyProvider);
  }

  public static NoteDatabase provideNoteDatabase(Context context, byte[] dbKey) {
    return Preconditions.checkNotNullFromProvides(DataModule.INSTANCE.provideNoteDatabase(context, dbKey));
  }
}
