/*
 * Copyright (c) Meta Platforms, Inc. and affiliates.
 *
 * This source code is licensed under the MIT license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.facebook.kotlin.compilerplugins.dataclassgenerate.examples

import org.assertj.core.api.Assertions
import org.junit.Test

private const val SERIALIZABLE_DATA_CLASS_LITERAL =
    "com.facebook.kotlin.compilerplugins.dataclassgenerate.examples.SerializableDataClass"

class SerializableDataClassTest {
  @Test
  fun `DCG keeps the Object superclass of a non-synthetic data class`() {
    val dataClass = Class.forName(SERIALIZABLE_DATA_CLASS_LITERAL)
    Assertions.assertThat(dataClass.superclass).isEqualTo(Any::class.java)
  }
}
