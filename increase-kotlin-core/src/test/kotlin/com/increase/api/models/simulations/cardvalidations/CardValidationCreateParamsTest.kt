// File generated from our OpenAPI spec by Stainless.

package com.increase.api.models.simulations.cardvalidations

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CardValidationCreateParamsTest {

    @Test
    fun create() {
        CardValidationCreateParams.builder()
            .cardId("card_oubs0hwk5rn6knuecxg2")
            .declineReason(CardValidationCreateParams.DeclineReason.ACCOUNT_CLOSED)
            .digitalWalletTokenId("digital_wallet_token_id")
            .eventSubscriptionId("event_subscription_001dzz0r20rcdxgb013zqb8m04g")
            .merchantAcceptorId("5665270011000168")
            .merchantCategoryCode("5734")
            .merchantCity("New York")
            .merchantCountry("US")
            .merchantDescriptor("AMAZON.COM")
            .merchantState("NY")
            .networkDetails(
                CardValidationCreateParams.NetworkDetails.builder()
                    .visa(
                        CardValidationCreateParams.NetworkDetails.Visa.builder()
                            .standInProcessingReason(
                                CardValidationCreateParams.NetworkDetails.Visa
                                    .StandInProcessingReason
                                    .ISSUER_ERROR
                            )
                            .build()
                    )
                    .build()
            )
            .networkRiskScore(0L)
            .physicalCardId("physical_card_id")
            .terminalId("x")
            .build()
    }

    @Test
    fun body() {
        val params =
            CardValidationCreateParams.builder()
                .cardId("card_oubs0hwk5rn6knuecxg2")
                .declineReason(CardValidationCreateParams.DeclineReason.ACCOUNT_CLOSED)
                .digitalWalletTokenId("digital_wallet_token_id")
                .eventSubscriptionId("event_subscription_001dzz0r20rcdxgb013zqb8m04g")
                .merchantAcceptorId("5665270011000168")
                .merchantCategoryCode("5734")
                .merchantCity("New York")
                .merchantCountry("US")
                .merchantDescriptor("AMAZON.COM")
                .merchantState("NY")
                .networkDetails(
                    CardValidationCreateParams.NetworkDetails.builder()
                        .visa(
                            CardValidationCreateParams.NetworkDetails.Visa.builder()
                                .standInProcessingReason(
                                    CardValidationCreateParams.NetworkDetails.Visa
                                        .StandInProcessingReason
                                        .ISSUER_ERROR
                                )
                                .build()
                        )
                        .build()
                )
                .networkRiskScore(0L)
                .physicalCardId("physical_card_id")
                .terminalId("x")
                .build()

        val body = params._body()

        assertThat(body.cardId()).isEqualTo("card_oubs0hwk5rn6knuecxg2")
        assertThat(body.declineReason())
            .isEqualTo(CardValidationCreateParams.DeclineReason.ACCOUNT_CLOSED)
        assertThat(body.digitalWalletTokenId()).isEqualTo("digital_wallet_token_id")
        assertThat(body.eventSubscriptionId())
            .isEqualTo("event_subscription_001dzz0r20rcdxgb013zqb8m04g")
        assertThat(body.merchantAcceptorId()).isEqualTo("5665270011000168")
        assertThat(body.merchantCategoryCode()).isEqualTo("5734")
        assertThat(body.merchantCity()).isEqualTo("New York")
        assertThat(body.merchantCountry()).isEqualTo("US")
        assertThat(body.merchantDescriptor()).isEqualTo("AMAZON.COM")
        assertThat(body.merchantState()).isEqualTo("NY")
        assertThat(body.networkDetails())
            .isEqualTo(
                CardValidationCreateParams.NetworkDetails.builder()
                    .visa(
                        CardValidationCreateParams.NetworkDetails.Visa.builder()
                            .standInProcessingReason(
                                CardValidationCreateParams.NetworkDetails.Visa
                                    .StandInProcessingReason
                                    .ISSUER_ERROR
                            )
                            .build()
                    )
                    .build()
            )
        assertThat(body.networkRiskScore()).isEqualTo(0L)
        assertThat(body.physicalCardId()).isEqualTo("physical_card_id")
        assertThat(body.terminalId()).isEqualTo("x")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = CardValidationCreateParams.builder().build()

        val body = params._body()
    }
}
