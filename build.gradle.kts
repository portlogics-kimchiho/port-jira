plugins {
    kotlin("jvm") version "2.2.10"
    kotlin("plugin.spring") version "2.2.10"
    id("org.springframework.boot") version "3.5.4"
    id("io.spring.dependency-management") version "1.1.7"
    kotlin("kapt") version "2.2.10"
    id("jacoco")
}

repositories {
    mavenCentral()
}

subprojects {
    group = "com.portlogics"
    version = "0.0.1-SNAPSHOT"
    description = "portjira"

    apply(plugin = "kotlin")
    apply(plugin = "kotlin-spring")
    apply(plugin = "org.springframework.boot")
    apply(plugin = "io.spring.dependency-management")
    apply(plugin = "kotlin-kapt")
    apply(plugin = "jacoco")

    java {
        toolchain {
            languageVersion = JavaLanguageVersion.of(21)
        }
    }

    repositories {
        mavenCentral()
    }

    dependencies {
        // Spring
        implementation("org.springframework.boot:spring-boot-starter-web")
        implementation("org.springframework.boot:spring-boot-starter-actuator")
        implementation("org.springframework.boot:spring-boot-starter-jdbc")
        implementation("org.springframework.boot:spring-boot-starter-validation")
        implementation("org.springframework.boot:spring-boot-starter-security")

        // JWT (io.jsonwebtoken)
        implementation("io.jsonwebtoken:jjwt-api:0.11.5")
        runtimeOnly("io.jsonwebtoken:jjwt-impl:0.11.5")
        runtimeOnly("io.jsonwebtoken:jjwt-jackson:0.11.5")

        // Kotlin & Jackson
        implementation("org.jetbrains.kotlin:kotlin-reflect")
        implementation("com.fasterxml.jackson.module:jackson-module-kotlin") // Kotlin 지원

        // Exposed
        implementation("org.jetbrains.exposed:exposed-spring-boot-starter:1.0.0-beta-5")
        implementation("org.jetbrains.exposed:exposed-core:1.0.0-beta-5")
        implementation("org.jetbrains.exposed:exposed-jdbc:1.0.0-beta-5")
        implementation("org.jetbrains.exposed:exposed-kotlin-datetime:1.0.0-beta-5")
        implementation("org.jetbrains.exposed:exposed-dao:1.0.0-beta-5")

        implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.8.12")

        // DB Driver
        runtimeOnly("org.postgresql:postgresql:42.7.3")

        // 유틸 (사용 시에만)
        implementation("org.modelmapper:modelmapper:3.2.2")

        annotationProcessor("org.springframework.boot:spring-boot-configuration-processor")

        // Test
        // SpringBoot test
        testImplementation("org.springframework.boot:spring-boot-starter-test") {
            exclude(group = "org.junit.vintage")
        }
        testImplementation("com.h2database:h2")
        testImplementation("com.ninja-squad:springmockk:4.0.2")

        // Kotest core
        testImplementation("io.kotest:kotest-runner-junit5:6.0.3")
        testImplementation("io.kotest:kotest-assertions-core:6.0.3")
        testImplementation("io.kotest:kotest-assertions-json:6.0.3")
        testImplementation("io.kotest:kotest-assertions-ktor:6.0.3")

        // Kotest Spring extension
        testImplementation("io.kotest:kotest-extensions-spring:6.0.3")
    }

    tasks.withType<Test> {
        useJUnitPlatform()
        finalizedBy("jacocoTestReport")
    }

    tasks.jacocoTestReport {
        dependsOn(tasks.test)

        reports {
            xml.required.set(true)
            html.required.set(true)
        }
    }

    sourceSets.main {
        java.srcDirs("build/generated")
    }
}
