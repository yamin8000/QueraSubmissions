plugins {
    kotlin("jvm") version "2.2.0"
}

group = "io.github.yamin8000.quera"
version = "1.0.0"

dependencies {
    implementation("com.squareup.okhttp3:okhttp:5.5.1")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")
    implementation("org.jsoup:jsoup:1.24.1")
}

kotlin {
    //jvmToolchain(17)
}