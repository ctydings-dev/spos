plugins {
    id("java")
    id("org.springframework.boot") version "3.4.0" // Use your desired Spring Boot version
    id("io.spring.dependency-management") version "1.1.6"
    application
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.jline:jline:4.7.1")
    implementation("org.springframework.boot:spring-boot-starter")
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    implementation("org.hibernate.orm:hibernate-core:7.4.15.Final")
    runtimeOnly("mysql:mysql-connector-java:8.0.33")
    implementation("com.mysql:mysql-connector-j:9.1.0")
    implementation("jakarta.persistence:jakarta.persistence-api:3.2.0")
    // Core Web & REST APIs (@RestController, @GetMapping, etc.)
    implementation("org.springframework.boot:spring-boot-starter-web")

    // Database, JPA & Hibernate (replaces manual Hibernate & Jakarta dependencies)
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")

    // MySQL Driver (managed version by Spring Boot)
    runtimeOnly("com.mysql:mysql-connector-j")

    // Testing (includes JUnit 5, Mockito, Spring Test)
    testImplementation("org.springframework.boot:spring-boot-starter-test")


}

tasks.test {
    useJUnitPlatform()
}
application {
    mainClass.set("org.example.Main") // 2. Specify your fully qualified main class name

    applicationDefaultJvmArgs = listOf("-Dawt.toolkit.name=XToolkit")
}