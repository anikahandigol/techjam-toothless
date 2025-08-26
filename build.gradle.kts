buildscript {
    repositories {
        mavenCentral()
        google()
    }

    dependencies {
        classpath("io.github.tiktok.knit:knit-plugin:0.1.4")
    }
}

apply(plugin = "io.github.tiktok.knit.plugin")

plugins {
    kotlin("jvm") version "2.1.10"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    implementation("io.github.tiktok.knit:knit:0.1.4")
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(21)
}