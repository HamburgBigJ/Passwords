plugins {
    java
    id("xyz.jpenilla.run-paper") version "3.1.0"
    id("com.gradleup.shadow") version "9.6.1"
}

group = "info.cho"
version = "2.6.4"

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/") {
        name = "papermc"
    }
    maven("https://repo.skriptlang.org/releases") {
        name = "skript"
    }
}

val skriptVersion = providers.gradleProperty("sk_version").get()

dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter:5.14.5")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    implementation(project(":passwords-api"))
    compileOnly("io.papermc.paper:paper-api:26.3.build.+")
    compileOnly("com.github.SkriptLang:Skript:$skriptVersion")
}

// Paper loads the plugin from a single JAR.
val apiProject = project(":passwords-api")
tasks.jar {
    from({ apiProject.extensions.getByType<SourceSetContainer>()["main"].output })
}

tasks.runServer {
    downloadPlugins {
        modrinth("skript", skriptVersion)
    }
    minecraftVersion("26.3")
}

runPaper.folia.registerTask()

java {
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
    if (JavaVersion.current() < JavaVersion.VERSION_25) {
        toolchain.languageVersion.set(JavaLanguageVersion.of(25))
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release.set(25)
}

tasks.processResources {
    val props = mapOf("version" to project.version)
    inputs.properties(props)
    filteringCharset = "UTF-8"
    filesMatching("paper-plugin.yml") {
        expand(props)
    }
}

configurations.testImplementation {
    extendsFrom(configurations.compileOnly.get())
}

tasks.test {
    useJUnitPlatform()
}
