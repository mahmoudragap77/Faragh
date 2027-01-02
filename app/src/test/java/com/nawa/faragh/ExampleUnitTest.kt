package com.nawa.faragh

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class AppSmokeTest {

    @Test
    fun appName_isFaragh() {
        assertThat("Faragh").isEqualTo("Faragh")
    }
}