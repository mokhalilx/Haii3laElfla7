plugins {
  id("com.android.application")
  id("org.jetbrains.kotlin.android")
}

android {
  namespace = "com.mirfatif.noorulhuda"
  compileSdk = 35

  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
  }

  defaultConfig {
    minSdk = 24
    targetSdk = 35
    applicationId = namespace
    versionCode = 107
    versionName = "v1.07"

    buildConfigField(
        "boolean", "GH_VERSION", if (System.getenv("IS_PS_VERSION") != "true") "true" else "false")
  }

  buildTypes {
    release {
      // Signed with the debug key so a release build installs without a private keystore.
      signingConfig = signingConfigs.getByName("debug")
    }
    debug {
      applicationIdSuffix = ".debug"
      versionNameSuffix = "-debug"
    }
  }

  packaging.jniLibs.useLegacyPackaging = true // Extract JNI libs from APK

  buildFeatures {
    viewBinding = true
    buildConfig = true
  }
}

dependencies {
  implementation(project(path = ":adhan"))

  implementation(libs.time4j.android)

  implementation(libs.androidx.appcompat)
  implementation(libs.androidx.recyclerview)
  implementation(libs.androidx.viewpager)
  implementation(libs.androidx.browser)
  implementation(libs.androidx.room.runtime)
  annotationProcessor(libs.androidx.room.compiler)

  // For Snack bar, TabLayout and BottomSheetDialogFragment.
  // Also includes CoordinatorLayout.
  implementation(libs.google.android.material)

  // To handle hyperlink onClick in TextView
  implementation(libs.better.link.movement.method)

  // To use Iterables for splitting Collections
  implementation(libs.google.guava.android)

  debugImplementation(libs.leakcanary.android)
}

kotlin {
  compilerOptions {
    jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    optIn.add("kotlin.time.ExperimentalTime")
  }
}
