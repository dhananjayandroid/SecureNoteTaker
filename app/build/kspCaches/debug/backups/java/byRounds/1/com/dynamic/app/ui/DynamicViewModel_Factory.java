package com.dynamic.app.ui;

import com.dynamic.auth.AuthManager;
import com.dynamic.design.theme.SettingsManager;
import com.dynamic.network.ApiService;
import com.dynamic.security.SecurityManager;
import com.dynamic.smart.SmartManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class DynamicViewModel_Factory implements Factory<DynamicViewModel> {
  private final Provider<ApiService> apiServiceProvider;

  private final Provider<AuthManager> authManagerProvider;

  private final Provider<SmartManager> smartManagerProvider;

  private final Provider<SecurityManager> securityManagerProvider;

  private final Provider<SettingsManager> settingsManagerProvider;

  public DynamicViewModel_Factory(Provider<ApiService> apiServiceProvider,
      Provider<AuthManager> authManagerProvider, Provider<SmartManager> smartManagerProvider,
      Provider<SecurityManager> securityManagerProvider,
      Provider<SettingsManager> settingsManagerProvider) {
    this.apiServiceProvider = apiServiceProvider;
    this.authManagerProvider = authManagerProvider;
    this.smartManagerProvider = smartManagerProvider;
    this.securityManagerProvider = securityManagerProvider;
    this.settingsManagerProvider = settingsManagerProvider;
  }

  @Override
  public DynamicViewModel get() {
    return newInstance(apiServiceProvider.get(), authManagerProvider.get(), smartManagerProvider.get(), securityManagerProvider.get(), settingsManagerProvider.get());
  }

  public static DynamicViewModel_Factory create(Provider<ApiService> apiServiceProvider,
      Provider<AuthManager> authManagerProvider, Provider<SmartManager> smartManagerProvider,
      Provider<SecurityManager> securityManagerProvider,
      Provider<SettingsManager> settingsManagerProvider) {
    return new DynamicViewModel_Factory(apiServiceProvider, authManagerProvider, smartManagerProvider, securityManagerProvider, settingsManagerProvider);
  }

  public static DynamicViewModel newInstance(ApiService apiService, AuthManager authManager,
      SmartManager smartManager, SecurityManager securityManager, SettingsManager settingsManager) {
    return new DynamicViewModel(apiService, authManager, smartManager, securityManager, settingsManager);
  }
}
