plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.spring)
    alias(libs.plugins.spring.boot)
}

dependencies {

    // Import the Spring Boot BOM for version management (replaces io.spring.dependency-management)
    implementation(platform(libs.spring.boot.bom))

    implementation(libs.spring.boot.starter.web)
    implementation(libs.springdoc.openapi)
    compileOnly(libs.jakarta.annotation.api)
    implementation(kotlin("reflect"))

    testImplementation(libs.spring.boot.starter.test)
}

kotlin {
    jvmToolchain(21)
    compilerOptions {
        // https://blog.gradle.org/three-kotlin-versions-in-a-gradle-project#4-the-kotlin-language-version-for-your-build-logic
        languageVersion = org.jetbrains.kotlin.gradle.dsl.KotlinVersion.KOTLIN_2_2
    }
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=warn", "-java-parameters")
    }
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
}
