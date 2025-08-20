tasks.named<Jar>("jar") {
    enabled = true
}

tasks.matching { it.name == "bootJar" }.configureEach {
    enabled = false
}

dependencies {
    // --- 엔티티/도메인 계층에서 필요한 컴파일타임 어노테이션 ---
    compileOnly("jakarta.persistence:jakarta.persistence-api:3.1.0")
    compileOnly("jakarta.validation:jakarta.validation-api:3.0.2")
    compileOnly("org.springframework.data:spring-data-commons") // Pageable/Sort 등 공용 타입

    // --- QueryDSL (Q타입 생성) ---
    implementation("com.querydsl:querydsl-jpa:5.1.0:jakarta")
    kapt("com.querydsl:querydsl-apt:5.1.0:jakarta")
    kapt("jakarta.annotation:jakarta.annotation-api")
    kapt("jakarta.persistence:jakarta.persistence-api")
}
