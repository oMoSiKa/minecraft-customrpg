// CustomRPG 根构建脚本。执行模型不得修改本文件（DP01 细则）。
// 版本：Gradle 9.9.3、Java 25；paper-api 与 JUnit 版本见 gradle.properties。

val pluginNames = mapOf(
    "core" to "CustomRPG-Core",
    "actions" to "CustomRPG-Actions",
    "sanity" to "CustomRPG-Sanity",
    "hud" to "CustomRPG-HUD",
    "craft" to "CustomRPG-Craft",
    "economy" to "CustomRPG-Economy",
    "redeem" to "CustomRPG-Redeem",
    "storage" to "CustomRPG-Storage",
    "trade" to "CustomRPG-Trade",
    "market" to "CustomRPG-Market",
    "shop" to "CustomRPG-Shop",
    "lottery" to "CustomRPG-Lottery",
    "dungeon" to "CustomRPG-Dungeon",
    "quest" to "CustomRPG-Quest",
)

allprojects {
    group = "com.customrpg"
    version = "0.1.0-SNAPSHOT"
}

subprojects {
    apply(plugin = "java")

    repositories {
        mavenCentral()
        maven("https://repo.papermc.io/repository/maven-public/")
    }

    extensions.configure<JavaPluginExtension> {
        toolchain.languageVersion.set(JavaLanguageVersion.of(25))
    }

    dependencies {
        "compileOnly"("io.papermc.paper:paper-api:${property("paperApiVersion")}")
        "testImplementation"(platform("org.junit:junit-bom:${property("junitVersion")}"))
        "testImplementation"("org.junit.jupiter:junit-jupiter")
        "testRuntimeOnly"("org.junit.platform:junit-platform-launcher")
    }

    tasks.withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
        options.release.set(25)
    }

    tasks.withType<Test>().configureEach {
        useJUnitPlatform()
    }

    tasks.named<ProcessResources>("processResources") {
        val props = mapOf("version" to project.version.toString())
        inputs.properties(props)
        filesMatching("plugin.yml") {
            expand(props)
        }
    }

    tasks.named<Jar>("jar") {
        archiveBaseName.set(pluginNames.getValue(project.name))
    }
}
