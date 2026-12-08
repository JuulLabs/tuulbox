enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

rootProject.name = "tuulbox"

pluginManagement {
    repositories {
        google()
        gradlePluginPortal()
    }
}

include(
    "collections",
    "coroutines",
    "functional",
    "temporal",
    "test",
    "encoding",
)
