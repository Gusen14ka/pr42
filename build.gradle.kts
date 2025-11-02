plugins {
    application
    java
}

group = "com.task42"
version = "1.0"

repositories {
    mavenCentral()
}


sourceSets {
    getByName("main").java.srcDirs("src")
}


application {
    mainClass.set("")
}
