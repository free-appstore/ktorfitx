package cn.ktorfitx.common.ksp.util

import com.google.devtools.ksp.processing.KSPLogger
import com.google.devtools.ksp.processing.Resolver
import com.squareup.kotlinpoet.FileSpec

private val resolverLocal = ThreadLocal<Resolver>()

var localResolver: Resolver
    set(value) = resolverLocal.set(value)
    get() = resolverLocal.get() ?: error("The localResolver is not set!")

private val kotlinVersionLocal = ThreadLocal<KotlinVersion>()

var localKotlinVersion: KotlinVersion
    set(value) = kotlinVersionLocal.set(value)
    get() = kotlinVersionLocal.get() ?: error("The localKotlinVersion is not set!")

private val kspLoggerLocal = ThreadLocal<KSPLogger>()

var localKspLogger: KSPLogger
    set(value) = kspLoggerLocal.set(value)
    get() = kspLoggerLocal.get()!!

private val fileSpecBuilderLocal = ThreadLocal<FileSpec.Builder>()

var localFileSpecBuilder: FileSpec.Builder
    set(value) = fileSpecBuilderLocal.set(value)
    get() = fileSpecBuilderLocal.get()!!