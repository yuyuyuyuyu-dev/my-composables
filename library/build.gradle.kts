import dev.detekt.gradle.Detekt
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.kotlinSerialization)
    alias(libs.plugins.vanniktech.mavenPublish)
    alias(libs.plugins.roborazzi)

    alias(libs.plugins.detekt)
    alias(libs.plugins.ktlint)
}

detekt {
    source.setFrom("src")
    config.setFrom(rootProject.files("config/detekt/detekt.yml"))
    buildUponDefaultConfig = true
}

tasks.withType<Detekt>().configureEach {
    val buildPath =
        layout.buildDirectory
            .get()
            .asFile.path + File.separator
    exclude { it.file.path.startsWith(buildPath) }
}

tasks.named("detekt") {
    dependsOn("detektMainJvm", "detektTestJvm", "detektMainAndroid")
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

group = "dev.yuyuyuyuyu"

// The release tag is the only source of the published version, so a release
// cannot go out under a number that disagrees with the tag it was cut from.
version =
    providers
        .gradleProperty("libraryVersion")
        .get()

kotlin {
    jvm()

    iosArm64()
    iosSimulatorArm64()

    js {
        browser()
        binaries.executable()
    }

    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser()
        binaries.executable()
    }

    android {
        namespace = "dev.yuyuyuyuyu.mycomposables.library"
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
        minSdk =
            providers
                .gradleProperty("sdk.min")
                .get()
                .toInt()

        compilerOptions {
            jvmTarget = JvmTarget.JVM_11
        }
        androidResources {
            enable = true
        }
    }

    sourceSets {
        commonMain.dependencies {
            // MyScaffold takes AboutLibraries' `Libs` as a parameter, so the type
            // has to reach callers rather than stay on the runtime classpath.
            api(libs.aboutLibraries.core)

            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.ui)
            implementation(libs.compose.components.resources)
            implementation(compose.materialIconsExtended)
            implementation(libs.aboutLibraries.composeM3)
            implementation(libs.createTypography)
            implementation(libs.navigation3.ui)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
            implementation(libs.compose.uiTest)
        }
        jvmTest.dependencies {
            implementation(compose.desktop.currentOs)
            implementation(libs.roborazzi.composeDesktop)
        }
    }
}

// Generate the resources accessor (Res) under a predictable package.
compose.resources {
    packageOfResClass = "dev.yuyuyuyuyu.mycomposables.generated.resources"
}

// Compose renders through Skia, and its binding is not loaded into the test page
// on the legacy JS target, so every UI test there dies on the first frame with
// `org_jetbrains_skia_Surface__1nMakeRasterN32Premul is not defined`. The same
// tests do run on wasmJs, which is the other half of the web support, and the
// JS target itself is still built and published.
tasks.named("jsBrowserTest") { enabled = false }

mavenPublishing {
    publishToMavenCentral()

    signAllPublications()

    coordinates(group.toString(), "my-composables", version.toString())

    pom {
        name = "MyComposables"
        description = "My personal collection of reusable Composables for Compose Multiplatform."
        inceptionYear = "2026"
        url = "https://github.com/yuyuyuyuyu-dev/my-composables"
        licenses {
            license {
                name = "The Apache License, Version 2.0"
                url = "https://www.apache.org/licenses/LICENSE-2.0.txt"
                distribution = "https://www.apache.org/licenses/LICENSE-2.0.txt"
            }
        }
        developers {
            developer {
                id = "yuyuyuyuyu"
                name = "yu"
                email = "yu@yuyuyuyuyu.dev"
                url = "https://yuyuyuyuyu.dev"
                organization = "yu"
                organizationUrl = "https://yuyuyuyuyu.dev"
            }
        }
        scm {
            url = "https://github.com/yuyuyuyuyu-dev/my-composables"
            connection = "scm:git:git://github.com/yuyuyuyuyu-dev/my-composables.git"
            developerConnection = "scm:git:ssh://git@github.com/yuyuyuyuyu-dev/my-composables.git"
        }
    }
}
