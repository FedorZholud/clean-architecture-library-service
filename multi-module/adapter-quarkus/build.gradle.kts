plugins {
    kotlin("jvm")
    kotlin("plugin.jpa") version "2.2.21"
    id("io.quarkus") version "3.30.8"
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(project(":application-core"))

    implementation(enforcedPlatform("io.quarkus.platform:quarkus-bom:3.30.8"))

    implementation("io.quarkus:quarkus-kotlin")
    implementation("io.quarkus:quarkus-rest-jackson")
    implementation("io.quarkus:quarkus-hibernate-validator")
    implementation("io.quarkus:quarkus-hibernate-orm")
    implementation("io.quarkus:quarkus-liquibase")
    implementation("io.quarkus:quarkus-messaging-kafka")

    implementation("io.quarkus:quarkus-jdbc-h2")

    testImplementation("io.quarkus:quarkus-junit5")
    testImplementation("io.rest-assured:rest-assured")
}