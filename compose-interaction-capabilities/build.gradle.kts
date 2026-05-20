@file:Suppress("UnstableApiUsage")

import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.plugin.KotlinSourceSetTree

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.compose)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.android.library)
    alias(libs.plugins.maven.publish)
}

val publishGroupId = "com.composables"
val publishArtifactId = "compose-interaction-capabilities"
val publishVersion = "1.0.0"
val githubUrl = "github.com/composablehorizons/$publishArtifactId"
val projectUrl = "https://github.com/composablehorizons/$publishArtifactId"
val pomName = "Compose Interaction Capabilities"
val pomDescription = "A tiny Compose Multiplatform utility for reading factual interaction capabilities."

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(17)
    }
}

kotlin {
    androidTarget {
        publishLibraryVariants("release", "debug")
        compilerOptions {
            jvmTarget = JvmTarget.JVM_17
        }
        instrumentedTestVariant.sourceSetTree.set(KotlinSourceSetTree.test)
    }

    jvmToolchain(17)
    jvm()

    js {
        browser()
    }

    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser()
    }

    iosArm64()
    iosSimulatorArm64()

    sourceSets {
        commonMain.dependencies {
            implementation(compose.runtime)
        }

        androidMain.dependencies {
            implementation(compose.ui)
        }

        jsMain.dependencies {
            implementation(libs.kotlinx.browser)
        }

        wasmJsMain.dependencies {
            implementation(libs.kotlinx.browser)
        }

        commonTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}

android {
    namespace = "com.composables.interactioncapabilities"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        minSdk = libs.versions.android.minSdk.get().toInt()
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
}

group = publishGroupId
version = publishVersion

mavenPublishing {
    publishToMavenCentral(automaticRelease = true, validateDeployment = false)

    val hasSigningKeys = listOf(
        "signingInMemoryKeyId",
        "signingInMemoryKeyPassword",
        "signingInMemoryKey",
    ).all { propertyName ->
        providers.gradleProperty(propertyName).orNull?.isNotBlank() == true
    }

    if (hasSigningKeys) {
        signAllPublications()
    }

    coordinates(publishGroupId, publishArtifactId, publishVersion)

    pom {
        name.set(pomName)
        description.set(pomDescription)
        url.set(projectUrl)

        licenses {
            license {
                name.set("MIT License")
                url.set("https://$githubUrl/blob/main/LICENSE")
            }
        }

        issueManagement {
            system.set("GitHub Issues")
            url.set("https://$githubUrl/issues")
        }

        developers {
            developer {
                id.set("composablehorizons")
                name.set("Composable Horizons")
                email.set("alex@composables.com")
            }
        }

        scm {
            connection.set("scm:git:$githubUrl.git")
            developerConnection.set("scm:git:ssh://$githubUrl.git")
            url.set("https://$githubUrl/tree/main")
        }
    }
}
