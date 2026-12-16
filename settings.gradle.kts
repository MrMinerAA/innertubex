@file:Suppress("UnstableApiUsage")

pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

val useLocalQuackJS = providers.gradleProperty("useLocalQuackJS").isPresent
val useMavenLocalQuackJS = providers.gradleProperty("useMavenLocalQuackJS").isPresent
require(!(useLocalQuackJS && useMavenLocalQuackJS)) {
    "-PuseLocalQuackJS and -PuseMavenLocalQuackJS are mutually exclusive"
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        if (useMavenLocalQuackJS) {
            mavenLocal { content { includeGroup("com.github.MrMinerAA.quackjs") } }
        } else {
            maven("https://jitpack.io") {
                content { includeGroup("com.github.MrMinerAA.quackjs") }
            }
        }
    }
}

rootProject.name = "innertubex"
if (useLocalQuackJS) {
    includeBuild("../quackjs") {
        dependencySubstitution {
            substitute(module("com.github.MrMinerAA.quackjs:quackjs")).using(project(":"))
        }
    }
}
include(":harness")
