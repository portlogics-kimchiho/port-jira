tasks.named<Jar>("jar") {
    enabled = true
}

tasks.matching { it.name == "bootJar" }.configureEach {
    enabled = false
}

dependencies {
    implementation(project(":domain"))

    // --- Spring Boot Starter Web ---
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-actuator")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-data-jdbc")
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    runtimeOnly("org.postgresql:postgresql:42.7.3")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("org.modelmapper:modelmapper:3.2.2")
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.8.6")
}
