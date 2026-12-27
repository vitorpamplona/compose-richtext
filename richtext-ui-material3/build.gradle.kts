import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

plugins {
  id("richtext-kmp-library")
  id("org.jetbrains.dokka")
}

kotlin {
  // iOS for Amethyst's shared UI. Only the pure-Compose modules: the markdown parsers are JVM-only.
  iosArm64()
  iosSimulatorArm64()

  // The browser, for Amethyst's web app. Pure-Compose modules only, for the same reason.
  @OptIn(ExperimentalWasmDsl::class)
  wasmJs {
    browser()
  }

  android {
    namespace = "com.halilibo.richtext.ui.material3"
  }
  sourceSets {
    val commonMain by getting {
      dependencies {
        implementation(compose.runtime)
        implementation(compose.foundation)
        implementation(compose.material3)

        api(project(":richtext-ui"))
      }
    }
    val commonTest by getting

    val androidMain by getting
    val jvmMain by getting
  }
}

// Compose wants an executable to run a web target's UI tests with, and this module has no tests.
tasks.matching { it.name == "checkComposeUiTestConfigurationForWasmJs" }.configureEach { enabled = false }
