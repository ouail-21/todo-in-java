plugins {
    application
    id("org.openjfx.javafxplugin") version "0.1.0"
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("com.google.code.gson:gson:2.11.0")
}

javafx {
    version = "25"
    modules("javafx.controls")
}

application {
    mainClass = "Main"
    applicationDefaultJvmArgs = listOf("--enable-native-access=javafx.graphics")
}
