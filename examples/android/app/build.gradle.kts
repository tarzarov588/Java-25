plugins {
    id("com.android.application")
    // id("org.jetbrains.kotlin.android") // descomente se usar Kotlin
}

android {
    namespace = "com.example.java25demo"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.java25demo"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        // Para a maioria dos apps Android, VERSION_17 ainda é o mais seguro
        // por causa do desugaring e suporte do runtime.
        // Use VERSION_25 se você realmente precisa das features novas
        // e controla o ambiente de execução.
        sourceCompatibility = JavaVersion.VERSION_25
        targetCompatibility = JavaVersion.VERSION_25
    }

    // Se usar Kotlin:
    // kotlinOptions {
    //     jvmTarget = "25"
    // }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
}

// Toolchain (recomendado) — o Gradle usa/baixa um JDK 25 automaticamente
java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}

dependencies {
    // Adicione suas dependências aqui
}
