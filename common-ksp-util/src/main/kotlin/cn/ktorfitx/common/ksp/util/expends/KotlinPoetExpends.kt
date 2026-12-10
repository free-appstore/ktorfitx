@file:Suppress("NOTHING_TO_INLINE")

package cn.ktorfitx.common.ksp.util.expends

import com.squareup.kotlinpoet.ClassName
import com.squareup.kotlinpoet.ParameterizedTypeName
import com.squareup.kotlinpoet.TypeName

val TypeName.rawType: ClassName
    get() = when (this) {
        is ClassName -> this
        is ParameterizedTypeName -> this.rawType
        else -> error("Only supports ParameterizedTypeName and ClassName types.")
    }

fun TypeName.nullable(nullable: Boolean): TypeName {
    return if ((this.isNullable && nullable) || (!this.isNullable && !nullable)) {
        this
    } else {
        this.copy(nullable = nullable)
    }
}

fun TypeName.equals(other: TypeName, ignoreNullable: Boolean): Boolean =
    if (ignoreNullable) {
        this.nullable(false) == other.nullable(false)
    } else {
        this == other
    }