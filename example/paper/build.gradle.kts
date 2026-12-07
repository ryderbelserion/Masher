plugins {
    `paper-plugin`
}

project.group = "${rootProject.group}.paper"

dependencies {
    compileOnly(project(":loader"))
    compileOnly(libs.laser.paper)
}

tasks {
    shadowJar {
        archiveFileName.set("masher.jarinjar")
    }
}