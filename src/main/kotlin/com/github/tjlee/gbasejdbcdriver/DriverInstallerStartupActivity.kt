package com.github.tjlee.gbasejdbcdriver

import com.intellij.openapi.components.service
import com.intellij.openapi.diagnostic.Logger
import com.intellij.openapi.project.Project
import com.intellij.openapi.startup.ProjectActivity

class DriverInstallerStartupActivity : ProjectActivity {
    private val logger = Logger.getInstance(DriverInstallerStartupActivity::class.java)

    override suspend fun execute(project: Project) {
        logger.info("GBase 8s JDBC driver startup: installing bundled driver")
        service<DriverInstaller>().installDrivers()
    }
}
