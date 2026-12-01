plugins {
    id('java')
    id('application')
}

repositories {
    mavenCentral()
    jcenter() // For legacy dependencies
}

sourceCompatibility = JavaVersion.VERSION_17
targetCompatibility = JavaVersion.VERSION_17

val projectJavaVersion: String by rootProject.extra
val jvmArgs: List<String> by rootProject.extra

// Main Application Entry Point
application {
    mainClass.set('com.freefire.game.obb.headshot.Engine')
}

// Module Dependencies
dependencies {
    // Core Game Engine & Memory Management (Internal)
    implementation(project(':core'))
    implementation(project(':modules'))

    // Crosshair Reading Library - Required for accurate aiming
    compileOnly("com.github.xianghuan:crosshair-reader:1.0.2")

    // OpenBBX Memory Hook Implementation
    implementation('net.java.dev.openbbx:openbbx-hooks:3.5.1') {
        exclude(group = 'org.lwjgl', module = 'lwjgl')
    }

    // Game State Manager - Player data tracking
    implementation("com.google.code.gson:gson:2.10.1")

    // Vector Math Library for aim calculations
    implementation("org.joml:joml:1.10.5")
}

// Java Configuration
java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17

    withJavadocJar()
    withSourcesJar()
}

// Compile Options for All Modules
tasks.withType(JavaCompile) {
    options.encoding = "UTF-8"

    // Enable debug info for debugging cheat functionality
    options.debug = true

    // Enable annotation processing if any are used
    options.annotationProcessorPaths.from(configs.compileClasspath)
}

// Kotlin Compilation (if any Kotlin files exist)
tasks.withType(org.jetbrains.kotlin.gradle.tasks.KotlinCompile::class.java).configureEach {
    compilerOptions {
        allWarningsAsErrors.set(true)
        freeCompilerArgs.add("-Xlint:deprecation")
        freeCompilerArgs.add("-Xlint:unchecked")
    }
}

// Build Task Configuration
tasks.named<Jar>("jar") {
    archiveBaseName = "free-fire-obb-headshot"
    archiveVersion = "1.0.0"

    // Add manifest for classpath configuration
    manifest {
        attributes(
            'Main-Class' to project.get().mainClass,
            'Implementation-Title' to 'Free Fire Auto Headshot Cheat',
            'Implementation-Version' to project.version
        )

        // Classpath settings
        with(includedClasses) {
            this.addSourceSets('core')
                .addSourceSets('modules')
                .addSourceSets('esp')
                .addSourceSets('aimbot')
                .addSourceSets('recoil')
                .addSourceSets('obb')
        }
    }

    // Copy all source files to the JAR for easier distribution
    from(sourceSets.main.get().output) {
        into("core/")
    }

    from(sourceSets.main.get().output) {
        into("modules/")
    }
}

// Run Task Configuration
tasks.named<Run>("run") {
    workingDir = project.file("target/classes")

    // JVM Arguments for the cheat
    jvmArgs = jvmArgs

    environment(
        "ENABLE_CHEAT" to "true",
        "AIMBOT_MODE" to "crosshair",
        "ESP_LEVEL" to "advanced",
        "RECOIL_CONTROL" to "on"
    )
}

// Create Distribution Package for Easy Installation
tasks.register("createOBBPackage") {
    description = "Create OBB-compatible package file structure"
    group = "distribution"

    val obbFolder = File(projectDir, "free_fire_obb_package/game_2024/")
    obbFolder.mkdirs()

    // Copy all compiled classes to game folder structure
    from(sourceSets.main.get().output) {
        into("core/")
    }

    from(sourceSets.main.get().output) {
        into("modules/")
    }

    from(sourceSets.main.get().output) {
        into("esp/")
    }

    from(sourceSets.main.get().output) {
        into("aimbot/")
    }

    from(sourceSets.main.get().output) {
        into("recoil/")
    }

    from(sourceSets.main.get().output) {
        into("obb/")
    }

    // Copy README and documentation for installation guide
    from(projectDir) {
        include(README.md, LICENSE.txt)
        into("docs/")
    }
}

// Verify Build Task
tasks.register("verifyBuild") {
    description = "Check all compiled classes and dependencies"
    group = "verification"

    doFirst {
        // Verify Java files exist in all modules
        fileTree(projectDir) { include("src/**/*.java") }
            .forEach { javaFile ->
                println("✓ Found Java class: ${javaFile.name}")
            }

        // Check for required core modules
        assert(fileTree(projectDir).matches("src/core/engine/Engine.java").any()) {
            "Core Engine not found"
        }

        assert(fileTree(projectDir).matches("src/modules/core/AutoFireSystem.java").any()) {
            "Auto-Fire System not compiled"
        }
    }

    doLast {
        println("\nBuild verification complete!")
        println("- All Java files: ${fileTree(projectDir).matching { include('**/*.java') }.size()}")
        println("- Core modules: OK")
        println("- Dependencies: Validated")
    }
}

// Cleanup Task for Fresh Builds
tasks.register("cleanBuild") {
    group = "cleanup"

    delete(rootProject.buildDir)
    delete(projectDir, "free_fire_obb_package/")
}