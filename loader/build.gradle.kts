plugins {
    `config-publish`
}

project.group = "${rootProject.group}.loader"

dependencies {
    api(libs.relocator)
    api(libs.jspecify)
    api(libs.asm)
}