plugins {
    `java-library`
    `maven-publish`
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
    withSourcesJar()
    withJavadocJar()
}

base { archivesName.set("box3d_ext") }

dependencies {
    compileOnlyApi(libs.jbox3d.core)
    api(libs.libfdx.graphics)
    api(libs.libfdx.g3d)
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            artifactId = "box3d_ext"
            from(components["java"])
        }
    }
}
