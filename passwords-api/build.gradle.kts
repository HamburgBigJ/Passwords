plugins {
    `maven-publish`
    `java-library`
}

group = "info.cho"
version = "2.6.3"

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/") {
        name = "papermc"
    }
}

dependencies {
    compileOnlyApi("io.papermc.paper:paper-api:26.3.build.273.+")
}

java {
    withSourcesJar()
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

publishing {
    publications {
        create<MavenPublication>("api") {
            from(components["java"])
            versionMapping {
                usage("java-api") { fromResolutionOf("compileClasspath") }
            }
        }
    }
    repositories {
        maven {
            name = "distribution"
            url = layout.buildDirectory.dir("repository").get().asFile.toURI()
        }
    }
}

tasks.register<Zip>("apiRepositoryZip") {
    dependsOn("publishApiPublicationToDistributionRepository")
    from(layout.buildDirectory.dir("repository"))
    archiveClassifier.set("maven")
}
