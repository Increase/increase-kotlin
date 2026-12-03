// File generated from our OpenAPI spec by Stainless.

package com.increase.api.models.simulations.cardfinancials

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CardFinancialCreateParamsTest {

    @Test
    fun create() {
        CardFinancialCreateParams.builder()
            .amount(1000L)
            .authenticatedCardPaymentId("authenticated_card_payment_id")
            .cardId("card_oubs0hwk5rn6knuecxg2")
            .declineReason(CardFinancialCreateParams.DeclineReason.ACCOUNT_CLOSED)
            .digitalWalletTokenId("digital_wallet_token_id")
            .eventSubscriptionId("event_subscription_001dzz0r20rcdxgb013zqb8m04g")
            .merchantAcceptorId("5665270011000168")
            .merchantCategoryCode("5734")
            .merchantCity("New York")
            .merchantCountry("US")
            .merchantDescriptor("AMAZON.COM")
            .merchantState("NY")
            .networkDetails(
                CardFinancialCreateParams.NetworkDetails.builder()
                    .visa(
                        CardFinancialCreateParams.NetworkDetails.Visa.builder()
                            .electronicCommerceIndicator(
                                CardFinancialCreateParams.NetworkDetails.Visa
                                    .ElectronicCommerceIndicator
                                    .MAIL_PHONE_ORDER
                            )
                            .pointOfServiceEntryMode(
                                CardFinancialCreateParams.NetworkDetails.Visa
                                    .PointOfServiceEntryMode
                                    .UNKNOWN
                            )
                            .standInProcessingReason(
                                CardFinancialCreateParams.NetworkDetails.Visa
                                    .StandInProcessingReason
                                    .ISSUER_ERROR
                            )
                            .terminalEntryCapability(
                                CardFinancialCreateParams.NetworkDetails.Visa
                                    .TerminalEntryCapability
                                    .UNKNOWN
                            )
                            .build()
                    )
                    .build()
            )
            .networkRiskScore(0L)
            .physicalCardId("physical_card_id")
            .processingCategory(
                CardFinancialCreateParams.ProcessingCategory.builder()
                    .category(CardFinancialCreateParams.ProcessingCategory.Category.ACCOUNT_FUNDING)
                    .refund(
                        CardFinancialCreateParams.ProcessingCategory.Refund.builder()
                            .originalCardPaymentId("original_card_payment_id")
                            .build()
                    )
                    .build()
            )
            .terminalId("x")
            .build()
    }

    @Test
    fun body() {
        val params =
            CardFinancialCreateParams.builder()
                .amount(1000L)
                .authenticatedCardPaymentId("authenticated_card_payment_id")
                .cardId("card_oubs0hwk5rn6knuecxg2")
                .declineReason(CardFinancialCreateParams.DeclineReason.ACCOUNT_CLOSED)
                .digitalWalletTokenId("digital_wallet_token_id")
                .eventSubscriptionId("event_subscription_001dzz0r20rcdxgb013zqb8m04g")
                .merchantAcceptorId("5665270011000168")
                .merchantCategoryCode("5734")
                .merchantCity("New York")
                .merchantCountry("US")
                .merchantDescriptor("AMAZON.COM")
                .merchantState("NY")
                .networkDetails(
                    CardFinancialCreateParams.NetworkDetails.builder()
                        .visa(
                            CardFinancialCreateParams.NetworkDetails.Visa.builder()
                                .electronicCommerceIndicator(
                                    CardFinancialCreateParams.NetworkDetails.Visa
                                        .ElectronicCommerceIndicator
                                        .MAIL_PHONE_ORDER
                                )
                                .pointOfServiceEntryMode(
                                    CardFinancialCreateParams.NetworkDetails.Visa
                                        .PointOfServiceEntryMode
                                        .UNKNOWN
                                )
                                .standInProcessingReason(
                                    CardFinancialCreateParams.NetworkDetails.Visa
                                        .StandInProcessingReason
                                        .ISSUER_ERROR
                                )
                                .terminalEntryCapability(
                                    CardFinancialCreateParams.NetworkDetails.Visa
                                        .TerminalEntryCapability
                                        .UNKNOWN
                                )
                                .build()
                        )
                        .build()
                )
                .networkRiskScore(0L)
                .physicalCardId("physical_card_id")
                .processingCategory(
                    CardFinancialCreateParams.ProcessingCategory.builder()
                        .category(
                            CardFinancialCreateParams.ProcessingCategory.Category.ACCOUNT_FUNDING
                        )
                        .refund(
                            CardFinancialCreateParams.ProcessingCategory.Refund.builder()
                                .originalCardPaymentId("original_card_payment_id")
                                .build()
                        )
                        .build()
                )
                .terminalId("x")
                .build()

        val body = params._body()

        assertThat(body.amount()).isEqualTo(1000L)
        assertThat(body.authenticatedCardPaymentId()).isEqualTo("authenticated_card_payment_id")
        assertThat(body.cardId()).isEqualTo("card_oubs0hwk5rn6knuecxg2")
        assertThat(body.declineReason())
            .isEqualTo(CardFinancialCreateParams.DeclineReason.ACCOUNT_CLOSED)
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
                CardFinancialCreateParams.NetworkDetails.builder()
                    .visa(
                        CardFinancialCreateParams.NetworkDetails.Visa.builder()
                            .electronicCommerceIndicator(
                                CardFinancialCreateParams.NetworkDetails.Visa
                                    .ElectronicCommerceIndicator
                                    .MAIL_PHONE_ORDER
                            )
                            .pointOfServiceEntryMode(
                                CardFinancialCreateParams.NetworkDetails.Visa
                                    .PointOfServiceEntryMode
                                    .UNKNOWN
                            )
                            .standInProcessingReason(
                                CardFinancialCreateParams.NetworkDetails.Visa
                                    .StandInProcessingReason
                                    .ISSUER_ERROR
                            )
                            .terminalEntryCapability(
                                CardFinancialCreateParams.NetworkDetails.Visa
                                    .TerminalEntryCapability
                                    .UNKNOWN
                            )
                            .build()
                    )
                    .build()
            )
        assertThat(body.networkRiskScore()).isEqualTo(0L)
        assertThat(body.physicalCardId()).isEqualTo("physical_card_id")
        assertThat(body.processingCategory())
            .isEqualTo(
                CardFinancialCreateParams.ProcessingCategory.builder()
                    .category(CardFinancialCreateParams.ProcessingCategory.Category.ACCOUNT_FUNDING)
                    .refund(
                        CardFinancialCreateParams.ProcessingCategory.Refund.builder()
                            .originalCardPaymentId("original_card_payment_id")
                            .build()
                    )
                    .build()
            )
        assertThat(body.terminalId()).isEqualTo("x")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = CardFinancialCreateParams.builder().amount(1000L).build()

        val body = params._body()

        assertThat(body.amount()).isEqualTo(1000L)
    }
}
