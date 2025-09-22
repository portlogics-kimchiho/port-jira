tasks.named<Jar>("jar") {
    enabled = true
}

tasks.matching { it.name == "bootJar" }.configureEach {
    enabled = false
}

dependencies {
    implementation("org.flywaydb:flyway-core:11.13.1")
    runtimeOnly("org.flywaydb:flyway-database-postgresql:11.13.1")
}
