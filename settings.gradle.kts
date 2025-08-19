pluginManagement{
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}
rootProject.name = "ktor-yugma"

dependencyResolutionManagement {
    repositories {
        mavenCentral()

        /*maven{
            url = uri("https://oss.sonatype.org/content/repositories/snapshots")
        }*/
    }
    versionCatalogs {
        create("libs") /*{
            /from(files("gradle/libs.versions.toml"))
        }*/
    }

}
