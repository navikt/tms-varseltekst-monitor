rootProject.name = "tms-varseltekst-monitor"

pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
        maven(url = uri("https://github-package-registry-mirror.gc.nav.no/cached/maven-release"))
    }
}

include("api")
dependencyResolutionManagement {
    repositories {
        mavenCentral()
        maven("https://github-package-registry-mirror.gc.nav.no/cached/maven-release")
        versionCatalogs {
            create("managed") {
                from("no.nav.tms:tms-dependency-admin:20261126.18.1")
            }
        }
    }
}
