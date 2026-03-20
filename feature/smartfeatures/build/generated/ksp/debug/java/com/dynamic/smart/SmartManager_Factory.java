package com.dynamic.smart;

import com.dynamic.data.local.NoteDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class SmartManager_Factory implements Factory<SmartManager> {
  private final Provider<NoteDao> noteDaoProvider;

  public SmartManager_Factory(Provider<NoteDao> noteDaoProvider) {
    this.noteDaoProvider = noteDaoProvider;
  }

  @Override
  public SmartManager get() {
    return newInstance(noteDaoProvider.get());
  }

  public static SmartManager_Factory create(Provider<NoteDao> noteDaoProvider) {
    return new SmartManager_Factory(noteDaoProvider);
  }

  public static SmartManager newInstance(NoteDao noteDao) {
    return new SmartManager(noteDao);
  }
}
