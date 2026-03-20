# Dynamic App - Architecture & Integration Context

**DO NOT MODIFY THE CORE ARCHITECTURE WITHOUT UNDERSTANDING THIS DOCUMENT.**
This guide serves as the foundation for any AI or developer working on expanding this application.

## 1. High-Level Architecture
This Android app is a entirely **Server-Driven UI (SDUI)** application utilizing the **MVI (Model-View-Intent)** architecture built entirely in Jetpack Compose. 

The structure is highly modularized using Hilt for Dependency Injection:
- `app`: The thin application layer. Contains `DynamicViewModel`, `MainActivity`, and DI bindings. It orchestrates submodules but contains no actual UI components.
- `core:data`: Handles local encrypted database persistence (Room + SQLCipher).
- `core:design`: Holds the predefined Jetpack Compose UI components (`DynamicComponents.kt`) and `Theme`/`SettingsManager`.
- `core:network`: Houses Retrofit `ApiService` and a stateful `MockInterceptor` that mimics a backend server by reading JSON configurations.
- `core:security`: Houses root/tamper detection, screen-capture blocking logic, and overarching security checks.
- `core:logging`: Wraps `Timber` for safe analytics and log filtering.
- `feature:authentication`: Houses `AuthManager` with `EncryptedSharedPreferences` for PIN logging, and `BiometricPrompt` flows.
- `feature:smartfeatures`: Contains AI algorithms like `SmartManager` for auto-tagging and auto-coloring notes.

## 2. Server-Driven UI Routing
The entire UI and navigation are dictated by JSON configurations dynamically parsed at runtime.

### API Contract (`ApiService.kt`)
- `GET /flow/{journey}`: Retrieves the flow map for an overarching journey (e.g. `auth_flow`, `main_flow`). The JSON contains `start_destination` and `transitions`.
- `GET /screen/{id}`: Retrieves the layout definition for a specific screen (e.g. `login`, `dashboard`, `add_note`, `settings`).

### `MockInterceptor` (The Backend)
For this MVP, the `MockInterceptor` serves as a local mock backend. It intercepts Retrofit requests and reads static `.json` files from `app/src/main/assets/json/`. 
**Important Integration Note**: To add a new screen, create `<your_screen>.json` in the assets folder. The interceptor generically maps `/screen/<id>` to `<id>.json` natively. 

### Jetpack Compose Mapper (`ComponentRegistry.kt`)
JSON payload `components` arrays are dynamically reduced to UI composables.
- Supported JSON Types: `"text"`, `"text_field"`, `"button"`, `"password"`, `"note_list"`.
- If you add a new JSON type, you MUST expand `ComponentRegistry.kt` and write the composable in `core:design/DynamicComponents.kt`.

## 3. MVI State Management (`DynamicViewModel.kt`)
All user actions flow through `DynamicViewModel` asynchronously to maintain single-source-of-truth state.

- **ViewState (`DynamicState`)**: Contains `isLoading`, `jsonContent`, `error`, and `themeMode`.
- **ViewIntent (`DynamicIntent`)**: Represents user actions (e.g. `InitFlow`, `ActionTriggered`).
- **ViewEffect (`DynamicEffect`)**: One-time UI events (e.g. `ShowAuthPrompt`).

When `DynamicScreen` emits an action (e.g. from `button(action="...")`), the ViewModel receives it via `processIntent(DynamicIntent.ActionTriggered(action))` and routes transitions according to the currently loaded flow JSON config.

## 4. Banking-Grade Security Constraints
Modifying data handling requires adherence to the strict security rules implemented:
1. **Encrypted Persistence**: All notes are saved to a Room database encrypted by **SQLCipher** in `core:data`. The encryption passphrase (`SupportFactory`) is bound securely.
2. **Local Preferences**: Sensitive variables (Auth state, PIN fallback) are saved in `EncryptedSharedPreferences` inside `AuthManager.kt`.
3. **Biometrics**: `MainActivity` uses `androidx.biometric.BiometricPrompt`. Unlocking delegates intent `ACTION_AUTH_SUCCESS`.
4. **Environment Constraints**: The app explicitly blocks running on Rooted/Jailbroken devices via `SecurityManager` and flags the Activity `FLAG_SECURE` to block screenshots/recording.

## 5. Adding New Features (Workflow)
To add a new flow to the app without breaking it:
1. **JSON Specs**: Create the layout config `new_screen.json` in `assets/json/`.
2. **JSON Route**: Create or update a flow map `new_journey_flow.json` holding the transition logic map.
3. **VM Processing**: Add unique `ACTION_*` interception handlers in `DynamicViewModel.handleAction` if native Kotlin code execution is required (like hitting a new API POST endpoint or calculating AI logic).
4. **UI Additions**: Add any missing JSON Component mappings to `ComponentRegistry.kt` and `core:design`.
