plugins {
    kotlin("jvm") version "2.1.10"
    id("io.github.tiktok.knit.plugin") version "0.1.4"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    implementation("io.github.tiktok.knit:knit-android:$0.1.4")
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(21)
}