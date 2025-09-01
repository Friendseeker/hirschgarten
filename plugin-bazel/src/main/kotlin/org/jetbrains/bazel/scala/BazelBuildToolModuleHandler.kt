package org.jetbrains.bazel.scala

import com.intellij.openapi.module.Module
import org.jetbrains.bazel.config.isBazelProject
import org.jetbrains.sbt.project.BuildToolModuleHandler

class BazelBuildToolModuleHandler : BuildToolModuleHandler {
    override fun handles(module: Module): Boolean {
        return module.project.isBazelProject
    }
}