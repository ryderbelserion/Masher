plugins {
    `paper-plugin`
}

project.group = "${rootProject.group}.paper"

dependencies {
    implementation(project(":loader"))

    compileOnly(libs.laser.paper)
}

tasks {
    shadowJar {
        archiveFileName.set("masher.jarinjar")
    }
}