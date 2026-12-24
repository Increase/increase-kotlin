// File generated from our OpenAPI spec by Stainless.

package com.increase.api.services.async

import com.google.errorprone.annotations.MustBeClosed
import com.increase.api.core.ClientOptions
import com.increase.api.core.RequestOptions
import com.increase.api.core.http.HttpResponseFor
import com.increase.api.models.cards.Card
import com.increase.api.models.cards.CardCreateDetailsIframeParams
import com.increase.api.models.cards.CardCreateDetailsTokenParams
import com.increase.api.models.cards.CardCreateParams
import com.increase.api.models.cards.CardDetails
import com.increase.api.models.cards.CardDetailsParams
import com.increase.api.models.cards.CardDetailsToken
import com.increase.api.models.cards.CardIframeUrl
import com.increase.api.models.cards.CardListPageAsync
import com.increase.api.models.cards.CardListParams
import com.increase.api.models.cards.CardRenewParams
import com.increase.api.models.cards.CardRetrieveParams
import com.increase.api.models.cards.CardUpdateEncryptedPinParams
import com.increase.api.models.cards.CardUpdateParams
import com.increase.api.models.cards.CardUpdatePinParams

interface CardServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): CardServiceAsync

    /** Create a Card */
    suspend fun create(
        params: CardCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Card

    /** Retrieve a Card */
    suspend fun retrieve(
        cardId: String,
        params: CardRetrieveParams = CardRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Card = retrieve(params.toBuilder().cardId(cardId).build(), requestOptions)

    /** @see retrieve */
    suspend fun retrieve(
        params: CardRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Card

    /** @see retrieve */
    suspend fun retrieve(cardId: String, requestOptions: RequestOptions): Card =
        retrieve(cardId, CardRetrieveParams.none(), requestOptions)

    /** Update a Card */
    suspend fun update(
        cardId: String,
        params: CardUpdateParams = CardUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Card = update(params.toBuilder().cardId(cardId).build(), requestOptions)

    /** @see update */
    suspend fun update(
        params: CardUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Card

    /** @see update */
    suspend fun update(cardId: String, requestOptions: RequestOptions): Card =
        update(cardId, CardUpdateParams.none(), requestOptions)

    /** List Cards */
    suspend fun list(
        params: CardListParams = CardListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CardListPageAsync

    /** @see list */
    suspend fun list(requestOptions: RequestOptions): CardListPageAsync =
        list(CardListParams.none(), requestOptions)

    /**
     * Create an iframe URL for a Card to display the card details. More details about styling and
     * usage can be found in the [documentation](/documentation/embedded-card-component).
     */
    suspend fun createDetailsIframe(
        cardId: String,
        params: CardCreateDetailsIframeParams = CardCreateDetailsIframeParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CardIframeUrl =
        createDetailsIframe(params.toBuilder().cardId(cardId).build(), requestOptions)

    /** @see createDetailsIframe */
    suspend fun createDetailsIframe(
        params: CardCreateDetailsIframeParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CardIframeUrl

    /** @see createDetailsIframe */
    suspend fun createDetailsIframe(cardId: String, requestOptions: RequestOptions): CardIframeUrl =
        createDetailsIframe(cardId, CardCreateDetailsIframeParams.none(), requestOptions)

    /**
     * Create a short-lived token that authorizes [Card Elements](/documentation/card-elements) to
     * render the details of a Card in your frontend. Mint the token on your server and pass it to
     * the browser; the token is valid for one hour and is scoped to a single Card.
     */
    suspend fun createDetailsToken(
        cardId: String,
        params: CardCreateDetailsTokenParams = CardCreateDetailsTokenParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CardDetailsToken =
        createDetailsToken(params.toBuilder().cardId(cardId).build(), requestOptions)

    /** @see createDetailsToken */
    suspend fun createDetailsToken(
        params: CardCreateDetailsTokenParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CardDetailsToken

    /** @see createDetailsToken */
    suspend fun createDetailsToken(
        cardId: String,
        requestOptions: RequestOptions,
    ): CardDetailsToken =
        createDetailsToken(cardId, CardCreateDetailsTokenParams.none(), requestOptions)

    /**
     * Sensitive details for a Card include the primary account number, expiration, card
     * verification code, and PIN.
     */
    suspend fun details(
        cardId: String,
        params: CardDetailsParams = CardDetailsParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CardDetails = details(params.toBuilder().cardId(cardId).build(), requestOptions)

    /** @see details */
    suspend fun details(
        params: CardDetailsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CardDetails

    /** @see details */
    suspend fun details(cardId: String, requestOptions: RequestOptions): CardDetails =
        details(cardId, CardDetailsParams.none(), requestOptions)

    /**
     * Renew a Card in place. The Card keeps its identifier, card number, PIN, and Physical Cards,
     * and receives a new expiration date in the current month four years from now along with a new
     * verification code, which the Card's details will return afterwards. Physical Cards that have
     * already shipped keep working until they are canceled.
     */
    suspend fun renew(
        cardId: String,
        params: CardRenewParams = CardRenewParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Card = renew(params.toBuilder().cardId(cardId).build(), requestOptions)

    /** @see renew */
    suspend fun renew(
        params: CardRenewParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Card

    /** @see renew */
    suspend fun renew(cardId: String, requestOptions: RequestOptions): Card =
        renew(cardId, CardRenewParams.none(), requestOptions)

    /**
     * Set a Card's PIN from a PIN that was encrypted in your end user's browser, so that the
     * plaintext PIN never passes through your systems. Use the
     * [Card PIN encryption library](/documentation/card-pin-encryption) to produce the
     * `encrypted_pin`, passing it the identifier of this Card. Each `encrypted_pin` can only be
     * submitted once, can only be used with the Card it was encrypted for, and expires 15 minutes
     * after it is created. This returns the Card rather than its details, so that the PIN is not
     * sent back to you.
     */
    suspend fun updateEncryptedPin(
        cardId: String,
        params: CardUpdateEncryptedPinParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Card = updateEncryptedPin(params.toBuilder().cardId(cardId).build(), requestOptions)

    /** @see updateEncryptedPin */
    suspend fun updateEncryptedPin(
        params: CardUpdateEncryptedPinParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): Card

    /**
     * This endpoint is deprecated. Use
     * [Update a Card's PIN from an encrypted PIN](/documentation/api/cards#update-a-card-s-pin-from-an-encrypted-pin)
     * instead, which accepts a PIN encrypted in your end user's browser with the
     * [Card PIN encryption library](/documentation/card-pin-encryption), so the plaintext PIN never
     * passes through your systems.
     */
    suspend fun updatePin(
        cardId: String,
        params: CardUpdatePinParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CardDetails = updatePin(params.toBuilder().cardId(cardId).build(), requestOptions)

    /** @see updatePin */
    suspend fun updatePin(
        params: CardUpdatePinParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CardDetails

    /** A view of [CardServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: (ClientOptions.Builder) -> Unit): CardServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /cards`, but is otherwise the same as
         * [CardServiceAsync.create].
         */
        @MustBeClosed
        suspend fun create(
            params: CardCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Card>

        /**
         * Returns a raw HTTP response for `get /cards/{card_id}`, but is otherwise the same as
         * [CardServiceAsync.retrieve].
         */
        @MustBeClosed
        suspend fun retrieve(
            cardId: String,
            params: CardRetrieveParams = CardRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Card> =
            retrieve(params.toBuilder().cardId(cardId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        suspend fun retrieve(
            params: CardRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Card>

        /** @see retrieve */
        @MustBeClosed
        suspend fun retrieve(
            cardId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<Card> = retrieve(cardId, CardRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /cards/{card_id}`, but is otherwise the same as
         * [CardServiceAsync.update].
         */
        @MustBeClosed
        suspend fun update(
            cardId: String,
            params: CardUpdateParams = CardUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Card> = update(params.toBuilder().cardId(cardId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        suspend fun update(
            params: CardUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Card>

        /** @see update */
        @MustBeClosed
        suspend fun update(cardId: String, requestOptions: RequestOptions): HttpResponseFor<Card> =
            update(cardId, CardUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /cards`, but is otherwise the same as
         * [CardServiceAsync.list].
         */
        @MustBeClosed
        suspend fun list(
            params: CardListParams = CardListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CardListPageAsync>

        /** @see list */
        @MustBeClosed
        suspend fun list(requestOptions: RequestOptions): HttpResponseFor<CardListPageAsync> =
            list(CardListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /cards/{card_id}/create_details_iframe`, but is
         * otherwise the same as [CardServiceAsync.createDetailsIframe].
         */
        @MustBeClosed
        suspend fun createDetailsIframe(
            cardId: String,
            params: CardCreateDetailsIframeParams = CardCreateDetailsIframeParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CardIframeUrl> =
            createDetailsIframe(params.toBuilder().cardId(cardId).build(), requestOptions)

        /** @see createDetailsIframe */
        @MustBeClosed
        suspend fun createDetailsIframe(
            params: CardCreateDetailsIframeParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CardIframeUrl>

        /** @see createDetailsIframe */
        @MustBeClosed
        suspend fun createDetailsIframe(
            cardId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CardIframeUrl> =
            createDetailsIframe(cardId, CardCreateDetailsIframeParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /cards/{card_id}/create_details_token`, but is
         * otherwise the same as [CardServiceAsync.createDetailsToken].
         */
        @MustBeClosed
        suspend fun createDetailsToken(
            cardId: String,
            params: CardCreateDetailsTokenParams = CardCreateDetailsTokenParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CardDetailsToken> =
            createDetailsToken(params.toBuilder().cardId(cardId).build(), requestOptions)

        /** @see createDetailsToken */
        @MustBeClosed
        suspend fun createDetailsToken(
            params: CardCreateDetailsTokenParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CardDetailsToken>

        /** @see createDetailsToken */
        @MustBeClosed
        suspend fun createDetailsToken(
            cardId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CardDetailsToken> =
            createDetailsToken(cardId, CardCreateDetailsTokenParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /cards/{card_id}/details`, but is otherwise the same
         * as [CardServiceAsync.details].
         */
        @MustBeClosed
        suspend fun details(
            cardId: String,
            params: CardDetailsParams = CardDetailsParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CardDetails> =
            details(params.toBuilder().cardId(cardId).build(), requestOptions)

        /** @see details */
        @MustBeClosed
        suspend fun details(
            params: CardDetailsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CardDetails>

        /** @see details */
        @MustBeClosed
        suspend fun details(
            cardId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CardDetails> = details(cardId, CardDetailsParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /cards/{card_id}/renew`, but is otherwise the same
         * as [CardServiceAsync.renew].
         */
        @MustBeClosed
        suspend fun renew(
            cardId: String,
            params: CardRenewParams = CardRenewParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Card> = renew(params.toBuilder().cardId(cardId).build(), requestOptions)

        /** @see renew */
        @MustBeClosed
        suspend fun renew(
            params: CardRenewParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Card>

        /** @see renew */
        @MustBeClosed
        suspend fun renew(cardId: String, requestOptions: RequestOptions): HttpResponseFor<Card> =
            renew(cardId, CardRenewParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /cards/{card_id}/update_encrypted_pin`, but is
         * otherwise the same as [CardServiceAsync.updateEncryptedPin].
         */
        @MustBeClosed
        suspend fun updateEncryptedPin(
            cardId: String,
            params: CardUpdateEncryptedPinParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Card> =
            updateEncryptedPin(params.toBuilder().cardId(cardId).build(), requestOptions)

        /** @see updateEncryptedPin */
        @MustBeClosed
        suspend fun updateEncryptedPin(
            params: CardUpdateEncryptedPinParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<Card>

        /**
         * Returns a raw HTTP response for `post /cards/{card_id}/update_pin`, but is otherwise the
         * same as [CardServiceAsync.updatePin].
         */
        @MustBeClosed
        suspend fun updatePin(
            cardId: String,
            params: CardUpdatePinParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CardDetails> =
            updatePin(params.toBuilder().cardId(cardId).build(), requestOptions)

        /** @see updatePin */
        @MustBeClosed
        suspend fun updatePin(
            params: CardUpdatePinParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CardDetails>
    }
}
