plugins {
    `shadow-plugin`
}

project.group = "${rootProject.group}.common"

dependencies {
    compileOnlyApi(libs.fusion.kyori)
    compileOnlyApi(libs.laser.core)
    compileOnlyApi(libs.kyori.api)
}