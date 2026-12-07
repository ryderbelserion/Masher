plugins {
    id("io.papermc.paperweight.userdev")

    id("shadow-plugin")
}

val libs = extensions.getByType(VersionCatalogsExtension::class.java).named("libs")

repositories {
    maven("https://papermc.io/repo/repository/maven-public")
}

dependencies {
    paperweight.paperDevBundle(libs.findVersion("paper").get().toString())
}