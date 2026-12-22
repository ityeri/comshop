plugins {
    alias(libs.plugins.kotlinPluginSerialization)
    kotlin("jvm")
}

dependencies {
    compileOnly(libs.paperGlobal)
}
