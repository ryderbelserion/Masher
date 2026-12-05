plugins {
    `config-publish`
    `java-plugin`
}

project.group = "${rootProject.group}.processor"

java {
    sourceSets.named("main").get().resources {
        srcDir("src/ap/resources")
    }

    sourceSets.named("main").get().java {
        srcDir("src/ap/java")
    }
}

dependencies {
    api(libs.gson)
}