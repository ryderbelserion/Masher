plugins {
    `velocity-plugin`
}

project.group = "${rootProject.group}.velocity"

dependencies {
    implementation(project(":masher-velocity-common"))
    implementation(project(":loader"))

    compileOnly(libs.fusion.velocity)
    compileOnly(libs.laser.paper)
}

tasks {
    runVelocity {
        version(libs.versions.velocity.get())
    }
}