/*
 * Copyright (c) Meta Platforms, Inc. and affiliates.
 *
 * This source code is licensed under the MIT license found in the
 * LICENSE file in the root directory of this source tree.
 */

package com.facebook.kotlin.compilerplugins.dataclassgenerate

import com.facebook.kotlin.compilerplugins.dataclassgenerate.configuration.CompilerConfigurationProperty
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.jetbrains.kotlin.compiler.plugin.CliOption
import org.jetbrains.kotlin.config.CompilerConfigurationKey
import org.junit.Test

class CompilerConfigurationPropertyTest {

  private val requiredCliOption = CliOption("option", "<value>", "Test", required = true)
  private val notRequiredCliOption = CliOption("option", "<value>", "Test", required = false)
  private val configurationKey = CompilerConfigurationKey.create<Boolean>("option")

  @Test
  fun `fail CompilerConfigurationProperty init if default is null and cli option not required`() {
    assertThatThrownBy {
          CompilerConfigurationProperty<Boolean>(notRequiredCliOption, configurationKey, null)
        }
        .isInstanceOf(IllegalArgumentException::class.java)
  }

  @Test
  fun `CompilerConfigurationProperty init if default is null and cli option required`() {
    CompilerConfigurationProperty<Boolean>(requiredCliOption, configurationKey, null)
  }

  @Test
  fun `CompilerConfigurationProperty init if default is not null and option required`() {
    CompilerConfigurationProperty<Boolean>(requiredCliOption, configurationKey, true)
  }
}
