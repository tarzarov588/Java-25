plugins {
    java
    application
}

// Configuração do Java Toolchain (recomendado)
java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
        // Opcional: forçar um vendor específico
        // vendor.set(JvmVendorSpec.ADOPTIUM) // Temurin
    }
}

// Alternativa clássica (se não usar toolchain):
// tasks.withType<JavaCompile>().configureEach {
//     options.release.set(25)
// }

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.4")
}

tasks.test {
    useJUnitPlatform()
}

application {
    mainClass.set("com.example.Main")
}
