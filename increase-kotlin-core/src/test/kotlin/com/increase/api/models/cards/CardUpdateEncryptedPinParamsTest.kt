// File generated from our OpenAPI spec by Stainless.

package com.increase.api.models.cards

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CardUpdateEncryptedPinParamsTest {

    @Test
    fun create() {
        CardUpdateEncryptedPinParams.builder()
            .cardId("card_oubs0hwk5rn6knuecxg2")
            .encryptedPin("gV6PRtNPz0DTU0PPQrPnPQ==")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            CardUpdateEncryptedPinParams.builder()
                .cardId("card_oubs0hwk5rn6knuecxg2")
                .encryptedPin("gV6PRtNPz0DTU0PPQrPnPQ==")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("card_oubs0hwk5rn6knuecxg2")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            CardUpdateEncryptedPinParams.builder()
                .cardId("card_oubs0hwk5rn6knuecxg2")
                .encryptedPin("gV6PRtNPz0DTU0PPQrPnPQ==")
                .build()

        val body = params._body()

        assertThat(body.encryptedPin()).isEqualTo("gV6PRtNPz0DTU0PPQrPnPQ==")
    }
}
