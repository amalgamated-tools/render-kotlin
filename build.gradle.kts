import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    // Keep this in step with the generator's Kotlin version; Scripts/generate-api.sh checks it.
    kotlin("jvm") version "2.4.0"
    `java-library`
    `maven-publish`
}

repositories {
    mavenCentral()
}

dependencies {
    // What the generated code needs. Scripts/generate-api.sh fails if the generator adds a
    // dependency or changes a version that isn't declared here. OkHttp and Moshi are `api` because
    // the generated classes take an OkHttp Call.Factory and expose the Moshi serializer.
    implementation("org.jetbrains.kotlin:kotlin-stdlib-jdk8:2.4.0")
    implementation("org.jetbrains.kotlin:kotlin-reflect:2.4.0")
    api("com.squareup.moshi:moshi-kotlin:1.15.2")
    implementation("com.squareup.moshi:moshi-adapters:1.15.2")
    api("com.squareup.okhttp3:okhttp:5.4.0")

    testImplementation(kotlin("test"))
    testImplementation(platform("org.junit:junit-bom:5.13.4"))
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
    withSourcesJar()
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_17
    }
}

tasks.test {
    useJUnitPlatform()
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            artifactId = "render-kotlin"
            from(components["java"])
        }
    }
}

// examples/ is compiled separately so it isn't part of the published jar.
val examples: SourceSet by sourceSets.creating {
    kotlin.srcDir("examples")
    compileClasspath += sourceSets.main.get().output + configurations.runtimeClasspath.get()
    runtimeClasspath += output + compileClasspath
}

tasks.register<JavaExec>("runExample") {
    description = "Runs examples/ListServices.kt. Needs RENDER_API_KEY."
    classpath = examples.runtimeClasspath
    mainClass = "ListServicesKt"
}

tasks.build { dependsOn(tasks.named("compileExamplesKotlin")) }
