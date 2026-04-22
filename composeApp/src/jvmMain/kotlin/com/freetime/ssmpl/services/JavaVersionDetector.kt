package com.freetime.ssmpl.services

import java.io.File

class JavaVersionDetector {

    fun getJavaVersion(): String {
        return System.getProperty("java.version")
    }

    fun getJavaHome(): String {
        return System.getProperty("java.home")
    }

    fun validateJavaInstallation(): Boolean {
        val javaHome = File(getJavaHome())
        val javaBinary = File(javaHome, "bin/java")
        return javaBinary.exists() && javaBinary.canExecute()
    }

    fun getJavaExecutablePath(): String {
        val javaHome = File(getJavaHome())
        return if (System.getProperty("os.name").toLowerCase().contains("win")) {
            File(javaHome, "bin/java.exe").absolutePath
        } else {
            File(javaHome, "bin/java").absolutePath
        }
    }
}

