import org.gradle.api.tasks.JavaExec
import java.io.File

plugins {
    application
}

repositories {
    mavenCentral()
}

val javaFxVersion = "22.0.1"
val platform = "linux"  

dependencies {
    implementation("org.openjfx:javafx-controls:$javaFxVersion:$platform")
    implementation("org.openjfx:javafx-graphics:$javaFxVersion:$platform")
    implementation("org.openjfx:javafx-base:$javaFxVersion:$platform")

    implementation("org.apache.commons:commons-text:1.12.0")
}

application {
    mainClass.set("org.chess.client.Client")
}

tasks.named<JavaExec>("run") {
    val jfxModules = listOf("javafx.controls", "javafx.graphics", "javafx.base")

    val jfxJars = configurations.runtimeClasspath.get()
        .filter { it.name.contains("javafx") }

    jvmArgs(
        "--module-path", jfxJars.joinToString(File.pathSeparator),
        "--add-modules", jfxModules.joinToString(",")
    )
}
