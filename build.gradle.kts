plugins {
    id("java")
    id("io.papermc.paperweight.userdev") version "2.0.0-beta.21"
    id("dev.lumas.anvil") version "1.0.0"
}

group = "xyz.spaceio"
version = "2.0.0-b7-SNAPSHOT"

repositories {
    mavenCentral()
    maven("https://maven.canvasmc.io/releases")
    maven("https://repo.william278.net/releases")
    maven("https://repo.codemc.io/repository/maven-public/")
    maven("https://repo.codemc.org/repository/bentoboxworld/")
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://maven.citizensnpcs.co/repo")
    //maven("https://repo.songoda.com/repository/minecraft-plugins/")
    //maven("https://repo.glaremasters.me/repository/bloodshot")
    maven("https://api.modrinth.com/maven")
    maven("https://mvn.lumine.io/repository/maven-public/")
    maven("https://repo.bsdevelopment.org/releases")
    maven("https://repo.bg-software.com/repository/api/")
    maven("https://repo.glaremasters.me/repository/towny/")
    maven("https://maven.enginehub.org/repo/")
    maven("https://repo.rosewooddev.io/repository/public/")
    maven("https://repo.mikeprimm.com/")
    maven("https://jitpack.io/")
}

val bentoboxRaw: Configuration by configurations.creating { isTransitive = false }

dependencies {
    bentoboxRaw("world.bentobox:bentobox:3.21.0-SNAPSHOT")
}

val strippedBentoBox = tasks.register<Jar>("strippedBentoBox") {
    archiveFileName = "bentobox-nogson.jar"
    destinationDirectory = layout.buildDirectory.dir("stripped")
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    from(provider { bentoboxRaw.files.map { zipTree(it) } }) {
        exclude("com/google/gson/**")
    }
    exclude("META-INF/*.SF", "META-INF/*.DSA", "META-INF/*.RSA")
}

dependencies {
    // Paper API
    //compileOnly("io.papermc.paper:paper-api:1.21-R0.1-SNAPSHOT")
    //compileOnly("dev.folia:folia-api:1.20.1-R0.1-SNAPSHOT")
    paperweight.devBundle("io.canvasmc.canvas", "26.4.1.build.+") {
        isTransitive = false
    }
    compileOnly("com.github.GriefPrevention:GriefPrevention:16.18.2")
    compileOnly("net.citizensnpcs:citizens-main:2.0.41-SNAPSHOT") { isTransitive = false }
    //compileOnly("net.crashcraft:CrashClaim")
    //compileOnly("com.songoda:FabledSkyBlock:4.2.0-SNAPSHOT") { isTransitive = false }
    //compileOnly("com.griefdefender:api:2.1.0-SNAPSHOT") { isTransitive = false }
    //compileOnly("com.github.cryptomorin:kingdoms:1.17.26")
    compileOnly("com.github.angeschossen:LandsAPI:7.24.1")
    compileOnly("maven.modrinth:mypet:3.14.1-SNAPSHOT-b14")
    compileOnly("io.lumine:Mythic-Dist:5.6.1")
    implementation(platform("com.intellectualsites.bom:bom-newest:1.55"))
    compileOnly("com.intellectualsites.plotsquared:plotsquared-core") { isTransitive = false }
    compileOnly("com.intellectualsites.plotsquared:plotsquared-bukkit") { isTransitive = false }
    //compileOnly("io.github.fabiozumbi12.RedProtect:RedProtect-Spigot:8.1.2-SNAPSHOT"){ exclude(group = "*") }
    compileOnly("com.github.Zrips:Residence:6.0.0.1") { isTransitive = false }
    compileOnly("org.bsdevelopment.simplepets:api:R5-B295")
    compileOnly("com.bgsoftware:SuperiorSkyblockAPI:2025.2.1")
    compileOnly("com.palmergames.bukkit.towny:towny:0.102.0.0")
    compileOnly("com.sk89q.worldguard:worldguard-bukkit:7.0.9-beta1")
    compileOnly("com.ticxo.modelengine:ModelEngine:R4.0.4")
    compileOnly("dev.rosewood:rosestacker:1.5.39")
    compileOnly("com.github.MilkBowl:VaultAPI:1.7") { isTransitive = false }
    compileOnly("com.google.inject:guice:5.1.0")
    compileOnly("net.william278.huskclaims:huskclaims-bukkit:1.5.10") { isTransitive = false }
    compileOnly(files(strippedBentoBox))
    compileOnly("com.google.code.gson:gson:2.14.0")
}

anvil {
    vineflowerVersion = "1.12.0"
    inputJar = layout.projectDirectory.file("sources/SafariNet-2.0.0-b7-SNAPSHOT.jar")
    sourcePackage("de/Linus122", ".")
    sourcePackage("xyz/spaceio", ".")
    sourcePackage("webapi", ".")

    resource("plugin.yml", ".")
    resource("config.yml", ".")
    resource("ability_parsing.yml", ".")
}