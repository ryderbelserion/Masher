plugins {
    id("shadow-plugin")

    `paper-plugin`
}

project.group = "${rootProject.group}.paper"

dependencies {
    api(project(":loader", configuration = "shadow"))
}

tasks {
    runPaper.folia.registerTask()

    runServer {
        jvmArgs("-Dnet.kyori.ansi.colorLevel=truecolor")
        jvmArgs("-Dcom.mojang.eula.agree=true")

        defaultCharacterEncoding = Charsets.UTF_8.name()

        minecraftVersion(libs.versions.minecraft.get())
    }

    shadowJar {
        from(project(":masher-paper-example").tasks.jar.get().archiveFile)
    }
}