plugins {
    `config-publish`
}

project.group = "${rootProject.group}.paper.loader"

dependencies {
    api(libs.relocator)
    api(libs.jspecify)
    api(libs.asm)
}