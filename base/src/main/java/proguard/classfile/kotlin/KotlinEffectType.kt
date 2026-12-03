/*
 * ProGuardCORE -- library to process Java bytecode.
 *
 * Copyright (c) 2002-2020 Guardsquare NV
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package proguard.classfile.kotlin

enum class KotlinEffectType {
    RETURNS_CONSTANT,
    CALLS,
    RETURNS_NOT_NULL,

    // Kotlin 2.5 在 kotlin.metadata.KmEffectType 中新增的两个契约效果类型。
    // 缺了它们，读取到使用这两个效果的类时会在 convertKmEffectType 里抛
    // UnsupportedOperationException，表现为混淆阶段直接失败（如 kotlin-stdlib 2.5.0 的
    // kotlin/ContextParametersKt__ContextKt.class）。
    RETURNS_RESULT_OF,
    RETURNS_PARAMETER,
}
