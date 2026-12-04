// File generated from our OpenAPI spec by Stainless.

package com.increase.api.services.async.simulations

import com.increase.api.TestServerExtension
import com.increase.api.client.okhttp.IncreaseOkHttpClientAsync
import com.increase.api.models.simulations.cardfinancials.CardFinancialCreateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class CardFinancialServiceAsyncTest {

    @Test
    suspend fun create() {
        val client =
            IncreaseOkHttpClientAsync.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val cardFinancialServiceAsync = client.simulations().cardFinancials()

        val cardPayment =
            cardFinancialServiceAsync.create(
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
                                CardFinancialCreateParams.ProcessingCategory.Category
                                    .ACCOUNT_FUNDING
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
            )

        cardPayment.validate()
    }
}
