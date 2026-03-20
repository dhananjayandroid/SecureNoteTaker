pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "DynamicApp"
include(":app")
include(":core:design")
include(":core:network")
include(":core:security")
include(":core:logging")
include(":core:data")
include(":feature:authentication")
include(":feature:smartfeatures")
