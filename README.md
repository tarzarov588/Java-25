# Java-25

Repositório de suporte e configuração para **Java 25** (LTS) em IDEs, com foco especial no **Android Studio** e IntelliJ IDEA.

Java 25 foi lançado em 16 de setembro de 2025 como a versão LTS atual.

---

## Conteúdo

- Configuração recomendada para **Android Studio**
- Configuração para **IntelliJ IDEA**
- Exemplos de `build.gradle` / `build.gradle.kts` com Toolchain Java 25
- Exemplo Maven (`pom.xml`)
- Configurações para VS Code
- Dicas de instalação do JDK 25
- `.sdkmanrc` e `.gitignore`

---

## 1. Instalar o JDK 25

### Opções recomendadas

| Distribuição | Link |
|--------------|------|
| **Eclipse Temurin** (recomendado) | [Adoptium](https://adoptium.net/temurin/releases/?version=25) |
| Oracle JDK 25 | [Oracle](https://www.oracle.com/java/technologies/downloads/#java25) |
| Amazon Corretto | [Amazon](https://aws.amazon.com/corretto/) |
| Microsoft Build of OpenJDK | [Microsoft](https://learn.microsoft.com/en-us/java/openjdk/download) |

### Com SDKMAN (Linux / macOS / WSL)

```bash
sdk install java 25-tem
sdk default java 25-tem
java -version
```

Ou use o `.sdkmanrc` deste repositório:

```bash
sdk env
```

---

## 2. Android Studio

### Configurar o JDK do Gradle

1. Vá em **File → Settings** (ou **Android Studio → Settings** no macOS)
2. **Build, Execution, Deployment → Build Tools → Gradle**
3. Em **Gradle JDK**, selecione ou adicione o JDK 25

O valor fica salvo em `.idea/gradle.xml`.

### Configuração no projeto (módulo app)

#### Kotlin DSL (`build.gradle.kts`)

```kotlin
plugins {
    id("com.android.application")
}

android {
    compileSdk = 35

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_25
        targetCompatibility = JavaVersion.VERSION_25
    }
}

// Toolchain (recomendado)
java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}
```

#### Groovy DSL (`build.gradle`)

```groovy
android {
    compileOptions {
        sourceCompatibility JavaVersion.VERSION_25
        targetCompatibility JavaVersion.VERSION_25
    }
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}
```

> **Nota importante**: O runtime do Android ainda tem limitações (desugaring). Para a maioria dos apps, `VERSION_17` continua sendo o mais seguro no `targetCompatibility`. Use `VERSION_25` principalmente quando você controla o ambiente (bibliotecas, ferramentas, servidores, etc.).

Veja o exemplo completo em `examples/android/`.

---

## 3. IntelliJ IDEA

1. **File → Project Structure → Project**
   - **SDK**: selecione JDK 25
   - **Language level**: `25`

2. **Settings → Build, Execution, Deployment → Compiler → Java Compiler**
   - Project bytecode version: 25

3. Para Gradle: **Settings → Build, Execution, Deployment → Build Tools → Gradle → Gradle JVM** → JDK 25

---

## 4. VS Code

Use o arquivo de exemplo em `examples/vscode/settings.json` ou crie/edite `.vscode/settings.json`:

```json
{
  "java.configuration.runtimes": [
    {
      "name": "JavaSE-25",
      "path": "/caminho/para/jdk-25",
      "default": true
    }
  ],
  "java.jdt.ls.java.home": "/caminho/para/jdk-25"
}
```

---

## 5. Maven

Exemplo completo em `examples/maven/pom.xml`:

```xml
<properties>
    <maven.compiler.release>25</maven.compiler.release>
</properties>
```

---

## 6. Arquivos deste repositório

| Caminho | Descrição |
|---------|-----------|
| `examples/plain-java/` | Projeto Java puro (Gradle + toolchain 25 + Main.java) |
| `examples/android/` | Estrutura completa de projeto Android com Java 25 |
| `examples/maven/pom.xml` | Projeto Maven configurado para Java 25 |
| `examples/vscode/settings.json` | Configuração VS Code |
| `.sdkmanrc` | Define `java=25-tem` para SDKMAN |
| `.gitignore` | Padrão Java / Gradle / Android |
| `LICENSE` | MIT |

---

## Requisitos

- **Gradle**: 9.1.0 ou superior (suporte oficial a Java 25)
- **Android Gradle Plugin**: verifique a tabela de compatibilidade da sua versão
- IDEs atualizadas (Android Studio / IntelliJ 2025.2+)

---

## Links úteis

- [JDK 25 – OpenJDK](https://openjdk.java.net/projects/jdk/25/)
- [Java versions in Android builds](https://developer.android.com/build/jdks)
- [Gradle Toolchains](https://docs.gradle.org/current/userguide/toolchains.html)
- [Gradle Compatibility Matrix](https://docs.gradle.org/current/userguide/compatibility.html)

---

Feito para facilitar o suporte a Java 25 em projetos e IDEs. Contribuições são bem-vindas!
