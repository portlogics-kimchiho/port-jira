tasks.named<Jar>("jar") {
    enabled = true
}

tasks.matching { it.name == "bootJar" }.configureEach {
    enabled = false
}

dependencies {
}
