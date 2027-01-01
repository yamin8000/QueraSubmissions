pluginManagement {
    repositories {
        if (settings.extra.has("usingMyket") && settings.extra.get("usingMyket").toString()
                .toBoolean()
        ) {
            maven { url = uri("https://maven.myket.ir/") }
        }
        gradlePluginPortal()
        google()
        mavenCentral()
        maven("https://jitpack.io")
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        if (settings.extra.has("usingMyket") && settings.extra.get("usingMyket").toString()
                .toBoolean()
        ) {
            maven { url = uri("https://maven.myket.ir/") }
        }
        gradlePluginPortal()
        google()
        mavenCentral()
        maven("https://jitpack.io")
    }
}

rootProject.name = "QueraSubmissions"
include("readme")
