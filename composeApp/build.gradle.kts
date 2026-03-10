import org.jetbrains.compose.desktop.application.dsl.TargetFormat
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    kotlin("plugin.serialization") version "2.0.0"

}

kotlin {
    js {
        nodejs()
        browser {
            binaries.executable()
            webpackTask {
                // This ensures your bundled JS is named correctly
                mainOutputFileName = "wordle-helper.js"
            }
        }

    }

//    @OptIn(ExperimentalWasmDsl::class)
//    wasmJs {
//        browser()
//        binaries.executable()
//    }

    sourceSets {
        commonMain.dependencies {
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.ui)
            implementation(libs.compose.components.resources)
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
        }
        val jsMain by getting {
            dependencies {
                // Ensure you have the necessary web dependencies
                implementation(devNpm("webpack-dev-server", "5.0.0"))
                implementation(kotlin("stdlib-js"))
                implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.1")
                implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.1")
            }
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}


val copyExtensionResources by tasks.registering(Copy::class) {
    from("src/jsMain/resources")
    into(layout.buildDirectory.dir("dist/js/developmentExecutable"))
}

// Make sure resources are copied whenever you build the JS
tasks.named("jsDevelopmentExecutableCompileSync") {
    finalizedBy(copyExtensionResources)
}


/*
to build extension run
./gradlew clean :composeApp:jsBrowserDevelopmentExecutableDistribution

to run extension run
web-ext run --source-dir composeApp/build/dist/js/developmentExecutable
 */