plugins {
    kotlin("jvm")
    id("io.arrow-kt.optics") version "2.4.0"
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(project(":comshop-ir"))
    compileOnly(libs.paperGlobal)
    implementation(libs.arrowCore)
}
