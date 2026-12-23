import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeCompiler)

    alias(libs.plugins.detekt)
    alias(libs.plugins.ktlint)
}

detekt {
    config.setFrom(rootProject.files("config/detekt/detekt.yml"))
    buildUponDefaultConfig = true
}

tasks.named("detekt") {
    dependsOn("detektMain")
}

ktlint {
    version = libs.versions.ktlintCli.get()
    filter {
        val buildPath =
            layout.buildDirectory
                .get()
                .asFile.path + File.separator
        exclude { it.file.path.startsWith(buildPath) }
    }
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_11
    }
}
dependencies {
    implementation(project(":shared"))
    // For MyMaterialDynamicTheme, which :shared cannot reach from commonMain.
    implementation(libs.myComposables)

    implementation(libs.androidx.activity.compose)
    implementation(libs.compose.material3)

    implementation(libs.compose.uiToolingPreview)
    debugImplementation(libs.compose.uiTooling)
}

android {
    namespace = "dev.yuyuyuyuyu.mycomposables.example"
    compileSdk {
        version =
            release(
                providers
                    .gradleProperty("sdk.compile")
                    .get()
                    .toInt(),
            ) {
                minorApiLevel =
                    providers
                        .gradleProperty("sdk.compile.minor")
                        .get()
                        .toInt()
            }
    }

    defaultConfig {
        applicationId = "dev.yuyuyuyuyu.mycomposables.example"
        minSdk =
            providers
                .gradleProperty("sdk.min")
                .get()
                .toInt()
        targetSdk =
            providers
                .gradleProperty("sdk.target")
                .get()
                .toInt()
        versionCode = 1
        versionName = "1.0"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}
