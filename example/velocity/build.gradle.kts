plugins {
    `velocity-plugin`
}

project.group = "${rootProject.group}.velocity"

dependencies {
    implementation(project(":masher-velocity-common", configuration = "shadow"))
    implementation(project(":loader", configuration = "shadow"))

    compileOnly(libs.fusion.velocity)
    compileOnly(libs.laser.paper)
}