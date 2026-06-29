plugins {
    kotlin("jvm") version "1.7.21"
}

group = "kr.terre.prefix"
version = "1.0.1"

repositories {
    maven("https://maven.hqservice.kr/repository/maven-public")
    maven("https://repo.extendedclip.com/content/repositories/placeholderapi/")
}

dependencies {
    compileOnly("org.spigotmc", "spigot-api", "1.17.1-R0.1-SNAPSHOT")
    compileOnly("kr.hqservice", "hqgiftbox-api", "1.0.1-SNAPSHOT")
    compileOnly("me.clip:placeholderapi:2.11.6")

    compileOnly("kr.hqservice", "hqframework-bukkit-core", "1.0.2-SNAPSHOT") {
        exclude("io.papermc.paper")
        exclude("org.spigotmc")
    }
    compileOnly("kr.hqservice", "hqframework-bukkit-command", "1.0.2-SNAPSHOT") {
        exclude("io.papermc.paper")
        exclude("org.spigotmc")
    }
    compileOnly("kr.hqservice", "hqframework-bukkit-inventory", "1.0.2-SNAPSHOT") {
        exclude("io.papermc.paper")
        exclude("org.spigotmc")
    }
    compileOnly("kr.hqservice", "hqframework-bukkit-nms", "1.0.2-SNAPSHOT") {
        exclude("io.papermc.paper")
        exclude("org.spigotmc")
    }

    testImplementation(kotlin("test"))
}

tasks {
    test {
        useJUnitPlatform()
    }
    jar {
        archiveFileName.set("${rootProject.name}-${rootProject.version}.jar")
        destinationDirectory.set(file("C:\\Users\\User\\Desktop\\마크 서버\\마크 자료\\플러그인\\TR플러그인"))
    }
}