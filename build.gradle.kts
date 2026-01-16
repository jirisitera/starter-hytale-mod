plugins {
    id("java")
    id("com.gradleup.shadow") version "9.3.1"
}
group = "com.japicraft"
version = "1.0"
repositories {
    mavenCentral()
    flatDir {
        dirs("libs")
    }
}
dependencies {
    compileOnly(files("run/Server/HytaleServer.jar"))
}
java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}
tasks {
    shadowJar {
        archiveBaseName.set("StarterHytaleMod")
        archiveVersion.set("")
        archiveClassifier.set("")
    }
}
tasks.register<JavaExec>("runServer") {
    group = "hytale"
    dependsOn("shadowJar")
    val runDir = layout.projectDirectory.dir("run")
    val modsDir = runDir.dir("mods")
    val serverJar = runDir.file("Server/HytaleServer.jar")
    doFirst {
        modsDir.asFile.mkdirs()
        copy {
            from("build/libs/StarterHytaleMod.jar")
            into(modsDir)
        }
        if (!serverJar.asFile.exists()) {
            throw GradleException("Server JAR not found at ${serverJar.asFile.absolutePath}")
        }
    }
    workingDir = runDir.asFile
    classpath = files(serverJar)
    standardInput = System.`in`
    jvmArgs(
        "-Xmx4G",
        "-Xms4G"
    )
    args(
        "--assets",
        "Assets.zip",
        "--disable-sentry"
    )
}
tasks.register<Exec>("updateServer") {
    group = "hytale"
    val runDir = layout.projectDirectory.dir("run")
    val downloaderDir = runDir.dir("downloader")
    val downloaderUrl = "https://downloader.hytale.com/hytale-downloader.zip"
    val downloaderZip = downloaderDir.file("hytale-downloader.zip")
    val downloaderExe = downloaderDir.file("hytale-downloader-windows-amd64.exe")
    val serverZip = downloaderDir.file("server.zip")
    doFirst {
        if (!downloaderDir.asFile.exists()) downloaderDir.asFile.mkdirs()
        println("[UPDATER] Fetching Hytale Downloader tool...")
        downloaderZip.asFile.writeBytes(uri(downloaderUrl).toURL().readBytes())
        println("[UPDATER] Unpacking Hytale Downloader tool...")
        copy {
            from(zipTree(downloaderZip))
            into(downloaderDir)
        }
        println("[UPDATER] Downloading Hytale server...")
        commandLine(downloaderExe, "-download-path", serverZip)
    }
    doLast {
        println("[UPDATER] Unpacking Hytale server...")
        copy {
            from(zipTree(serverZip))
            into(runDir)
        }
        println("[UPDATER] Hytale server updated successfully!")
    }
}
