plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

tasks.withType<JavaExec> {
    jvmArgs = listOf(
        "-Dfile.encoding=UTF-8",
        "-Dsun.stdout.encoding=UTF-8",
        "-Dsun.jnu.encoding=UTF-8"
    )
}


tasks.jar.configure {
    manifest {
        attributes(mapOf("Main-Class" to "org.example.Main"))
    }
    configurations["compileClasspath"].forEach { file: File ->
        from(zipTree(file.absoluteFile))
    }
    duplicatesStrategy = DuplicatesStrategy.INCLUDE
}

dependencies {
    implementation("org.postgresql:postgresql:42.7.5")
    implementation("org.projectlombok:lombok:1.18.38")
    compileOnly("org.projectlombok:lombok")
    testImplementation("org.testcontainers:postgresql:1.21.3")
    annotationProcessor("org.projectlombok:lombok:1.18.38")
    implementation("com.fasterxml.jackson.core:jackson-core:2.20.0-rc1")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310:2.6.0")
}

tasks.test {
    useJUnitPlatform()
}