plugins {
    `paper-plugin`
}

project.group = "${rootProject.group}.paper"

dependencies {
    implementation(project(":loader", configuration = "shadow"))
}

tasks {
    shadowJar {
        from(project(":masher-paper-example").tasks.shadowJar.get().archiveFile)
    }
}