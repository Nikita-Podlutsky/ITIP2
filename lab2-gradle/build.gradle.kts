plugins {
    id("java")
    application
    id("com.github.johnrengelman.shadow") version "8.1.1"
}

group = "org.example"
version = "1.0-SNAPSHOT"

application {
    mainClass = "org.example.Main"
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(project(":string-utils"))
    implementation("org.apache.commons:commons-lang3:3.14.0")
    implementation("org.slf4j:slf4j-api:2.0.9")
    implementation("ch.qos.logback:logback-classic:1.4.11")
    testImplementation(platform("org.junit:junit-bom:5.9.1"))
    testImplementation("org.junit.jupiter:junit-jupiter")
}

tasks.test {
    useJUnitPlatform()
}

tasks.shadowJar {
    manifest {
        attributes(Pair("Main-Class", "org.example.Main"))
    }
}

abstract class PrintInfoTask : DefaultTask() {
    @org.gradle.api.tasks.TaskAction
    fun print() {
        println("======================================")
        println("Это моя первая пользовательская задача!")
        println("Проект: ${project.name}")
        println("Версия Gradle: ${project.gradle.gradleVersion}")
        println("======================================")
    }
}

tasks.register<PrintInfoTask>("printInfo") {
    group = "Custom"
    description = "Выводит информацию о проекте"
}

abstract class GenerateBuildPassportTask : DefaultTask() {
    @get:org.gradle.api.tasks.Input
    abstract val gitCommitHash: org.gradle.api.provider.Property<String>

    @org.gradle.api.tasks.TaskAction
    fun generate() {
        val hash = try {
            val proc = ProcessBuilder("git", "rev-parse", "--short", "HEAD").start()
            proc.inputStream.bufferedReader().readText().trim()
        } catch (e: Exception) { "unknown" }

        val counterFile = project.file("build-counter.txt")
        val buildNumber = if (counterFile.exists())
            counterFile.readText().trim().toIntOrNull() ?: 0
        else 0
        counterFile.writeText((buildNumber + 1).toString())

        val username = System.getenv("USERNAME") ?: System.getenv("USER") ?: "unknown"
        val os = System.getProperty("os.name")
        val javaVersion = System.getProperty("java.version")
        val buildTime = java.time.LocalDateTime.now().toString()

        val resourcesDir = project.file("src/main/resources")
        resourcesDir.mkdirs()
        val passport = resourcesDir.resolve("build-passport.properties")
        passport.writeText(
            """
            build.user=$username
            build.os=$os
            build.java=$javaVersion
            build.time=$buildTime
            build.git.hash=$hash
            build.number=${buildNumber + 1}
            build.greeting=Собрано успешно!
            """.trimIndent()
        )
        println("build-passport.properties сгенерирован")
    }
}

tasks.register<GenerateBuildPassportTask>("generateBuildPassport") {
    group = "Custom"
    description = "Генерирует build-passport.properties"
    gitCommitHash = ""
}

tasks.named("processResources") {
    dependsOn(tasks.named("generateBuildPassport"))
}
