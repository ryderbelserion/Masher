plugins {
    id("shadow-plugin")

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
    build {
        dependsOn(shadowJar)
    }

    runVelocity {
        version(libs.versions.velocity.get())
    }
}