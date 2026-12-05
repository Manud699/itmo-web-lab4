plugins {
    java
    war
}

group = "ru.itmo.web"
version = "1.0-SNAPSHOT"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(17)
    }
}

repositories {
    mavenCentral()
}

dependencies {

    compileOnly("jakarta.platform:jakarta.jakartaee-api:10.0.0")

    implementation("org.springframework:spring-webmvc:6.2.19")
    implementation("org.thymeleaf:thymeleaf-spring6:3.1.7.RELEASE")

    implementation("com.fasterxml.jackson.core:jackson-databind:2.18.2")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310:2.18.2")

    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}

tasks.war {
    archiveFileName = "lab4.war"
}
