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
    implementation("org.openjfx:javafx-fxml:$javaFxVersion:$platform")
    // implementation(project(":chess-common"))

    implementation("org.apache.commons:commons-text:1.12.0")
}

application {
    mainClass.set("org.chess.client.Client")
}

tasks.named<JavaExec>("run") {
    jvmArgs(
        "--module-path", configurations.runtimeClasspath.get().asPath,
        "--add-modules", "javafx.controls,javafx.fxml,javafx.graphics,javafx.base",
        "--enable-native-access=javafx.graphics"
    )
}
