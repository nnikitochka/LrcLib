plugins {
    kotlin("jvm") version "2.4.10"
}

group = "su.nnedition.lrclib"
version = "1.0"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(21)
}

tasks.test {
    useJUnitPlatform()
}