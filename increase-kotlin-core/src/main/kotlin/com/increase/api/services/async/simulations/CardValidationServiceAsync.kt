// File generated from our OpenAPI spec by Stainless.

package com.increase.api.services.async.simulations

import com.google.errorprone.annotations.MustBeClosed
import com.increase.api.core.ClientOptions
import com.increase.api.core.RequestOptions
import com.increase.api.core.http.HttpResponseFor
import com.increase.api.models.cardpayments.CardPayment
import com.increase.api.models.simulations.cardvalidations.CardValidationCreateParams

interface CardValidationServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): CardValidationServiceAsync

    /**
     * Simulates a zero-dollar Card Validation (also known as an account verification) on a
     * [Card](#cards). The resulting [Card Payment](#card-payments) will contain either a
     * `card_validation` or a `card_decline` element.
     */
    suspend fun create(
        params: CardValidationCreateParams = CardValidationCreateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CardPayment

    /** @see create */
    suspend fun create(requestOptions: RequestOptions): CardPayment =
        create(CardValidationCreateParams.none(), requestOptions)

    /**
     * A view of [CardValidationServiceAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): CardValidationServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /simulations/card_validations`, but is otherwise
         * the same as [CardValidationServiceAsync.create].
         */
        @MustBeClosed
        suspend fun create(
            params: CardValidationCreateParams = CardValidationCreateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CardPayment>

        /** @see create */
        @MustBeClosed
        suspend fun create(requestOptions: RequestOptions): HttpResponseFor<CardPayment> =
            create(CardValidationCreateParams.none(), requestOptions)
    }
}
