plugins {
    `java-plugin`
}

rootProject.group = "com.ryderbelserion.masher"
rootProject.version = "1.1.0"

tasks.register("publishLocally") {
    description = "Publishes the library to the local repository!"
    group = "masher"

    dependsOn(subprojects.filter { !it.name.contains("example") }.map { it.tasks.matching { task -> task.name == "publishToMavenLocal" } })
}

tasks.register("publish") {
    description = "Publishes the library to the remote repository!"
    group = "masher"

    dependsOn(subprojects.filter { !it.name.contains("example") }.map { it.tasks.matching { task -> task.name == "publish" } })
}