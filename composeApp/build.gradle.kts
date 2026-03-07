import org.jetbrains.compose.desktop.application.dsl.TargetFormat
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

kotlin {
    js {
        browser {
            binaries.executable()
            webpackTask {
                // This ensures your bundled JS is named correctly
                mainOutputFileName = "wordle-helper.js"
            }
        }

    }

    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser()
        binaries.executable()
    }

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

// Ensure resources (manifest, icons, html) are copied to the distribution folder
tasks.named<Copy>("jsProcessResources") {
    val distributionDir = layout.buildDirectory.dir("dist/js/developmentExecutable")
    into(distributionDir)
}

// This forces the copy task to run when you build the distribution
tasks.named("jsBrowserDevelopmentExecutableDistribution") {
    dependsOn("jsProcessResources")
}