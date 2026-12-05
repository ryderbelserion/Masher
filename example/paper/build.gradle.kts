plugins {
    `paper-plugin`
}

project.group = "${rootProject.group}.paper"

dependencies {
    implementation(project(":loader"))
}

tasks {
    shadowJar {
        archiveFileName.set("masher.jarinjar")
    }
}