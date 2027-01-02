package com.nawa.faragh.domain

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class PriceTest {

    @Test
    fun addPiasters_twoAmounts_returnsSum() {
        // Arrange
        val priceMinor = 49_900L
        val deliveryMinor = 100L

        // Act
        val total = priceMinor + deliveryMinor

        // Assert
        assertThat(total).isEqualTo(50_000L)
    }
}