plugins {
    kotlin("jvm") version "2.2.20"
    application

    id("org.jetbrains.compose") version "1.10.0-beta01"
    id("org.jetbrains.kotlin.plugin.compose") version "2.2.20"
    id("org.jetbrains.compose.hot-reload") version "1.0.0-rc02"
}

group = "academy.kt"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    google()
}

dependencies {
    testImplementation(kotlin("test"))

    // Compose
    implementation(compose.desktop.currentOs)

    // Required to use Material3 components (Scaffold, Button, Text, etc.)
    implementation("org.jetbrains.compose.material3:material3:1.9.0-beta03")

    // Required to use resources (images, strings, etc.)
    implementation("org.jetbrains.compose.components:components-resources:1.10.0-beta01")

    // Optional: Needed to use lifecycle-aware functions, like collectAsStateWithLifecycle()
    // implementation("org.jetbrains.androidx.lifecycle:lifecycle-runtime-compose:2.9.5")

    // Optional: Needed to use Dispatchers.Main
    // implementation("org.jetbrains.kotlinx:kotlinx-coroutines-swing:1.10.2")
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(22)
}