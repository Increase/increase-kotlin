// File generated from our OpenAPI spec by Stainless.

package com.increase.api.services.blocking.simulations

import com.google.errorprone.annotations.MustBeClosed
import com.increase.api.core.ClientOptions
import com.increase.api.core.RequestOptions
import com.increase.api.core.http.HttpResponseFor
import com.increase.api.models.cardpayments.CardPayment
import com.increase.api.models.simulations.cardfinancials.CardFinancialCreateParams

interface CardFinancialService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): CardFinancialService

    /**
     * Simulates a single-message financial transaction on a [Card](#cards), where the authorization
     * and settlement happen in one step, such as an ATM withdrawal or a PIN debit purchase.
     * Depending on the balance available to the card and the `amount` submitted, the financial will
     * result in a [Transaction](#transactions) with a `card_financial` source or a
     * [Declined Transaction](#declined-transactions) with a `card_decline` source. The resulting
     * [Card Payment](#card-payments) is returned.
     */
    fun create(
        params: CardFinancialCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CardPayment

    /**
     * A view of [CardFinancialService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): CardFinancialService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /simulations/card_financials`, but is otherwise the
         * same as [CardFinancialService.create].
         */
        @MustBeClosed
        fun create(
            params: CardFinancialCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CardPayment>
    }
}
