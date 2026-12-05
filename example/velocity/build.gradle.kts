plugins {
    `velocity-plugin`
}

project.group = "${rootProject.group}.velocity"

dependencies {
    implementation(project(":loader"))

    compileOnly(libs.laser.paper)
}

tasks {
    runVelocity {
        version(libs.versions.velocity.get())
    }
}