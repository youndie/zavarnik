rootProject.name = "zavarnik"

pluginManagement {
    repositories {
        // First, and filtered: an error from any repository in front of it (Central answers GitHub
        // runners 429) fails the plugin lookup as "was not found", with no status code, though the
        // plugin is right here. See sborka's docs/migration.md.
        // Written out by hand, and it has to be: `pluginManagement` is evaluated before any settings
        // plugin is applied — including the sborka one, which is fetched through it.
        maven("https://reposilite.kotlin.website/snapshots") {
            name = "wip-snapshots"
            content { includeGroupByRegex("io\\.github\\.youndie.*") }
        }
        gradlePluginPortal()
        mavenCentral()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
    // Repositories with content filters, the shared `wip` catalog, and the check that this
    // repository's `.editorconfig` is the one the rest of the portfolio uses.
    id("io.github.youndie.sborka.settings") version "0.5.0.153"
}

include(":zavarnik-gradle-plugin")
include(":zavarnik-runner")
