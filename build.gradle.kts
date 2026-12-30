plugins {
  java
  id("xyz.jpenilla.run-paper") version "3.2.0"
}

tasks {
  runServer {
    minecraftVersion("26.4.1")
  }
}

repositories {
  maven(url = "https://repo.papermc.io/repository/maven-public/") {
    name = "papermc"
  }

  maven("https://repo.helpch.at/releases/")
}

dependencies {
  compileOnly("io.papermc.paper:paper-api:26.4.1.build.+")
  compileOnly("me.clip:placeholderapi:2.12.3")
}

java {
  toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}