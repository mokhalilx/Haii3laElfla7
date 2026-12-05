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
    maven { setUrl("https://jitpack.io") }
  }
}

rootProject.name = "NoorUlHuda"

include(":app")

// Prayer time library: git submodule (run `git submodule update --init`).
include(":adhan")

project(":adhan").projectDir = file("adhan-kotlin/adhan")

// The submodule's own build file needs private build logic; use a standalone one instead.
project(":adhan").buildFileName = "../../build-fix/adhan.gradle.kts"
