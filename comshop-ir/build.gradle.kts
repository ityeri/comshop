plugins {
    alias(libs.plugins.kotlinPluginSerialization)
    kotlin("jvm")
    id("io.arrow-kt.optics") version "2.4.0"
}

dependencies {
    implementation(libs.arrowCore)
    compileOnly(libs.paperGlobal)
}
