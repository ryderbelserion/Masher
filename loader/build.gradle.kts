plugins {
    `config-publish`
    `shadow-plugin`
}

project.group = "${rootProject.group}.paper.loader"

dependencies {
    api(libs.relocator) {
        isTransitive = false
    }
    api(libs.jspecify)
    api(libs.asm)
}