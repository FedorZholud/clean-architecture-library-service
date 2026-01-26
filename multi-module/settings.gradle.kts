plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.8.0"
}
rootProject.name = "library-service-multi-modules"

include(
    "application-core",
    "adapter-spring",
    "adapter-quarkus"
)
