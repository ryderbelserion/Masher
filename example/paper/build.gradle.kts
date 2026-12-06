plugins {
    `paper-plugin`
}

project.group = "${rootProject.group}.paper"

dependencies {
    compileOnly(project(":loader"))
    compileOnly(libs.laser.paper)
}

tasks {
    jar {
        archiveFileName.set("masher.jarinjar")
    }
}