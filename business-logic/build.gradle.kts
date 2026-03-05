
plugins {
    id("java-library")
    id("org.jetbrains.kotlin.jvm") version "1.7.0"
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(21))
}

dependencies {
    implementation("org.apache.commons:commons-lang3:3.9")
}