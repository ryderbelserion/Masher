plugins {
    `config-publish`
    `velocity-plugin`
}

project.group = "${rootProject.group}.velocity"

dependencies {
    implementation(project(":loader"))
}

tasks {
    runVelocity {
        version(libs.versions.velocity.get())
    }
}