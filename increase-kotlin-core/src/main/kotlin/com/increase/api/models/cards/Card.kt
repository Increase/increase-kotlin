// File generated from our OpenAPI spec by Stainless.

package com.increase.api.models.cards

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.increase.api.core.Enum
import com.increase.api.core.ExcludeMissing
import com.increase.api.core.JsonField
import com.increase.api.core.JsonMissing
import com.increase.api.core.JsonValue
import com.increase.api.core.checkKnown
import com.increase.api.core.checkRequired
import com.increase.api.core.toImmutable
import com.increase.api.errors.IncreaseInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects

/**
 * Cards may operate on credit, debit, or prepaid BINs. They’ll immediately work for online
 * purchases after you create them. All cards work on a good funds model, and maintain a maximum
 * limit of 100% of the Account’s available balance at the time of transaction. Funds are deducted
 * from the Account upon transaction settlement. For more information, see our guide on
 * [managing cards](https://increase.com/documentation/managing-cards).
 */
class Card
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val accountId: JsonField<String>,
    private val authorizationControls: JsonField<AuthorizationControls>,
    private val billingAddress: JsonField<BillingAddress>,
    private val bin: JsonField<String>,
    private val cardProgram: JsonField<CardProgram>,
    private val cardholderName: JsonField<CardholderName>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val description: JsonField<String>,
    private val digitalWallet: JsonField<DigitalWallet>,
    private val entityId: JsonField<String>,
    private val expirationMonth: JsonField<Long>,
    private val expirationYear: JsonField<Long>,
    private val idempotencyKey: JsonField<String>,
    private val last4: JsonField<String>,
    private val renewals: JsonField<List<Renewal>>,
    private val replacementFor: JsonField<ReplacementFor>,
    private val status: JsonField<Status>,
    private val type: JsonField<Type>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("account_id") @ExcludeMissing accountId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("authorization_controls")
        @ExcludeMissing
        authorizationControls: JsonField<AuthorizationControls> = JsonMissing.of(),
        @JsonProperty("billing_address")
        @ExcludeMissing
        billingAddress: JsonField<BillingAddress> = JsonMissing.of(),
        @JsonProperty("bin") @ExcludeMissing bin: JsonField<String> = JsonMissing.of(),
        @JsonProperty("card_program")
        @ExcludeMissing
        cardProgram: JsonField<CardProgram> = JsonMissing.of(),
        @JsonProperty("cardholder_name")
        @ExcludeMissing
        cardholderName: JsonField<CardholderName> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("description")
        @ExcludeMissing
        description: JsonField<String> = JsonMissing.of(),
        @JsonProperty("digital_wallet")
        @ExcludeMissing
        digitalWallet: JsonField<DigitalWallet> = JsonMissing.of(),
        @JsonProperty("entity_id") @ExcludeMissing entityId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("expiration_month")
        @ExcludeMissing
        expirationMonth: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("expiration_year")
        @ExcludeMissing
        expirationYear: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("idempotency_key")
        @ExcludeMissing
        idempotencyKey: JsonField<String> = JsonMissing.of(),
        @JsonProperty("last4") @ExcludeMissing last4: JsonField<String> = JsonMissing.of(),
        @JsonProperty("renewals")
        @ExcludeMissing
        renewals: JsonField<List<Renewal>> = JsonMissing.of(),
        @JsonProperty("replacement_for")
        @ExcludeMissing
        replacementFor: JsonField<ReplacementFor> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
    ) : this(
        id,
        accountId,
        authorizationControls,
        billingAddress,
        bin,
        cardProgram,
        cardholderName,
        createdAt,
        description,
        digitalWallet,
        entityId,
        expirationMonth,
        expirationYear,
        idempotencyKey,
        last4,
        renewals,
        replacementFor,
        status,
        type,
        mutableMapOf(),
    )

    /**
     * The card identifier.
     *
     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * The identifier for the account this card belongs to.
     *
     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun accountId(): String = accountId.getRequired("account_id")

    /**
     * Controls that restrict how this card can be used.
     *
     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun authorizationControls(): AuthorizationControls? =
        authorizationControls.getNullable("authorization_controls")

    /**
     * The Card's billing address.
     *
     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun billingAddress(): BillingAddress = billingAddress.getRequired("billing_address")

    /**
     * The Bank Identification Number (BIN) of the Card.
     *
     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun bin(): String = bin.getRequired("bin")

    /**
     * Details about the specific type of card program the Card was created with.
     *
     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun cardProgram(): CardProgram = cardProgram.getRequired("card_program")

    /**
     * The name of the cardholder. Used to respond to Account Name Inquiry requests from acquirers
     * in Card Validations.
     *
     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun cardholderName(): CardholderName? = cardholderName.getNullable("cardholder_name")

    /**
     * The [ISO 8601](https://en.wikipedia.org/wiki/ISO_8601) date and time at which the Card was
     * created.
     *
     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * The card's description for display purposes.
     *
     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun description(): String? = description.getNullable("description")

    /**
     * The contact information used in the two-factor steps for digital wallet card creation. At
     * least one field must be present to complete the digital wallet steps.
     *
     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun digitalWallet(): DigitalWallet? = digitalWallet.getNullable("digital_wallet")

    /**
     * The identifier for the entity associated with this card.
     *
     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun entityId(): String? = entityId.getNullable("entity_id")

    /**
     * The month the card expires in M format (e.g., August is 8).
     *
     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun expirationMonth(): Long = expirationMonth.getRequired("expiration_month")

    /**
     * The year the card expires in YYYY format (e.g., 2025).
     *
     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun expirationYear(): Long = expirationYear.getRequired("expiration_year")

    /**
     * The idempotency key you chose for this object. This value is unique across Increase and is
     * used to ensure that a request is only processed once. Learn more about
     * [idempotency](https://increase.com/documentation/idempotency-keys).
     *
     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun idempotencyKey(): String? = idempotencyKey.getNullable("idempotency_key")

    /**
     * The last 4 digits of the Card's Primary Account Number.
     *
     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun last4(): String = last4.getRequired("last4")

    /**
     * Completed renewals of this Card, sorted by `renewed_at` in ascending order. Each renewal
     * records the expiration date the Card had before it was renewed.
     *
     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun renewals(): List<Renewal> = renewals.getRequired("renewals")

    /**
     * Details about the Card this Card replaces, if it was created as a replacement.
     *
     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun replacementFor(): ReplacementFor? = replacementFor.getNullable("replacement_for")

    /**
     * This indicates if payments can be made with the card.
     *
     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun status(): Status = status.getRequired("status")

    /**
     * A constant representing the object's type. For this resource it will always be `card`.
     *
     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun type(): Type = type.getRequired("type")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [accountId].
     *
     * Unlike [accountId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("account_id") @ExcludeMissing fun _accountId(): JsonField<String> = accountId

    /**
     * Returns the raw JSON value of [authorizationControls].
     *
     * Unlike [authorizationControls], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("authorization_controls")
    @ExcludeMissing
    fun _authorizationControls(): JsonField<AuthorizationControls> = authorizationControls

    /**
     * Returns the raw JSON value of [billingAddress].
     *
     * Unlike [billingAddress], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("billing_address")
    @ExcludeMissing
    fun _billingAddress(): JsonField<BillingAddress> = billingAddress

    /**
     * Returns the raw JSON value of [bin].
     *
     * Unlike [bin], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("bin") @ExcludeMissing fun _bin(): JsonField<String> = bin

    /**
     * Returns the raw JSON value of [cardProgram].
     *
     * Unlike [cardProgram], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("card_program")
    @ExcludeMissing
    fun _cardProgram(): JsonField<CardProgram> = cardProgram

    /**
     * Returns the raw JSON value of [cardholderName].
     *
     * Unlike [cardholderName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("cardholder_name")
    @ExcludeMissing
    fun _cardholderName(): JsonField<CardholderName> = cardholderName

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("description") @ExcludeMissing fun _description(): JsonField<String> = description

    /**
     * Returns the raw JSON value of [digitalWallet].
     *
     * Unlike [digitalWallet], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("digital_wallet")
    @ExcludeMissing
    fun _digitalWallet(): JsonField<DigitalWallet> = digitalWallet

    /**
     * Returns the raw JSON value of [entityId].
     *
     * Unlike [entityId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("entity_id") @ExcludeMissing fun _entityId(): JsonField<String> = entityId

    /**
     * Returns the raw JSON value of [expirationMonth].
     *
     * Unlike [expirationMonth], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("expiration_month")
    @ExcludeMissing
    fun _expirationMonth(): JsonField<Long> = expirationMonth

    /**
     * Returns the raw JSON value of [expirationYear].
     *
     * Unlike [expirationYear], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("expiration_year")
    @ExcludeMissing
    fun _expirationYear(): JsonField<Long> = expirationYear

    /**
     * Returns the raw JSON value of [idempotencyKey].
     *
     * Unlike [idempotencyKey], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("idempotency_key")
    @ExcludeMissing
    fun _idempotencyKey(): JsonField<String> = idempotencyKey

    /**
     * Returns the raw JSON value of [last4].
     *
     * Unlike [last4], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("last4") @ExcludeMissing fun _last4(): JsonField<String> = last4

    /**
     * Returns the raw JSON value of [renewals].
     *
     * Unlike [renewals], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("renewals") @ExcludeMissing fun _renewals(): JsonField<List<Renewal>> = renewals

    /**
     * Returns the raw JSON value of [replacementFor].
     *
     * Unlike [replacementFor], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("replacement_for")
    @ExcludeMissing
    fun _replacementFor(): JsonField<ReplacementFor> = replacementFor

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

    /**
     * Returns the raw JSON value of [type].
     *
     * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
        additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [Card].
         *
         * The following fields are required:
         * ```kotlin
         * .id()
         * .accountId()
         * .authorizationControls()
         * .billingAddress()
         * .bin()
         * .cardProgram()
         * .cardholderName()
         * .createdAt()
         * .description()
         * .digitalWallet()
         * .entityId()
         * .expirationMonth()
         * .expirationYear()
         * .idempotencyKey()
         * .last4()
         * .renewals()
         * .replacementFor()
         * .status()
         * .type()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [Card]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var accountId: JsonField<String>? = null
        private var authorizationControls: JsonField<AuthorizationControls>? = null
        private var billingAddress: JsonField<BillingAddress>? = null
        private var bin: JsonField<String>? = null
        private var cardProgram: JsonField<CardProgram>? = null
        private var cardholderName: JsonField<CardholderName>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var description: JsonField<String>? = null
        private var digitalWallet: JsonField<DigitalWallet>? = null
        private var entityId: JsonField<String>? = null
        private var expirationMonth: JsonField<Long>? = null
        private var expirationYear: JsonField<Long>? = null
        private var idempotencyKey: JsonField<String>? = null
        private var last4: JsonField<String>? = null
        private var renewals: JsonField<MutableList<Renewal>>? = null
        private var replacementFor: JsonField<ReplacementFor>? = null
        private var status: JsonField<Status>? = null
        private var type: JsonField<Type>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        internal fun from(card: Card) = apply {
            id = card.id
            accountId = card.accountId
            authorizationControls = card.authorizationControls
            billingAddress = card.billingAddress
            bin = card.bin
            cardProgram = card.cardProgram
            cardholderName = card.cardholderName
            createdAt = card.createdAt
            description = card.description
            digitalWallet = card.digitalWallet
            entityId = card.entityId
            expirationMonth = card.expirationMonth
            expirationYear = card.expirationYear
            idempotencyKey = card.idempotencyKey
            last4 = card.last4
            renewals = card.renewals.map { it.toMutableList() }
            replacementFor = card.replacementFor
            status = card.status
            type = card.type
            additionalProperties = card.additionalProperties.toMutableMap()
        }

        /** The card identifier. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** The identifier for the account this card belongs to. */
        fun accountId(accountId: String) = accountId(JsonField.of(accountId))

        /**
         * Sets [Builder.accountId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.accountId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun accountId(accountId: JsonField<String>) = apply { this.accountId = accountId }

        /** Controls that restrict how this card can be used. */
        fun authorizationControls(authorizationControls: AuthorizationControls?) =
            authorizationControls(JsonField.ofNullable(authorizationControls))

        /**
         * Sets [Builder.authorizationControls] to an arbitrary JSON value.
         *
         * You should usually call [Builder.authorizationControls] with a well-typed
         * [AuthorizationControls] value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun authorizationControls(authorizationControls: JsonField<AuthorizationControls>) = apply {
            this.authorizationControls = authorizationControls
        }

        /** The Card's billing address. */
        fun billingAddress(billingAddress: BillingAddress) =
            billingAddress(JsonField.of(billingAddress))

        /**
         * Sets [Builder.billingAddress] to an arbitrary JSON value.
         *
         * You should usually call [Builder.billingAddress] with a well-typed [BillingAddress] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun billingAddress(billingAddress: JsonField<BillingAddress>) = apply {
            this.billingAddress = billingAddress
        }

        /** The Bank Identification Number (BIN) of the Card. */
        fun bin(bin: String) = bin(JsonField.of(bin))

        /**
         * Sets [Builder.bin] to an arbitrary JSON value.
         *
         * You should usually call [Builder.bin] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun bin(bin: JsonField<String>) = apply { this.bin = bin }

        /** Details about the specific type of card program the Card was created with. */
        fun cardProgram(cardProgram: CardProgram) = cardProgram(JsonField.of(cardProgram))

        /**
         * Sets [Builder.cardProgram] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cardProgram] with a well-typed [CardProgram] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun cardProgram(cardProgram: JsonField<CardProgram>) = apply {
            this.cardProgram = cardProgram
        }

        /**
         * The name of the cardholder. Used to respond to Account Name Inquiry requests from
         * acquirers in Card Validations.
         */
        fun cardholderName(cardholderName: CardholderName?) =
            cardholderName(JsonField.ofNullable(cardholderName))

        /**
         * Sets [Builder.cardholderName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cardholderName] with a well-typed [CardholderName] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun cardholderName(cardholderName: JsonField<CardholderName>) = apply {
            this.cardholderName = cardholderName
        }

        /**
         * The [ISO 8601](https://en.wikipedia.org/wiki/ISO_8601) date and time at which the Card
         * was created.
         */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /** The card's description for display purposes. */
        fun description(description: String?) = description(JsonField.ofNullable(description))

        /**
         * Sets [Builder.description] to an arbitrary JSON value.
         *
         * You should usually call [Builder.description] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun description(description: JsonField<String>) = apply { this.description = description }

        /**
         * The contact information used in the two-factor steps for digital wallet card creation. At
         * least one field must be present to complete the digital wallet steps.
         */
        fun digitalWallet(digitalWallet: DigitalWallet?) =
            digitalWallet(JsonField.ofNullable(digitalWallet))

        /**
         * Sets [Builder.digitalWallet] to an arbitrary JSON value.
         *
         * You should usually call [Builder.digitalWallet] with a well-typed [DigitalWallet] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun digitalWallet(digitalWallet: JsonField<DigitalWallet>) = apply {
            this.digitalWallet = digitalWallet
        }

        /** The identifier for the entity associated with this card. */
        fun entityId(entityId: String?) = entityId(JsonField.ofNullable(entityId))

        /**
         * Sets [Builder.entityId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.entityId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun entityId(entityId: JsonField<String>) = apply { this.entityId = entityId }

        /** The month the card expires in M format (e.g., August is 8). */
        fun expirationMonth(expirationMonth: Long) = expirationMonth(JsonField.of(expirationMonth))

        /**
         * Sets [Builder.expirationMonth] to an arbitrary JSON value.
         *
         * You should usually call [Builder.expirationMonth] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun expirationMonth(expirationMonth: JsonField<Long>) = apply {
            this.expirationMonth = expirationMonth
        }

        /** The year the card expires in YYYY format (e.g., 2025). */
        fun expirationYear(expirationYear: Long) = expirationYear(JsonField.of(expirationYear))

        /**
         * Sets [Builder.expirationYear] to an arbitrary JSON value.
         *
         * You should usually call [Builder.expirationYear] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun expirationYear(expirationYear: JsonField<Long>) = apply {
            this.expirationYear = expirationYear
        }

        /**
         * The idempotency key you chose for this object. This value is unique across Increase and
         * is used to ensure that a request is only processed once. Learn more about
         * [idempotency](https://increase.com/documentation/idempotency-keys).
         */
        fun idempotencyKey(idempotencyKey: String?) =
            idempotencyKey(JsonField.ofNullable(idempotencyKey))

        /**
         * Sets [Builder.idempotencyKey] to an arbitrary JSON value.
         *
         * You should usually call [Builder.idempotencyKey] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun idempotencyKey(idempotencyKey: JsonField<String>) = apply {
            this.idempotencyKey = idempotencyKey
        }

        /** The last 4 digits of the Card's Primary Account Number. */
        fun last4(last4: String) = last4(JsonField.of(last4))

        /**
         * Sets [Builder.last4] to an arbitrary JSON value.
         *
         * You should usually call [Builder.last4] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun last4(last4: JsonField<String>) = apply { this.last4 = last4 }

        /**
         * Completed renewals of this Card, sorted by `renewed_at` in ascending order. Each renewal
         * records the expiration date the Card had before it was renewed.
         */
        fun renewals(renewals: List<Renewal>) = renewals(JsonField.of(renewals))

        /**
         * Sets [Builder.renewals] to an arbitrary JSON value.
         *
         * You should usually call [Builder.renewals] with a well-typed `List<Renewal>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun renewals(renewals: JsonField<List<Renewal>>) = apply {
            this.renewals = renewals.map { it.toMutableList() }
        }

        /**
         * Adds a single [Renewal] to [renewals].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addRenewal(renewal: Renewal) = apply {
            renewals =
                (renewals ?: JsonField.of(mutableListOf())).also {
                    checkKnown("renewals", it).add(renewal)
                }
        }

        /** Details about the Card this Card replaces, if it was created as a replacement. */
        fun replacementFor(replacementFor: ReplacementFor?) =
            replacementFor(JsonField.ofNullable(replacementFor))

        /**
         * Sets [Builder.replacementFor] to an arbitrary JSON value.
         *
         * You should usually call [Builder.replacementFor] with a well-typed [ReplacementFor] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun replacementFor(replacementFor: JsonField<ReplacementFor>) = apply {
            this.replacementFor = replacementFor
        }

        /** This indicates if payments can be made with the card. */
        fun status(status: Status) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [Status] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun status(status: JsonField<Status>) = apply { this.status = status }

        /**
         * A constant representing the object's type. For this resource it will always be `card`.
         */
        fun type(type: Type) = type(JsonField.of(type))

        /**
         * Sets [Builder.type] to an arbitrary JSON value.
         *
         * You should usually call [Builder.type] with a well-typed [Type] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun type(type: JsonField<Type>) = apply { this.type = type }

        fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.clear()
            putAllAdditionalProperties(additionalProperties)
        }

        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
            additionalProperties.put(key, value)
        }

        fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.putAll(additionalProperties)
        }

        fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
            keys.forEach(::removeAdditionalProperty)
        }

        /**
         * Returns an immutable instance of [Card].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .id()
         * .accountId()
         * .authorizationControls()
         * .billingAddress()
         * .bin()
         * .cardProgram()
         * .cardholderName()
         * .createdAt()
         * .description()
         * .digitalWallet()
         * .entityId()
         * .expirationMonth()
         * .expirationYear()
         * .idempotencyKey()
         * .last4()
         * .renewals()
         * .replacementFor()
         * .status()
         * .type()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): Card =
            Card(
                checkRequired("id", id),
                checkRequired("accountId", accountId),
                checkRequired("authorizationControls", authorizationControls),
                checkRequired("billingAddress", billingAddress),
                checkRequired("bin", bin),
                checkRequired("cardProgram", cardProgram),
                checkRequired("cardholderName", cardholderName),
                checkRequired("createdAt", createdAt),
                checkRequired("description", description),
                checkRequired("digitalWallet", digitalWallet),
                checkRequired("entityId", entityId),
                checkRequired("expirationMonth", expirationMonth),
                checkRequired("expirationYear", expirationYear),
                checkRequired("idempotencyKey", idempotencyKey),
                checkRequired("last4", last4),
                checkRequired("renewals", renewals).map { it.toImmutable() },
                checkRequired("replacementFor", replacementFor),
                checkRequired("status", status),
                checkRequired("type", type),
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws IncreaseInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): Card = apply {
        if (validated) {
            return@apply
        }

        id()
        accountId()
        authorizationControls()?.validate()
        billingAddress().validate()
        bin()
        cardProgram().validate()
        cardholderName()?.validate()
        createdAt()
        description()
        digitalWallet()?.validate()
        entityId()
        expirationMonth()
        expirationYear()
        idempotencyKey()
        last4()
        renewals().forEach { it.validate() }
        replacementFor()?.validate()
        status().validate()
        type().validate()
        validated = true
    }

    fun isValid(): Boolean =
        try {
            validate()
            true
        } catch (e: IncreaseInvalidDataException) {
            false
        }

    /**
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    internal fun validity(): Int =
        (if (id.asKnown() == null) 0 else 1) +
            (if (accountId.asKnown() == null) 0 else 1) +
            (authorizationControls.asKnown()?.validity() ?: 0) +
            (billingAddress.asKnown()?.validity() ?: 0) +
            (if (bin.asKnown() == null) 0 else 1) +
            (cardProgram.asKnown()?.validity() ?: 0) +
            (cardholderName.asKnown()?.validity() ?: 0) +
            (if (createdAt.asKnown() == null) 0 else 1) +
            (if (description.asKnown() == null) 0 else 1) +
            (digitalWallet.asKnown()?.validity() ?: 0) +
            (if (entityId.asKnown() == null) 0 else 1) +
            (if (expirationMonth.asKnown() == null) 0 else 1) +
            (if (expirationYear.asKnown() == null) 0 else 1) +
            (if (idempotencyKey.asKnown() == null) 0 else 1) +
            (if (last4.asKnown() == null) 0 else 1) +
            (renewals.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
            (replacementFor.asKnown()?.validity() ?: 0) +
            (status.asKnown()?.validity() ?: 0) +
            (type.asKnown()?.validity() ?: 0)

    /** Controls that restrict how this card can be used. */
    class AuthorizationControls
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val merchantAcceptorIdentifier: JsonField<MerchantAcceptorIdentifier>,
        private val merchantCategoryCode: JsonField<MerchantCategoryCode>,
        private val merchantCountry: JsonField<MerchantCountry>,
        private val usage: JsonField<Usage>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("merchant_acceptor_identifier")
            @ExcludeMissing
            merchantAcceptorIdentifier: JsonField<MerchantAcceptorIdentifier> = JsonMissing.of(),
            @JsonProperty("merchant_category_code")
            @ExcludeMissing
            merchantCategoryCode: JsonField<MerchantCategoryCode> = JsonMissing.of(),
            @JsonProperty("merchant_country")
            @ExcludeMissing
            merchantCountry: JsonField<MerchantCountry> = JsonMissing.of(),
            @JsonProperty("usage") @ExcludeMissing usage: JsonField<Usage> = JsonMissing.of(),
        ) : this(
            merchantAcceptorIdentifier,
            merchantCategoryCode,
            merchantCountry,
            usage,
            mutableMapOf(),
        )

        /**
         * Restricts which Merchant Acceptor IDs are allowed or blocked for authorizations on this
         * card.
         *
         * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun merchantAcceptorIdentifier(): MerchantAcceptorIdentifier? =
            merchantAcceptorIdentifier.getNullable("merchant_acceptor_identifier")

        /**
         * Restricts which Merchant Category Codes are allowed or blocked for authorizations on this
         * card.
         *
         * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun merchantCategoryCode(): MerchantCategoryCode? =
            merchantCategoryCode.getNullable("merchant_category_code")

        /**
         * Restricts which merchant countries are allowed or blocked for authorizations on this
         * card.
         *
         * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun merchantCountry(): MerchantCountry? = merchantCountry.getNullable("merchant_country")

        /**
         * Controls how many times this card can be used.
         *
         * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun usage(): Usage? = usage.getNullable("usage")

        /**
         * Returns the raw JSON value of [merchantAcceptorIdentifier].
         *
         * Unlike [merchantAcceptorIdentifier], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("merchant_acceptor_identifier")
        @ExcludeMissing
        fun _merchantAcceptorIdentifier(): JsonField<MerchantAcceptorIdentifier> =
            merchantAcceptorIdentifier

        /**
         * Returns the raw JSON value of [merchantCategoryCode].
         *
         * Unlike [merchantCategoryCode], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("merchant_category_code")
        @ExcludeMissing
        fun _merchantCategoryCode(): JsonField<MerchantCategoryCode> = merchantCategoryCode

        /**
         * Returns the raw JSON value of [merchantCountry].
         *
         * Unlike [merchantCountry], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("merchant_country")
        @ExcludeMissing
        fun _merchantCountry(): JsonField<MerchantCountry> = merchantCountry

        /**
         * Returns the raw JSON value of [usage].
         *
         * Unlike [usage], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("usage") @ExcludeMissing fun _usage(): JsonField<Usage> = usage

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [AuthorizationControls].
             *
             * The following fields are required:
             * ```kotlin
             * .merchantAcceptorIdentifier()
             * .merchantCategoryCode()
             * .merchantCountry()
             * .usage()
             * ```
             */
            fun builder() = Builder()
        }

        /** A builder for [AuthorizationControls]. */
        class Builder internal constructor() {

            private var merchantAcceptorIdentifier: JsonField<MerchantAcceptorIdentifier>? = null
            private var merchantCategoryCode: JsonField<MerchantCategoryCode>? = null
            private var merchantCountry: JsonField<MerchantCountry>? = null
            private var usage: JsonField<Usage>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(authorizationControls: AuthorizationControls) = apply {
                merchantAcceptorIdentifier = authorizationControls.merchantAcceptorIdentifier
                merchantCategoryCode = authorizationControls.merchantCategoryCode
                merchantCountry = authorizationControls.merchantCountry
                usage = authorizationControls.usage
                additionalProperties = authorizationControls.additionalProperties.toMutableMap()
            }

            /**
             * Restricts which Merchant Acceptor IDs are allowed or blocked for authorizations on
             * this card.
             */
            fun merchantAcceptorIdentifier(
                merchantAcceptorIdentifier: MerchantAcceptorIdentifier?
            ) = merchantAcceptorIdentifier(JsonField.ofNullable(merchantAcceptorIdentifier))

            /**
             * Sets [Builder.merchantAcceptorIdentifier] to an arbitrary JSON value.
             *
             * You should usually call [Builder.merchantAcceptorIdentifier] with a well-typed
             * [MerchantAcceptorIdentifier] value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun merchantAcceptorIdentifier(
                merchantAcceptorIdentifier: JsonField<MerchantAcceptorIdentifier>
            ) = apply { this.merchantAcceptorIdentifier = merchantAcceptorIdentifier }

            /**
             * Restricts which Merchant Category Codes are allowed or blocked for authorizations on
             * this card.
             */
            fun merchantCategoryCode(merchantCategoryCode: MerchantCategoryCode?) =
                merchantCategoryCode(JsonField.ofNullable(merchantCategoryCode))

            /**
             * Sets [Builder.merchantCategoryCode] to an arbitrary JSON value.
             *
             * You should usually call [Builder.merchantCategoryCode] with a well-typed
             * [MerchantCategoryCode] value instead. This method is primarily for setting the field
             * to an undocumented or not yet supported value.
             */
            fun merchantCategoryCode(merchantCategoryCode: JsonField<MerchantCategoryCode>) =
                apply {
                    this.merchantCategoryCode = merchantCategoryCode
                }

            /**
             * Restricts which merchant countries are allowed or blocked for authorizations on this
             * card.
             */
            fun merchantCountry(merchantCountry: MerchantCountry?) =
                merchantCountry(JsonField.ofNullable(merchantCountry))

            /**
             * Sets [Builder.merchantCountry] to an arbitrary JSON value.
             *
             * You should usually call [Builder.merchantCountry] with a well-typed [MerchantCountry]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun merchantCountry(merchantCountry: JsonField<MerchantCountry>) = apply {
                this.merchantCountry = merchantCountry
            }

            /** Controls how many times this card can be used. */
            fun usage(usage: Usage?) = usage(JsonField.ofNullable(usage))

            /**
             * Sets [Builder.usage] to an arbitrary JSON value.
             *
             * You should usually call [Builder.usage] with a well-typed [Usage] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun usage(usage: JsonField<Usage>) = apply { this.usage = usage }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [AuthorizationControls].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```kotlin
             * .merchantAcceptorIdentifier()
             * .merchantCategoryCode()
             * .merchantCountry()
             * .usage()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): AuthorizationControls =
                AuthorizationControls(
                    checkRequired("merchantAcceptorIdentifier", merchantAcceptorIdentifier),
                    checkRequired("merchantCategoryCode", merchantCategoryCode),
                    checkRequired("merchantCountry", merchantCountry),
                    checkRequired("usage", usage),
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws IncreaseInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): AuthorizationControls = apply {
            if (validated) {
                return@apply
            }

            merchantAcceptorIdentifier()?.validate()
            merchantCategoryCode()?.validate()
            merchantCountry()?.validate()
            usage()?.validate()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: IncreaseInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        internal fun validity(): Int =
            (merchantAcceptorIdentifier.asKnown()?.validity() ?: 0) +
                (merchantCategoryCode.asKnown()?.validity() ?: 0) +
                (merchantCountry.asKnown()?.validity() ?: 0) +
                (usage.asKnown()?.validity() ?: 0)

        /**
         * Restricts which Merchant Acceptor IDs are allowed or blocked for authorizations on this
         * card.
         */
        class MerchantAcceptorIdentifier
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val allowed: JsonField<List<Allowed>>,
            private val blocked: JsonField<List<Blocked>>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("allowed")
                @ExcludeMissing
                allowed: JsonField<List<Allowed>> = JsonMissing.of(),
                @JsonProperty("blocked")
                @ExcludeMissing
                blocked: JsonField<List<Blocked>> = JsonMissing.of(),
            ) : this(allowed, blocked, mutableMapOf())

            /**
             * The Merchant Acceptor IDs that are allowed for authorizations on this card.
             *
             * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun allowed(): List<Allowed>? = allowed.getNullable("allowed")

            /**
             * The Merchant Acceptor IDs that are blocked for authorizations on this card.
             *
             * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun blocked(): List<Blocked>? = blocked.getNullable("blocked")

            /**
             * Returns the raw JSON value of [allowed].
             *
             * Unlike [allowed], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("allowed")
            @ExcludeMissing
            fun _allowed(): JsonField<List<Allowed>> = allowed

            /**
             * Returns the raw JSON value of [blocked].
             *
             * Unlike [blocked], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("blocked")
            @ExcludeMissing
            fun _blocked(): JsonField<List<Blocked>> = blocked

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            fun toBuilder() = Builder().from(this)

            companion object {

                /**
                 * Returns a mutable builder for constructing an instance of
                 * [MerchantAcceptorIdentifier].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .allowed()
                 * .blocked()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [MerchantAcceptorIdentifier]. */
            class Builder internal constructor() {

                private var allowed: JsonField<MutableList<Allowed>>? = null
                private var blocked: JsonField<MutableList<Blocked>>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(merchantAcceptorIdentifier: MerchantAcceptorIdentifier) = apply {
                    allowed = merchantAcceptorIdentifier.allowed.map { it.toMutableList() }
                    blocked = merchantAcceptorIdentifier.blocked.map { it.toMutableList() }
                    additionalProperties =
                        merchantAcceptorIdentifier.additionalProperties.toMutableMap()
                }

                /** The Merchant Acceptor IDs that are allowed for authorizations on this card. */
                fun allowed(allowed: List<Allowed>?) = allowed(JsonField.ofNullable(allowed))

                /**
                 * Sets [Builder.allowed] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.allowed] with a well-typed `List<Allowed>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun allowed(allowed: JsonField<List<Allowed>>) = apply {
                    this.allowed = allowed.map { it.toMutableList() }
                }

                /**
                 * Adds a single [Allowed] to [Builder.allowed].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addAllowed(allowed: Allowed) = apply {
                    this.allowed =
                        (this.allowed ?: JsonField.of(mutableListOf())).also {
                            checkKnown("allowed", it).add(allowed)
                        }
                }

                /** The Merchant Acceptor IDs that are blocked for authorizations on this card. */
                fun blocked(blocked: List<Blocked>?) = blocked(JsonField.ofNullable(blocked))

                /**
                 * Sets [Builder.blocked] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.blocked] with a well-typed `List<Blocked>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun blocked(blocked: JsonField<List<Blocked>>) = apply {
                    this.blocked = blocked.map { it.toMutableList() }
                }

                /**
                 * Adds a single [Blocked] to [Builder.blocked].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addBlocked(blocked: Blocked) = apply {
                    this.blocked =
                        (this.blocked ?: JsonField.of(mutableListOf())).also {
                            checkKnown("blocked", it).add(blocked)
                        }
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [MerchantAcceptorIdentifier].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .allowed()
                 * .blocked()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): MerchantAcceptorIdentifier =
                    MerchantAcceptorIdentifier(
                        checkRequired("allowed", allowed).map { it.toImmutable() },
                        checkRequired("blocked", blocked).map { it.toImmutable() },
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws IncreaseInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): MerchantAcceptorIdentifier = apply {
                if (validated) {
                    return@apply
                }

                allowed()?.forEach { it.validate() }
                blocked()?.forEach { it.validate() }
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: IncreaseInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int =
                (allowed.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                    (blocked.asKnown()?.sumOf { it.validity().toInt() } ?: 0)

            class Allowed
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val identifier: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("identifier")
                    @ExcludeMissing
                    identifier: JsonField<String> = JsonMissing.of()
                ) : this(identifier, mutableMapOf())

                /**
                 * The Merchant Acceptor ID.
                 *
                 * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or
                 *   is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun identifier(): String = identifier.getRequired("identifier")

                /**
                 * Returns the raw JSON value of [identifier].
                 *
                 * Unlike [identifier], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("identifier")
                @ExcludeMissing
                fun _identifier(): JsonField<String> = identifier

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [Allowed].
                     *
                     * The following fields are required:
                     * ```kotlin
                     * .identifier()
                     * ```
                     */
                    fun builder() = Builder()
                }

                /** A builder for [Allowed]. */
                class Builder internal constructor() {

                    private var identifier: JsonField<String>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    internal fun from(allowed: Allowed) = apply {
                        identifier = allowed.identifier
                        additionalProperties = allowed.additionalProperties.toMutableMap()
                    }

                    /** The Merchant Acceptor ID. */
                    fun identifier(identifier: String) = identifier(JsonField.of(identifier))

                    /**
                     * Sets [Builder.identifier] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.identifier] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun identifier(identifier: JsonField<String>) = apply {
                        this.identifier = identifier
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Allowed].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```kotlin
                     * .identifier()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Allowed =
                        Allowed(
                            checkRequired("identifier", identifier),
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws IncreaseInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): Allowed = apply {
                    if (validated) {
                        return@apply
                    }

                    identifier()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: IncreaseInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                internal fun validity(): Int = (if (identifier.asKnown() == null) 0 else 1)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Allowed &&
                        identifier == other.identifier &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(identifier, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Allowed{identifier=$identifier, additionalProperties=$additionalProperties}"
            }

            class Blocked
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val identifier: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("identifier")
                    @ExcludeMissing
                    identifier: JsonField<String> = JsonMissing.of()
                ) : this(identifier, mutableMapOf())

                /**
                 * The Merchant Acceptor ID.
                 *
                 * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or
                 *   is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun identifier(): String = identifier.getRequired("identifier")

                /**
                 * Returns the raw JSON value of [identifier].
                 *
                 * Unlike [identifier], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("identifier")
                @ExcludeMissing
                fun _identifier(): JsonField<String> = identifier

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [Blocked].
                     *
                     * The following fields are required:
                     * ```kotlin
                     * .identifier()
                     * ```
                     */
                    fun builder() = Builder()
                }

                /** A builder for [Blocked]. */
                class Builder internal constructor() {

                    private var identifier: JsonField<String>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    internal fun from(blocked: Blocked) = apply {
                        identifier = blocked.identifier
                        additionalProperties = blocked.additionalProperties.toMutableMap()
                    }

                    /** The Merchant Acceptor ID. */
                    fun identifier(identifier: String) = identifier(JsonField.of(identifier))

                    /**
                     * Sets [Builder.identifier] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.identifier] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun identifier(identifier: JsonField<String>) = apply {
                        this.identifier = identifier
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Blocked].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```kotlin
                     * .identifier()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Blocked =
                        Blocked(
                            checkRequired("identifier", identifier),
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws IncreaseInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): Blocked = apply {
                    if (validated) {
                        return@apply
                    }

                    identifier()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: IncreaseInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                internal fun validity(): Int = (if (identifier.asKnown() == null) 0 else 1)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Blocked &&
                        identifier == other.identifier &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(identifier, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Blocked{identifier=$identifier, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is MerchantAcceptorIdentifier &&
                    allowed == other.allowed &&
                    blocked == other.blocked &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(allowed, blocked, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "MerchantAcceptorIdentifier{allowed=$allowed, blocked=$blocked, additionalProperties=$additionalProperties}"
        }

        /**
         * Restricts which Merchant Category Codes are allowed or blocked for authorizations on this
         * card.
         */
        class MerchantCategoryCode
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val allowed: JsonField<List<Allowed>>,
            private val blocked: JsonField<List<Blocked>>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("allowed")
                @ExcludeMissing
                allowed: JsonField<List<Allowed>> = JsonMissing.of(),
                @JsonProperty("blocked")
                @ExcludeMissing
                blocked: JsonField<List<Blocked>> = JsonMissing.of(),
            ) : this(allowed, blocked, mutableMapOf())

            /**
             * The Merchant Category Codes that are allowed for authorizations on this card.
             *
             * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun allowed(): List<Allowed>? = allowed.getNullable("allowed")

            /**
             * The Merchant Category Codes that are blocked for authorizations on this card.
             *
             * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun blocked(): List<Blocked>? = blocked.getNullable("blocked")

            /**
             * Returns the raw JSON value of [allowed].
             *
             * Unlike [allowed], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("allowed")
            @ExcludeMissing
            fun _allowed(): JsonField<List<Allowed>> = allowed

            /**
             * Returns the raw JSON value of [blocked].
             *
             * Unlike [blocked], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("blocked")
            @ExcludeMissing
            fun _blocked(): JsonField<List<Blocked>> = blocked

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            fun toBuilder() = Builder().from(this)

            companion object {

                /**
                 * Returns a mutable builder for constructing an instance of [MerchantCategoryCode].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .allowed()
                 * .blocked()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [MerchantCategoryCode]. */
            class Builder internal constructor() {

                private var allowed: JsonField<MutableList<Allowed>>? = null
                private var blocked: JsonField<MutableList<Blocked>>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(merchantCategoryCode: MerchantCategoryCode) = apply {
                    allowed = merchantCategoryCode.allowed.map { it.toMutableList() }
                    blocked = merchantCategoryCode.blocked.map { it.toMutableList() }
                    additionalProperties = merchantCategoryCode.additionalProperties.toMutableMap()
                }

                /** The Merchant Category Codes that are allowed for authorizations on this card. */
                fun allowed(allowed: List<Allowed>?) = allowed(JsonField.ofNullable(allowed))

                /**
                 * Sets [Builder.allowed] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.allowed] with a well-typed `List<Allowed>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun allowed(allowed: JsonField<List<Allowed>>) = apply {
                    this.allowed = allowed.map { it.toMutableList() }
                }

                /**
                 * Adds a single [Allowed] to [Builder.allowed].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addAllowed(allowed: Allowed) = apply {
                    this.allowed =
                        (this.allowed ?: JsonField.of(mutableListOf())).also {
                            checkKnown("allowed", it).add(allowed)
                        }
                }

                /** The Merchant Category Codes that are blocked for authorizations on this card. */
                fun blocked(blocked: List<Blocked>?) = blocked(JsonField.ofNullable(blocked))

                /**
                 * Sets [Builder.blocked] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.blocked] with a well-typed `List<Blocked>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun blocked(blocked: JsonField<List<Blocked>>) = apply {
                    this.blocked = blocked.map { it.toMutableList() }
                }

                /**
                 * Adds a single [Blocked] to [Builder.blocked].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addBlocked(blocked: Blocked) = apply {
                    this.blocked =
                        (this.blocked ?: JsonField.of(mutableListOf())).also {
                            checkKnown("blocked", it).add(blocked)
                        }
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [MerchantCategoryCode].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .allowed()
                 * .blocked()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): MerchantCategoryCode =
                    MerchantCategoryCode(
                        checkRequired("allowed", allowed).map { it.toImmutable() },
                        checkRequired("blocked", blocked).map { it.toImmutable() },
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws IncreaseInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): MerchantCategoryCode = apply {
                if (validated) {
                    return@apply
                }

                allowed()?.forEach { it.validate() }
                blocked()?.forEach { it.validate() }
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: IncreaseInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int =
                (allowed.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                    (blocked.asKnown()?.sumOf { it.validity().toInt() } ?: 0)

            class Allowed
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val code: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("code") @ExcludeMissing code: JsonField<String> = JsonMissing.of()
                ) : this(code, mutableMapOf())

                /**
                 * The Merchant Category Code (MCC).
                 *
                 * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or
                 *   is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun code(): String = code.getRequired("code")

                /**
                 * Returns the raw JSON value of [code].
                 *
                 * Unlike [code], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("code") @ExcludeMissing fun _code(): JsonField<String> = code

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [Allowed].
                     *
                     * The following fields are required:
                     * ```kotlin
                     * .code()
                     * ```
                     */
                    fun builder() = Builder()
                }

                /** A builder for [Allowed]. */
                class Builder internal constructor() {

                    private var code: JsonField<String>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    internal fun from(allowed: Allowed) = apply {
                        code = allowed.code
                        additionalProperties = allowed.additionalProperties.toMutableMap()
                    }

                    /** The Merchant Category Code (MCC). */
                    fun code(code: String) = code(JsonField.of(code))

                    /**
                     * Sets [Builder.code] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.code] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun code(code: JsonField<String>) = apply { this.code = code }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Allowed].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```kotlin
                     * .code()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Allowed =
                        Allowed(checkRequired("code", code), additionalProperties.toMutableMap())
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws IncreaseInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): Allowed = apply {
                    if (validated) {
                        return@apply
                    }

                    code()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: IncreaseInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                internal fun validity(): Int = (if (code.asKnown() == null) 0 else 1)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Allowed &&
                        code == other.code &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(code, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Allowed{code=$code, additionalProperties=$additionalProperties}"
            }

            class Blocked
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val code: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("code") @ExcludeMissing code: JsonField<String> = JsonMissing.of()
                ) : this(code, mutableMapOf())

                /**
                 * The Merchant Category Code (MCC).
                 *
                 * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or
                 *   is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun code(): String = code.getRequired("code")

                /**
                 * Returns the raw JSON value of [code].
                 *
                 * Unlike [code], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("code") @ExcludeMissing fun _code(): JsonField<String> = code

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [Blocked].
                     *
                     * The following fields are required:
                     * ```kotlin
                     * .code()
                     * ```
                     */
                    fun builder() = Builder()
                }

                /** A builder for [Blocked]. */
                class Builder internal constructor() {

                    private var code: JsonField<String>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    internal fun from(blocked: Blocked) = apply {
                        code = blocked.code
                        additionalProperties = blocked.additionalProperties.toMutableMap()
                    }

                    /** The Merchant Category Code (MCC). */
                    fun code(code: String) = code(JsonField.of(code))

                    /**
                     * Sets [Builder.code] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.code] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun code(code: JsonField<String>) = apply { this.code = code }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Blocked].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```kotlin
                     * .code()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Blocked =
                        Blocked(checkRequired("code", code), additionalProperties.toMutableMap())
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws IncreaseInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): Blocked = apply {
                    if (validated) {
                        return@apply
                    }

                    code()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: IncreaseInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                internal fun validity(): Int = (if (code.asKnown() == null) 0 else 1)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Blocked &&
                        code == other.code &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(code, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Blocked{code=$code, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is MerchantCategoryCode &&
                    allowed == other.allowed &&
                    blocked == other.blocked &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(allowed, blocked, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "MerchantCategoryCode{allowed=$allowed, blocked=$blocked, additionalProperties=$additionalProperties}"
        }

        /**
         * Restricts which merchant countries are allowed or blocked for authorizations on this
         * card.
         */
        class MerchantCountry
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val allowed: JsonField<List<Allowed>>,
            private val blocked: JsonField<List<Blocked>>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("allowed")
                @ExcludeMissing
                allowed: JsonField<List<Allowed>> = JsonMissing.of(),
                @JsonProperty("blocked")
                @ExcludeMissing
                blocked: JsonField<List<Blocked>> = JsonMissing.of(),
            ) : this(allowed, blocked, mutableMapOf())

            /**
             * The merchant countries that are allowed for authorizations on this card.
             *
             * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun allowed(): List<Allowed>? = allowed.getNullable("allowed")

            /**
             * The merchant countries that are blocked for authorizations on this card.
             *
             * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun blocked(): List<Blocked>? = blocked.getNullable("blocked")

            /**
             * Returns the raw JSON value of [allowed].
             *
             * Unlike [allowed], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("allowed")
            @ExcludeMissing
            fun _allowed(): JsonField<List<Allowed>> = allowed

            /**
             * Returns the raw JSON value of [blocked].
             *
             * Unlike [blocked], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("blocked")
            @ExcludeMissing
            fun _blocked(): JsonField<List<Blocked>> = blocked

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            fun toBuilder() = Builder().from(this)

            companion object {

                /**
                 * Returns a mutable builder for constructing an instance of [MerchantCountry].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .allowed()
                 * .blocked()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [MerchantCountry]. */
            class Builder internal constructor() {

                private var allowed: JsonField<MutableList<Allowed>>? = null
                private var blocked: JsonField<MutableList<Blocked>>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(merchantCountry: MerchantCountry) = apply {
                    allowed = merchantCountry.allowed.map { it.toMutableList() }
                    blocked = merchantCountry.blocked.map { it.toMutableList() }
                    additionalProperties = merchantCountry.additionalProperties.toMutableMap()
                }

                /** The merchant countries that are allowed for authorizations on this card. */
                fun allowed(allowed: List<Allowed>?) = allowed(JsonField.ofNullable(allowed))

                /**
                 * Sets [Builder.allowed] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.allowed] with a well-typed `List<Allowed>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun allowed(allowed: JsonField<List<Allowed>>) = apply {
                    this.allowed = allowed.map { it.toMutableList() }
                }

                /**
                 * Adds a single [Allowed] to [Builder.allowed].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addAllowed(allowed: Allowed) = apply {
                    this.allowed =
                        (this.allowed ?: JsonField.of(mutableListOf())).also {
                            checkKnown("allowed", it).add(allowed)
                        }
                }

                /** The merchant countries that are blocked for authorizations on this card. */
                fun blocked(blocked: List<Blocked>?) = blocked(JsonField.ofNullable(blocked))

                /**
                 * Sets [Builder.blocked] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.blocked] with a well-typed `List<Blocked>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun blocked(blocked: JsonField<List<Blocked>>) = apply {
                    this.blocked = blocked.map { it.toMutableList() }
                }

                /**
                 * Adds a single [Blocked] to [Builder.blocked].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addBlocked(blocked: Blocked) = apply {
                    this.blocked =
                        (this.blocked ?: JsonField.of(mutableListOf())).also {
                            checkKnown("blocked", it).add(blocked)
                        }
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [MerchantCountry].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .allowed()
                 * .blocked()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): MerchantCountry =
                    MerchantCountry(
                        checkRequired("allowed", allowed).map { it.toImmutable() },
                        checkRequired("blocked", blocked).map { it.toImmutable() },
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws IncreaseInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): MerchantCountry = apply {
                if (validated) {
                    return@apply
                }

                allowed()?.forEach { it.validate() }
                blocked()?.forEach { it.validate() }
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: IncreaseInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int =
                (allowed.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                    (blocked.asKnown()?.sumOf { it.validity().toInt() } ?: 0)

            class Allowed
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val country: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("country")
                    @ExcludeMissing
                    country: JsonField<String> = JsonMissing.of()
                ) : this(country, mutableMapOf())

                /**
                 * The ISO 3166-1 alpha-2 country code.
                 *
                 * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or
                 *   is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun country(): String = country.getRequired("country")

                /**
                 * Returns the raw JSON value of [country].
                 *
                 * Unlike [country], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("country") @ExcludeMissing fun _country(): JsonField<String> = country

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [Allowed].
                     *
                     * The following fields are required:
                     * ```kotlin
                     * .country()
                     * ```
                     */
                    fun builder() = Builder()
                }

                /** A builder for [Allowed]. */
                class Builder internal constructor() {

                    private var country: JsonField<String>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    internal fun from(allowed: Allowed) = apply {
                        country = allowed.country
                        additionalProperties = allowed.additionalProperties.toMutableMap()
                    }

                    /** The ISO 3166-1 alpha-2 country code. */
                    fun country(country: String) = country(JsonField.of(country))

                    /**
                     * Sets [Builder.country] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.country] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun country(country: JsonField<String>) = apply { this.country = country }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Allowed].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```kotlin
                     * .country()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Allowed =
                        Allowed(
                            checkRequired("country", country),
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws IncreaseInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): Allowed = apply {
                    if (validated) {
                        return@apply
                    }

                    country()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: IncreaseInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                internal fun validity(): Int = (if (country.asKnown() == null) 0 else 1)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Allowed &&
                        country == other.country &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(country, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Allowed{country=$country, additionalProperties=$additionalProperties}"
            }

            class Blocked
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val country: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("country")
                    @ExcludeMissing
                    country: JsonField<String> = JsonMissing.of()
                ) : this(country, mutableMapOf())

                /**
                 * The ISO 3166-1 alpha-2 country code.
                 *
                 * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or
                 *   is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun country(): String = country.getRequired("country")

                /**
                 * Returns the raw JSON value of [country].
                 *
                 * Unlike [country], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("country") @ExcludeMissing fun _country(): JsonField<String> = country

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [Blocked].
                     *
                     * The following fields are required:
                     * ```kotlin
                     * .country()
                     * ```
                     */
                    fun builder() = Builder()
                }

                /** A builder for [Blocked]. */
                class Builder internal constructor() {

                    private var country: JsonField<String>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    internal fun from(blocked: Blocked) = apply {
                        country = blocked.country
                        additionalProperties = blocked.additionalProperties.toMutableMap()
                    }

                    /** The ISO 3166-1 alpha-2 country code. */
                    fun country(country: String) = country(JsonField.of(country))

                    /**
                     * Sets [Builder.country] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.country] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun country(country: JsonField<String>) = apply { this.country = country }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Blocked].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```kotlin
                     * .country()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Blocked =
                        Blocked(
                            checkRequired("country", country),
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws IncreaseInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): Blocked = apply {
                    if (validated) {
                        return@apply
                    }

                    country()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: IncreaseInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                internal fun validity(): Int = (if (country.asKnown() == null) 0 else 1)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Blocked &&
                        country == other.country &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(country, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Blocked{country=$country, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is MerchantCountry &&
                    allowed == other.allowed &&
                    blocked == other.blocked &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(allowed, blocked, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "MerchantCountry{allowed=$allowed, blocked=$blocked, additionalProperties=$additionalProperties}"
        }

        /** Controls how many times this card can be used. */
        class Usage
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val category: JsonField<Category>,
            private val multiUse: JsonField<MultiUse>,
            private val singleUse: JsonField<SingleUse>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("category")
                @ExcludeMissing
                category: JsonField<Category> = JsonMissing.of(),
                @JsonProperty("multi_use")
                @ExcludeMissing
                multiUse: JsonField<MultiUse> = JsonMissing.of(),
                @JsonProperty("single_use")
                @ExcludeMissing
                singleUse: JsonField<SingleUse> = JsonMissing.of(),
            ) : this(category, multiUse, singleUse, mutableMapOf())

            /**
             * Whether the card is for a single use or multiple uses.
             *
             * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun category(): Category = category.getRequired("category")

            /**
             * Controls for multi-use cards. Required if and only if `category` is `multi_use`.
             *
             * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun multiUse(): MultiUse? = multiUse.getNullable("multi_use")

            /**
             * Controls for single-use cards. Required if and only if `category` is `single_use`.
             *
             * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun singleUse(): SingleUse? = singleUse.getNullable("single_use")

            /**
             * Returns the raw JSON value of [category].
             *
             * Unlike [category], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("category")
            @ExcludeMissing
            fun _category(): JsonField<Category> = category

            /**
             * Returns the raw JSON value of [multiUse].
             *
             * Unlike [multiUse], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("multi_use")
            @ExcludeMissing
            fun _multiUse(): JsonField<MultiUse> = multiUse

            /**
             * Returns the raw JSON value of [singleUse].
             *
             * Unlike [singleUse], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("single_use")
            @ExcludeMissing
            fun _singleUse(): JsonField<SingleUse> = singleUse

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            fun toBuilder() = Builder().from(this)

            companion object {

                /**
                 * Returns a mutable builder for constructing an instance of [Usage].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .category()
                 * .multiUse()
                 * .singleUse()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [Usage]. */
            class Builder internal constructor() {

                private var category: JsonField<Category>? = null
                private var multiUse: JsonField<MultiUse>? = null
                private var singleUse: JsonField<SingleUse>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(usage: Usage) = apply {
                    category = usage.category
                    multiUse = usage.multiUse
                    singleUse = usage.singleUse
                    additionalProperties = usage.additionalProperties.toMutableMap()
                }

                /** Whether the card is for a single use or multiple uses. */
                fun category(category: Category) = category(JsonField.of(category))

                /**
                 * Sets [Builder.category] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.category] with a well-typed [Category] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun category(category: JsonField<Category>) = apply { this.category = category }

                /**
                 * Controls for multi-use cards. Required if and only if `category` is `multi_use`.
                 */
                fun multiUse(multiUse: MultiUse?) = multiUse(JsonField.ofNullable(multiUse))

                /**
                 * Sets [Builder.multiUse] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.multiUse] with a well-typed [MultiUse] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun multiUse(multiUse: JsonField<MultiUse>) = apply { this.multiUse = multiUse }

                /**
                 * Controls for single-use cards. Required if and only if `category` is
                 * `single_use`.
                 */
                fun singleUse(singleUse: SingleUse?) = singleUse(JsonField.ofNullable(singleUse))

                /**
                 * Sets [Builder.singleUse] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.singleUse] with a well-typed [SingleUse] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun singleUse(singleUse: JsonField<SingleUse>) = apply {
                    this.singleUse = singleUse
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Usage].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .category()
                 * .multiUse()
                 * .singleUse()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Usage =
                    Usage(
                        checkRequired("category", category),
                        checkRequired("multiUse", multiUse),
                        checkRequired("singleUse", singleUse),
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws IncreaseInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): Usage = apply {
                if (validated) {
                    return@apply
                }

                category().validate()
                multiUse()?.validate()
                singleUse()?.validate()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: IncreaseInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int =
                (category.asKnown()?.validity() ?: 0) +
                    (multiUse.asKnown()?.validity() ?: 0) +
                    (singleUse.asKnown()?.validity() ?: 0)

            /** Whether the card is for a single use or multiple uses. */
            class Category @JsonCreator private constructor(private val value: JsonField<String>) :
                Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    /** The card can only be used for a single authorization. */
                    val SINGLE_USE = of("single_use")

                    /** The card can be used for multiple authorizations. */
                    val MULTI_USE = of("multi_use")

                    fun of(value: String) = Category(JsonField.of(value))
                }

                /** An enum containing [Category]'s known values. */
                enum class Known {
                    /** The card can only be used for a single authorization. */
                    SINGLE_USE,
                    /** The card can be used for multiple authorizations. */
                    MULTI_USE,
                }

                /**
                 * An enum containing [Category]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Category] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    /** The card can only be used for a single authorization. */
                    SINGLE_USE,
                    /** The card can be used for multiple authorizations. */
                    MULTI_USE,
                    /**
                     * An enum member indicating that [Category] was instantiated with an unknown
                     * value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        SINGLE_USE -> Value.SINGLE_USE
                        MULTI_USE -> Value.MULTI_USE
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws IncreaseInvalidDataException if this class instance's value is a not a
                 *   known member.
                 */
                fun known(): Known =
                    when (this) {
                        SINGLE_USE -> Known.SINGLE_USE
                        MULTI_USE -> Known.MULTI_USE
                        else -> throw IncreaseInvalidDataException("Unknown Category: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws IncreaseInvalidDataException if this class instance's value does not have
                 *   the expected primitive type.
                 */
                fun asString(): String =
                    _value().asString()
                        ?: throw IncreaseInvalidDataException("Value is not a String")

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws IncreaseInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): Category = apply {
                    if (validated) {
                        return@apply
                    }

                    known()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: IncreaseInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Category && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            /** Controls for multi-use cards. Required if and only if `category` is `multi_use`. */
            class MultiUse
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val spendingLimits: JsonField<List<SpendingLimit>>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("spending_limits")
                    @ExcludeMissing
                    spendingLimits: JsonField<List<SpendingLimit>> = JsonMissing.of()
                ) : this(spendingLimits, mutableMapOf())

                /**
                 * Spending limits for this card. The most restrictive limit applies if multiple
                 * limits match.
                 *
                 * @throws IncreaseInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun spendingLimits(): List<SpendingLimit>? =
                    spendingLimits.getNullable("spending_limits")

                /**
                 * Returns the raw JSON value of [spendingLimits].
                 *
                 * Unlike [spendingLimits], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("spending_limits")
                @ExcludeMissing
                fun _spendingLimits(): JsonField<List<SpendingLimit>> = spendingLimits

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [MultiUse].
                     *
                     * The following fields are required:
                     * ```kotlin
                     * .spendingLimits()
                     * ```
                     */
                    fun builder() = Builder()
                }

                /** A builder for [MultiUse]. */
                class Builder internal constructor() {

                    private var spendingLimits: JsonField<MutableList<SpendingLimit>>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    internal fun from(multiUse: MultiUse) = apply {
                        spendingLimits = multiUse.spendingLimits.map { it.toMutableList() }
                        additionalProperties = multiUse.additionalProperties.toMutableMap()
                    }

                    /**
                     * Spending limits for this card. The most restrictive limit applies if multiple
                     * limits match.
                     */
                    fun spendingLimits(spendingLimits: List<SpendingLimit>?) =
                        spendingLimits(JsonField.ofNullable(spendingLimits))

                    /**
                     * Sets [Builder.spendingLimits] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.spendingLimits] with a well-typed
                     * `List<SpendingLimit>` value instead. This method is primarily for setting the
                     * field to an undocumented or not yet supported value.
                     */
                    fun spendingLimits(spendingLimits: JsonField<List<SpendingLimit>>) = apply {
                        this.spendingLimits = spendingLimits.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [SpendingLimit] to [spendingLimits].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addSpendingLimit(spendingLimit: SpendingLimit) = apply {
                        spendingLimits =
                            (spendingLimits ?: JsonField.of(mutableListOf())).also {
                                checkKnown("spendingLimits", it).add(spendingLimit)
                            }
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [MultiUse].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```kotlin
                     * .spendingLimits()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): MultiUse =
                        MultiUse(
                            checkRequired("spendingLimits", spendingLimits).map {
                                it.toImmutable()
                            },
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws IncreaseInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): MultiUse = apply {
                    if (validated) {
                        return@apply
                    }

                    spendingLimits()?.forEach { it.validate() }
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: IncreaseInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                internal fun validity(): Int =
                    (spendingLimits.asKnown()?.sumOf { it.validity().toInt() } ?: 0)

                class SpendingLimit
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val interval: JsonField<Interval>,
                    private val merchantCategoryCodes: JsonField<List<MerchantCategoryCode>>,
                    private val settlementAmount: JsonField<Long>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("interval")
                        @ExcludeMissing
                        interval: JsonField<Interval> = JsonMissing.of(),
                        @JsonProperty("merchant_category_codes")
                        @ExcludeMissing
                        merchantCategoryCodes: JsonField<List<MerchantCategoryCode>> =
                            JsonMissing.of(),
                        @JsonProperty("settlement_amount")
                        @ExcludeMissing
                        settlementAmount: JsonField<Long> = JsonMissing.of(),
                    ) : this(interval, merchantCategoryCodes, settlementAmount, mutableMapOf())

                    /**
                     * The interval at which the spending limit is enforced.
                     *
                     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type
                     *   or is unexpectedly missing or null (e.g. if the server responded with an
                     *   unexpected value).
                     */
                    fun interval(): Interval = interval.getRequired("interval")

                    /**
                     * The Merchant Category Codes (MCCs) this spending limit applies to. If not
                     * set, the limit applies to all transactions.
                     *
                     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type
                     *   (e.g. if the server responded with an unexpected value).
                     */
                    fun merchantCategoryCodes(): List<MerchantCategoryCode>? =
                        merchantCategoryCodes.getNullable("merchant_category_codes")

                    /**
                     * The maximum settlement amount permitted in the given interval.
                     *
                     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type
                     *   or is unexpectedly missing or null (e.g. if the server responded with an
                     *   unexpected value).
                     */
                    fun settlementAmount(): Long = settlementAmount.getRequired("settlement_amount")

                    /**
                     * Returns the raw JSON value of [interval].
                     *
                     * Unlike [interval], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("interval")
                    @ExcludeMissing
                    fun _interval(): JsonField<Interval> = interval

                    /**
                     * Returns the raw JSON value of [merchantCategoryCodes].
                     *
                     * Unlike [merchantCategoryCodes], this method doesn't throw if the JSON field
                     * has an unexpected type.
                     */
                    @JsonProperty("merchant_category_codes")
                    @ExcludeMissing
                    fun _merchantCategoryCodes(): JsonField<List<MerchantCategoryCode>> =
                        merchantCategoryCodes

                    /**
                     * Returns the raw JSON value of [settlementAmount].
                     *
                     * Unlike [settlementAmount], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("settlement_amount")
                    @ExcludeMissing
                    fun _settlementAmount(): JsonField<Long> = settlementAmount

                    @JsonAnySetter
                    private fun putAdditionalProperty(key: String, value: JsonValue) {
                        additionalProperties.put(key, value)
                    }

                    @JsonAnyGetter
                    @ExcludeMissing
                    fun _additionalProperties(): Map<String, JsonValue> =
                        Collections.unmodifiableMap(additionalProperties)

                    fun toBuilder() = Builder().from(this)

                    companion object {

                        /**
                         * Returns a mutable builder for constructing an instance of
                         * [SpendingLimit].
                         *
                         * The following fields are required:
                         * ```kotlin
                         * .interval()
                         * .merchantCategoryCodes()
                         * .settlementAmount()
                         * ```
                         */
                        fun builder() = Builder()
                    }

                    /** A builder for [SpendingLimit]. */
                    class Builder internal constructor() {

                        private var interval: JsonField<Interval>? = null
                        private var merchantCategoryCodes:
                            JsonField<MutableList<MerchantCategoryCode>>? =
                            null
                        private var settlementAmount: JsonField<Long>? = null
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        internal fun from(spendingLimit: SpendingLimit) = apply {
                            interval = spendingLimit.interval
                            merchantCategoryCodes =
                                spendingLimit.merchantCategoryCodes.map { it.toMutableList() }
                            settlementAmount = spendingLimit.settlementAmount
                            additionalProperties = spendingLimit.additionalProperties.toMutableMap()
                        }

                        /** The interval at which the spending limit is enforced. */
                        fun interval(interval: Interval) = interval(JsonField.of(interval))

                        /**
                         * Sets [Builder.interval] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.interval] with a well-typed [Interval]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun interval(interval: JsonField<Interval>) = apply {
                            this.interval = interval
                        }

                        /**
                         * The Merchant Category Codes (MCCs) this spending limit applies to. If not
                         * set, the limit applies to all transactions.
                         */
                        fun merchantCategoryCodes(
                            merchantCategoryCodes: List<MerchantCategoryCode>?
                        ) = merchantCategoryCodes(JsonField.ofNullable(merchantCategoryCodes))

                        /**
                         * Sets [Builder.merchantCategoryCodes] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.merchantCategoryCodes] with a well-typed
                         * `List<MerchantCategoryCode>` value instead. This method is primarily for
                         * setting the field to an undocumented or not yet supported value.
                         */
                        fun merchantCategoryCodes(
                            merchantCategoryCodes: JsonField<List<MerchantCategoryCode>>
                        ) = apply {
                            this.merchantCategoryCodes =
                                merchantCategoryCodes.map { it.toMutableList() }
                        }

                        /**
                         * Adds a single [MerchantCategoryCode] to [merchantCategoryCodes].
                         *
                         * @throws IllegalStateException if the field was previously set to a
                         *   non-list.
                         */
                        fun addMerchantCategoryCode(merchantCategoryCode: MerchantCategoryCode) =
                            apply {
                                merchantCategoryCodes =
                                    (merchantCategoryCodes ?: JsonField.of(mutableListOf())).also {
                                        checkKnown("merchantCategoryCodes", it)
                                            .add(merchantCategoryCode)
                                    }
                            }

                        /** The maximum settlement amount permitted in the given interval. */
                        fun settlementAmount(settlementAmount: Long) =
                            settlementAmount(JsonField.of(settlementAmount))

                        /**
                         * Sets [Builder.settlementAmount] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.settlementAmount] with a well-typed
                         * [Long] value instead. This method is primarily for setting the field to
                         * an undocumented or not yet supported value.
                         */
                        fun settlementAmount(settlementAmount: JsonField<Long>) = apply {
                            this.settlementAmount = settlementAmount
                        }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [SpendingLimit].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```kotlin
                         * .interval()
                         * .merchantCategoryCodes()
                         * .settlementAmount()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): SpendingLimit =
                            SpendingLimit(
                                checkRequired("interval", interval),
                                checkRequired("merchantCategoryCodes", merchantCategoryCodes).map {
                                    it.toImmutable()
                                },
                                checkRequired("settlementAmount", settlementAmount),
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws IncreaseInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): SpendingLimit = apply {
                        if (validated) {
                            return@apply
                        }

                        interval().validate()
                        merchantCategoryCodes()?.forEach { it.validate() }
                        settlementAmount()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: IncreaseInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    internal fun validity(): Int =
                        (interval.asKnown()?.validity() ?: 0) +
                            (merchantCategoryCodes.asKnown()?.sumOf { it.validity().toInt() }
                                ?: 0) +
                            (if (settlementAmount.asKnown() == null) 0 else 1)

                    /** The interval at which the spending limit is enforced. */
                    class Interval
                    @JsonCreator
                    private constructor(private val value: JsonField<String>) : Enum {

                        /**
                         * Returns this class instance's raw value.
                         *
                         * This is usually only useful if this instance was deserialized from data
                         * that doesn't match any known member, and you want to know that value. For
                         * example, if the SDK is on an older version than the API, then the API may
                         * respond with new members that the SDK is unaware of.
                         */
                        @com.fasterxml.jackson.annotation.JsonValue
                        fun _value(): JsonField<String> = value

                        companion object {

                            /** The spending limit applies over the lifetime of the card. */
                            val ALL_TIME = of("all_time")

                            /** The spending limit applies per transaction. */
                            val PER_TRANSACTION = of("per_transaction")

                            /**
                             * The spending limit applies per day. Resets nightly at midnight UTC.
                             */
                            val PER_DAY = of("per_day")

                            /**
                             * The spending limit applies per week. Resets weekly on Mondays at
                             * midnight UTC.
                             */
                            val PER_WEEK = of("per_week")

                            /**
                             * The spending limit applies per month. Resets on the first of the
                             * month, midnight UTC.
                             */
                            val PER_MONTH = of("per_month")

                            fun of(value: String) = Interval(JsonField.of(value))
                        }

                        /** An enum containing [Interval]'s known values. */
                        enum class Known {
                            /** The spending limit applies over the lifetime of the card. */
                            ALL_TIME,
                            /** The spending limit applies per transaction. */
                            PER_TRANSACTION,
                            /**
                             * The spending limit applies per day. Resets nightly at midnight UTC.
                             */
                            PER_DAY,
                            /**
                             * The spending limit applies per week. Resets weekly on Mondays at
                             * midnight UTC.
                             */
                            PER_WEEK,
                            /**
                             * The spending limit applies per month. Resets on the first of the
                             * month, midnight UTC.
                             */
                            PER_MONTH,
                        }

                        /**
                         * An enum containing [Interval]'s known values, as well as an [_UNKNOWN]
                         * member.
                         *
                         * An instance of [Interval] can contain an unknown value in a couple of
                         * cases:
                         * - It was deserialized from data that doesn't match any known member. For
                         *   example, if the SDK is on an older version than the API, then the API
                         *   may respond with new members that the SDK is unaware of.
                         * - It was constructed with an arbitrary value using the [of] method.
                         */
                        enum class Value {
                            /** The spending limit applies over the lifetime of the card. */
                            ALL_TIME,
                            /** The spending limit applies per transaction. */
                            PER_TRANSACTION,
                            /**
                             * The spending limit applies per day. Resets nightly at midnight UTC.
                             */
                            PER_DAY,
                            /**
                             * The spending limit applies per week. Resets weekly on Mondays at
                             * midnight UTC.
                             */
                            PER_WEEK,
                            /**
                             * The spending limit applies per month. Resets on the first of the
                             * month, midnight UTC.
                             */
                            PER_MONTH,
                            /**
                             * An enum member indicating that [Interval] was instantiated with an
                             * unknown value.
                             */
                            _UNKNOWN,
                        }

                        /**
                         * Returns an enum member corresponding to this class instance's value, or
                         * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                         *
                         * Use the [known] method instead if you're certain the value is always
                         * known or if you want to throw for the unknown case.
                         */
                        fun value(): Value =
                            when (this) {
                                ALL_TIME -> Value.ALL_TIME
                                PER_TRANSACTION -> Value.PER_TRANSACTION
                                PER_DAY -> Value.PER_DAY
                                PER_WEEK -> Value.PER_WEEK
                                PER_MONTH -> Value.PER_MONTH
                                else -> Value._UNKNOWN
                            }

                        /**
                         * Returns an enum member corresponding to this class instance's value.
                         *
                         * Use the [value] method instead if you're uncertain the value is always
                         * known and don't want to throw for the unknown case.
                         *
                         * @throws IncreaseInvalidDataException if this class instance's value is a
                         *   not a known member.
                         */
                        fun known(): Known =
                            when (this) {
                                ALL_TIME -> Known.ALL_TIME
                                PER_TRANSACTION -> Known.PER_TRANSACTION
                                PER_DAY -> Known.PER_DAY
                                PER_WEEK -> Known.PER_WEEK
                                PER_MONTH -> Known.PER_MONTH
                                else ->
                                    throw IncreaseInvalidDataException("Unknown Interval: $value")
                            }

                        /**
                         * Returns this class instance's primitive wire representation.
                         *
                         * This differs from the [toString] method because that method is primarily
                         * for debugging and generally doesn't throw.
                         *
                         * @throws IncreaseInvalidDataException if this class instance's value does
                         *   not have the expected primitive type.
                         */
                        fun asString(): String =
                            _value().asString()
                                ?: throw IncreaseInvalidDataException("Value is not a String")

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws IncreaseInvalidDataException if any value type in this object
                         *   doesn't match its expected type.
                         */
                        fun validate(): Interval = apply {
                            if (validated) {
                                return@apply
                            }

                            known()
                            validated = true
                        }

                        fun isValid(): Boolean =
                            try {
                                validate()
                                true
                            } catch (e: IncreaseInvalidDataException) {
                                false
                            }

                        /**
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is Interval && value == other.value
                        }

                        override fun hashCode() = value.hashCode()

                        override fun toString() = value.toString()
                    }

                    class MerchantCategoryCode
                    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                    private constructor(
                        private val code: JsonField<String>,
                        private val additionalProperties: MutableMap<String, JsonValue>,
                    ) {

                        @JsonCreator
                        private constructor(
                            @JsonProperty("code")
                            @ExcludeMissing
                            code: JsonField<String> = JsonMissing.of()
                        ) : this(code, mutableMapOf())

                        /**
                         * The Merchant Category Code (MCC).
                         *
                         * @throws IncreaseInvalidDataException if the JSON field has an unexpected
                         *   type or is unexpectedly missing or null (e.g. if the server responded
                         *   with an unexpected value).
                         */
                        fun code(): String = code.getRequired("code")

                        /**
                         * Returns the raw JSON value of [code].
                         *
                         * Unlike [code], this method doesn't throw if the JSON field has an
                         * unexpected type.
                         */
                        @JsonProperty("code") @ExcludeMissing fun _code(): JsonField<String> = code

                        @JsonAnySetter
                        private fun putAdditionalProperty(key: String, value: JsonValue) {
                            additionalProperties.put(key, value)
                        }

                        @JsonAnyGetter
                        @ExcludeMissing
                        fun _additionalProperties(): Map<String, JsonValue> =
                            Collections.unmodifiableMap(additionalProperties)

                        fun toBuilder() = Builder().from(this)

                        companion object {

                            /**
                             * Returns a mutable builder for constructing an instance of
                             * [MerchantCategoryCode].
                             *
                             * The following fields are required:
                             * ```kotlin
                             * .code()
                             * ```
                             */
                            fun builder() = Builder()
                        }

                        /** A builder for [MerchantCategoryCode]. */
                        class Builder internal constructor() {

                            private var code: JsonField<String>? = null
                            private var additionalProperties: MutableMap<String, JsonValue> =
                                mutableMapOf()

                            internal fun from(merchantCategoryCode: MerchantCategoryCode) = apply {
                                code = merchantCategoryCode.code
                                additionalProperties =
                                    merchantCategoryCode.additionalProperties.toMutableMap()
                            }

                            /** The Merchant Category Code (MCC). */
                            fun code(code: String) = code(JsonField.of(code))

                            /**
                             * Sets [Builder.code] to an arbitrary JSON value.
                             *
                             * You should usually call [Builder.code] with a well-typed [String]
                             * value instead. This method is primarily for setting the field to an
                             * undocumented or not yet supported value.
                             */
                            fun code(code: JsonField<String>) = apply { this.code = code }

                            fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                                apply {
                                    this.additionalProperties.clear()
                                    putAllAdditionalProperties(additionalProperties)
                                }

                            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                                additionalProperties.put(key, value)
                            }

                            fun putAllAdditionalProperties(
                                additionalProperties: Map<String, JsonValue>
                            ) = apply { this.additionalProperties.putAll(additionalProperties) }

                            fun removeAdditionalProperty(key: String) = apply {
                                additionalProperties.remove(key)
                            }

                            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                                keys.forEach(::removeAdditionalProperty)
                            }

                            /**
                             * Returns an immutable instance of [MerchantCategoryCode].
                             *
                             * Further updates to this [Builder] will not mutate the returned
                             * instance.
                             *
                             * The following fields are required:
                             * ```kotlin
                             * .code()
                             * ```
                             *
                             * @throws IllegalStateException if any required field is unset.
                             */
                            fun build(): MerchantCategoryCode =
                                MerchantCategoryCode(
                                    checkRequired("code", code),
                                    additionalProperties.toMutableMap(),
                                )
                        }

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws IncreaseInvalidDataException if any value type in this object
                         *   doesn't match its expected type.
                         */
                        fun validate(): MerchantCategoryCode = apply {
                            if (validated) {
                                return@apply
                            }

                            code()
                            validated = true
                        }

                        fun isValid(): Boolean =
                            try {
                                validate()
                                true
                            } catch (e: IncreaseInvalidDataException) {
                                false
                            }

                        /**
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        internal fun validity(): Int = (if (code.asKnown() == null) 0 else 1)

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is MerchantCategoryCode &&
                                code == other.code &&
                                additionalProperties == other.additionalProperties
                        }

                        private val hashCode: Int by lazy {
                            Objects.hash(code, additionalProperties)
                        }

                        override fun hashCode(): Int = hashCode

                        override fun toString() =
                            "MerchantCategoryCode{code=$code, additionalProperties=$additionalProperties}"
                    }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is SpendingLimit &&
                            interval == other.interval &&
                            merchantCategoryCodes == other.merchantCategoryCodes &&
                            settlementAmount == other.settlementAmount &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(
                            interval,
                            merchantCategoryCodes,
                            settlementAmount,
                            additionalProperties,
                        )
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "SpendingLimit{interval=$interval, merchantCategoryCodes=$merchantCategoryCodes, settlementAmount=$settlementAmount, additionalProperties=$additionalProperties}"
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is MultiUse &&
                        spendingLimits == other.spendingLimits &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(spendingLimits, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "MultiUse{spendingLimits=$spendingLimits, additionalProperties=$additionalProperties}"
            }

            /**
             * Controls for single-use cards. Required if and only if `category` is `single_use`.
             */
            class SingleUse
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val settlementAmount: JsonField<SettlementAmount>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("settlement_amount")
                    @ExcludeMissing
                    settlementAmount: JsonField<SettlementAmount> = JsonMissing.of()
                ) : this(settlementAmount, mutableMapOf())

                /**
                 * The settlement amount constraint for this single-use card.
                 *
                 * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or
                 *   is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun settlementAmount(): SettlementAmount =
                    settlementAmount.getRequired("settlement_amount")

                /**
                 * Returns the raw JSON value of [settlementAmount].
                 *
                 * Unlike [settlementAmount], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("settlement_amount")
                @ExcludeMissing
                fun _settlementAmount(): JsonField<SettlementAmount> = settlementAmount

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [SingleUse].
                     *
                     * The following fields are required:
                     * ```kotlin
                     * .settlementAmount()
                     * ```
                     */
                    fun builder() = Builder()
                }

                /** A builder for [SingleUse]. */
                class Builder internal constructor() {

                    private var settlementAmount: JsonField<SettlementAmount>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    internal fun from(singleUse: SingleUse) = apply {
                        settlementAmount = singleUse.settlementAmount
                        additionalProperties = singleUse.additionalProperties.toMutableMap()
                    }

                    /** The settlement amount constraint for this single-use card. */
                    fun settlementAmount(settlementAmount: SettlementAmount) =
                        settlementAmount(JsonField.of(settlementAmount))

                    /**
                     * Sets [Builder.settlementAmount] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.settlementAmount] with a well-typed
                     * [SettlementAmount] value instead. This method is primarily for setting the
                     * field to an undocumented or not yet supported value.
                     */
                    fun settlementAmount(settlementAmount: JsonField<SettlementAmount>) = apply {
                        this.settlementAmount = settlementAmount
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [SingleUse].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```kotlin
                     * .settlementAmount()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): SingleUse =
                        SingleUse(
                            checkRequired("settlementAmount", settlementAmount),
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws IncreaseInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): SingleUse = apply {
                    if (validated) {
                        return@apply
                    }

                    settlementAmount().validate()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: IncreaseInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                internal fun validity(): Int = (settlementAmount.asKnown()?.validity() ?: 0)

                /** The settlement amount constraint for this single-use card. */
                class SettlementAmount
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val comparison: JsonField<Comparison>,
                    private val value: JsonField<Long>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("comparison")
                        @ExcludeMissing
                        comparison: JsonField<Comparison> = JsonMissing.of(),
                        @JsonProperty("value")
                        @ExcludeMissing
                        value: JsonField<Long> = JsonMissing.of(),
                    ) : this(comparison, value, mutableMapOf())

                    /**
                     * The operator used to compare the settlement amount.
                     *
                     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type
                     *   or is unexpectedly missing or null (e.g. if the server responded with an
                     *   unexpected value).
                     */
                    fun comparison(): Comparison = comparison.getRequired("comparison")

                    /**
                     * The settlement amount value.
                     *
                     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type
                     *   or is unexpectedly missing or null (e.g. if the server responded with an
                     *   unexpected value).
                     */
                    fun value(): Long = value.getRequired("value")

                    /**
                     * Returns the raw JSON value of [comparison].
                     *
                     * Unlike [comparison], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("comparison")
                    @ExcludeMissing
                    fun _comparison(): JsonField<Comparison> = comparison

                    /**
                     * Returns the raw JSON value of [value].
                     *
                     * Unlike [value], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("value") @ExcludeMissing fun _value(): JsonField<Long> = value

                    @JsonAnySetter
                    private fun putAdditionalProperty(key: String, value: JsonValue) {
                        additionalProperties.put(key, value)
                    }

                    @JsonAnyGetter
                    @ExcludeMissing
                    fun _additionalProperties(): Map<String, JsonValue> =
                        Collections.unmodifiableMap(additionalProperties)

                    fun toBuilder() = Builder().from(this)

                    companion object {

                        /**
                         * Returns a mutable builder for constructing an instance of
                         * [SettlementAmount].
                         *
                         * The following fields are required:
                         * ```kotlin
                         * .comparison()
                         * .value()
                         * ```
                         */
                        fun builder() = Builder()
                    }

                    /** A builder for [SettlementAmount]. */
                    class Builder internal constructor() {

                        private var comparison: JsonField<Comparison>? = null
                        private var value: JsonField<Long>? = null
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        internal fun from(settlementAmount: SettlementAmount) = apply {
                            comparison = settlementAmount.comparison
                            value = settlementAmount.value
                            additionalProperties =
                                settlementAmount.additionalProperties.toMutableMap()
                        }

                        /** The operator used to compare the settlement amount. */
                        fun comparison(comparison: Comparison) =
                            comparison(JsonField.of(comparison))

                        /**
                         * Sets [Builder.comparison] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.comparison] with a well-typed
                         * [Comparison] value instead. This method is primarily for setting the
                         * field to an undocumented or not yet supported value.
                         */
                        fun comparison(comparison: JsonField<Comparison>) = apply {
                            this.comparison = comparison
                        }

                        /** The settlement amount value. */
                        fun value(value: Long) = value(JsonField.of(value))

                        /**
                         * Sets [Builder.value] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.value] with a well-typed [Long] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun value(value: JsonField<Long>) = apply { this.value = value }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [SettlementAmount].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```kotlin
                         * .comparison()
                         * .value()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): SettlementAmount =
                            SettlementAmount(
                                checkRequired("comparison", comparison),
                                checkRequired("value", value),
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws IncreaseInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): SettlementAmount = apply {
                        if (validated) {
                            return@apply
                        }

                        comparison().validate()
                        value()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: IncreaseInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    internal fun validity(): Int =
                        (comparison.asKnown()?.validity() ?: 0) +
                            (if (value.asKnown() == null) 0 else 1)

                    /** The operator used to compare the settlement amount. */
                    class Comparison
                    @JsonCreator
                    private constructor(private val value: JsonField<String>) : Enum {

                        /**
                         * Returns this class instance's raw value.
                         *
                         * This is usually only useful if this instance was deserialized from data
                         * that doesn't match any known member, and you want to know that value. For
                         * example, if the SDK is on an older version than the API, then the API may
                         * respond with new members that the SDK is unaware of.
                         */
                        @com.fasterxml.jackson.annotation.JsonValue
                        fun _value(): JsonField<String> = value

                        companion object {

                            /** The settlement amount must be exactly the specified value. */
                            val EQUALS = of("equals")

                            /**
                             * The settlement amount must be less than or equal to the specified
                             * value.
                             */
                            val LESS_THAN_OR_EQUALS = of("less_than_or_equals")

                            fun of(value: String) = Comparison(JsonField.of(value))
                        }

                        /** An enum containing [Comparison]'s known values. */
                        enum class Known {
                            /** The settlement amount must be exactly the specified value. */
                            EQUALS,
                            /**
                             * The settlement amount must be less than or equal to the specified
                             * value.
                             */
                            LESS_THAN_OR_EQUALS,
                        }

                        /**
                         * An enum containing [Comparison]'s known values, as well as an [_UNKNOWN]
                         * member.
                         *
                         * An instance of [Comparison] can contain an unknown value in a couple of
                         * cases:
                         * - It was deserialized from data that doesn't match any known member. For
                         *   example, if the SDK is on an older version than the API, then the API
                         *   may respond with new members that the SDK is unaware of.
                         * - It was constructed with an arbitrary value using the [of] method.
                         */
                        enum class Value {
                            /** The settlement amount must be exactly the specified value. */
                            EQUALS,
                            /**
                             * The settlement amount must be less than or equal to the specified
                             * value.
                             */
                            LESS_THAN_OR_EQUALS,
                            /**
                             * An enum member indicating that [Comparison] was instantiated with an
                             * unknown value.
                             */
                            _UNKNOWN,
                        }

                        /**
                         * Returns an enum member corresponding to this class instance's value, or
                         * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                         *
                         * Use the [known] method instead if you're certain the value is always
                         * known or if you want to throw for the unknown case.
                         */
                        fun value(): Value =
                            when (this) {
                                EQUALS -> Value.EQUALS
                                LESS_THAN_OR_EQUALS -> Value.LESS_THAN_OR_EQUALS
                                else -> Value._UNKNOWN
                            }

                        /**
                         * Returns an enum member corresponding to this class instance's value.
                         *
                         * Use the [value] method instead if you're uncertain the value is always
                         * known and don't want to throw for the unknown case.
                         *
                         * @throws IncreaseInvalidDataException if this class instance's value is a
                         *   not a known member.
                         */
                        fun known(): Known =
                            when (this) {
                                EQUALS -> Known.EQUALS
                                LESS_THAN_OR_EQUALS -> Known.LESS_THAN_OR_EQUALS
                                else ->
                                    throw IncreaseInvalidDataException("Unknown Comparison: $value")
                            }

                        /**
                         * Returns this class instance's primitive wire representation.
                         *
                         * This differs from the [toString] method because that method is primarily
                         * for debugging and generally doesn't throw.
                         *
                         * @throws IncreaseInvalidDataException if this class instance's value does
                         *   not have the expected primitive type.
                         */
                        fun asString(): String =
                            _value().asString()
                                ?: throw IncreaseInvalidDataException("Value is not a String")

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws IncreaseInvalidDataException if any value type in this object
                         *   doesn't match its expected type.
                         */
                        fun validate(): Comparison = apply {
                            if (validated) {
                                return@apply
                            }

                            known()
                            validated = true
                        }

                        fun isValid(): Boolean =
                            try {
                                validate()
                                true
                            } catch (e: IncreaseInvalidDataException) {
                                false
                            }

                        /**
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is Comparison && value == other.value
                        }

                        override fun hashCode() = value.hashCode()

                        override fun toString() = value.toString()
                    }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is SettlementAmount &&
                            comparison == other.comparison &&
                            value == other.value &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(comparison, value, additionalProperties)
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "SettlementAmount{comparison=$comparison, value=$value, additionalProperties=$additionalProperties}"
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is SingleUse &&
                        settlementAmount == other.settlementAmount &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(settlementAmount, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "SingleUse{settlementAmount=$settlementAmount, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Usage &&
                    category == other.category &&
                    multiUse == other.multiUse &&
                    singleUse == other.singleUse &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(category, multiUse, singleUse, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Usage{category=$category, multiUse=$multiUse, singleUse=$singleUse, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is AuthorizationControls &&
                merchantAcceptorIdentifier == other.merchantAcceptorIdentifier &&
                merchantCategoryCode == other.merchantCategoryCode &&
                merchantCountry == other.merchantCountry &&
                usage == other.usage &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                merchantAcceptorIdentifier,
                merchantCategoryCode,
                merchantCountry,
                usage,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "AuthorizationControls{merchantAcceptorIdentifier=$merchantAcceptorIdentifier, merchantCategoryCode=$merchantCategoryCode, merchantCountry=$merchantCountry, usage=$usage, additionalProperties=$additionalProperties}"
    }

    /** The Card's billing address. */
    class BillingAddress
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val city: JsonField<String>,
        private val line1: JsonField<String>,
        private val line2: JsonField<String>,
        private val postalCode: JsonField<String>,
        private val state: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("city") @ExcludeMissing city: JsonField<String> = JsonMissing.of(),
            @JsonProperty("line1") @ExcludeMissing line1: JsonField<String> = JsonMissing.of(),
            @JsonProperty("line2") @ExcludeMissing line2: JsonField<String> = JsonMissing.of(),
            @JsonProperty("postal_code")
            @ExcludeMissing
            postalCode: JsonField<String> = JsonMissing.of(),
            @JsonProperty("state") @ExcludeMissing state: JsonField<String> = JsonMissing.of(),
        ) : this(city, line1, line2, postalCode, state, mutableMapOf())

        /**
         * The city of the billing address.
         *
         * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun city(): String? = city.getNullable("city")

        /**
         * The first line of the billing address.
         *
         * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun line1(): String? = line1.getNullable("line1")

        /**
         * The second line of the billing address.
         *
         * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun line2(): String? = line2.getNullable("line2")

        /**
         * The postal code of the billing address.
         *
         * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun postalCode(): String? = postalCode.getNullable("postal_code")

        /**
         * The US state of the billing address.
         *
         * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun state(): String? = state.getNullable("state")

        /**
         * Returns the raw JSON value of [city].
         *
         * Unlike [city], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("city") @ExcludeMissing fun _city(): JsonField<String> = city

        /**
         * Returns the raw JSON value of [line1].
         *
         * Unlike [line1], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("line1") @ExcludeMissing fun _line1(): JsonField<String> = line1

        /**
         * Returns the raw JSON value of [line2].
         *
         * Unlike [line2], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("line2") @ExcludeMissing fun _line2(): JsonField<String> = line2

        /**
         * Returns the raw JSON value of [postalCode].
         *
         * Unlike [postalCode], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("postal_code")
        @ExcludeMissing
        fun _postalCode(): JsonField<String> = postalCode

        /**
         * Returns the raw JSON value of [state].
         *
         * Unlike [state], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("state") @ExcludeMissing fun _state(): JsonField<String> = state

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [BillingAddress].
             *
             * The following fields are required:
             * ```kotlin
             * .city()
             * .line1()
             * .line2()
             * .postalCode()
             * .state()
             * ```
             */
            fun builder() = Builder()
        }

        /** A builder for [BillingAddress]. */
        class Builder internal constructor() {

            private var city: JsonField<String>? = null
            private var line1: JsonField<String>? = null
            private var line2: JsonField<String>? = null
            private var postalCode: JsonField<String>? = null
            private var state: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(billingAddress: BillingAddress) = apply {
                city = billingAddress.city
                line1 = billingAddress.line1
                line2 = billingAddress.line2
                postalCode = billingAddress.postalCode
                state = billingAddress.state
                additionalProperties = billingAddress.additionalProperties.toMutableMap()
            }

            /** The city of the billing address. */
            fun city(city: String?) = city(JsonField.ofNullable(city))

            /**
             * Sets [Builder.city] to an arbitrary JSON value.
             *
             * You should usually call [Builder.city] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun city(city: JsonField<String>) = apply { this.city = city }

            /** The first line of the billing address. */
            fun line1(line1: String?) = line1(JsonField.ofNullable(line1))

            /**
             * Sets [Builder.line1] to an arbitrary JSON value.
             *
             * You should usually call [Builder.line1] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun line1(line1: JsonField<String>) = apply { this.line1 = line1 }

            /** The second line of the billing address. */
            fun line2(line2: String?) = line2(JsonField.ofNullable(line2))

            /**
             * Sets [Builder.line2] to an arbitrary JSON value.
             *
             * You should usually call [Builder.line2] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun line2(line2: JsonField<String>) = apply { this.line2 = line2 }

            /** The postal code of the billing address. */
            fun postalCode(postalCode: String?) = postalCode(JsonField.ofNullable(postalCode))

            /**
             * Sets [Builder.postalCode] to an arbitrary JSON value.
             *
             * You should usually call [Builder.postalCode] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun postalCode(postalCode: JsonField<String>) = apply { this.postalCode = postalCode }

            /** The US state of the billing address. */
            fun state(state: String?) = state(JsonField.ofNullable(state))

            /**
             * Sets [Builder.state] to an arbitrary JSON value.
             *
             * You should usually call [Builder.state] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun state(state: JsonField<String>) = apply { this.state = state }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [BillingAddress].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```kotlin
             * .city()
             * .line1()
             * .line2()
             * .postalCode()
             * .state()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): BillingAddress =
                BillingAddress(
                    checkRequired("city", city),
                    checkRequired("line1", line1),
                    checkRequired("line2", line2),
                    checkRequired("postalCode", postalCode),
                    checkRequired("state", state),
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws IncreaseInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): BillingAddress = apply {
            if (validated) {
                return@apply
            }

            city()
            line1()
            line2()
            postalCode()
            state()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: IncreaseInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        internal fun validity(): Int =
            (if (city.asKnown() == null) 0 else 1) +
                (if (line1.asKnown() == null) 0 else 1) +
                (if (line2.asKnown() == null) 0 else 1) +
                (if (postalCode.asKnown() == null) 0 else 1) +
                (if (state.asKnown() == null) 0 else 1)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is BillingAddress &&
                city == other.city &&
                line1 == other.line1 &&
                line2 == other.line2 &&
                postalCode == other.postalCode &&
                state == other.state &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(city, line1, line2, postalCode, state, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "BillingAddress{city=$city, line1=$line1, line2=$line2, postalCode=$postalCode, state=$state, additionalProperties=$additionalProperties}"
    }

    /** Details about the specific type of card program the Card was created with. */
    class CardProgram
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val commercialChoiceOmni: JsonField<CommercialChoiceOmni>,
        private val fleet: JsonField<Fleet>,
        private val programType: JsonField<ProgramType>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("commercial_choice_omni")
            @ExcludeMissing
            commercialChoiceOmni: JsonField<CommercialChoiceOmni> = JsonMissing.of(),
            @JsonProperty("fleet") @ExcludeMissing fleet: JsonField<Fleet> = JsonMissing.of(),
            @JsonProperty("program_type")
            @ExcludeMissing
            programType: JsonField<ProgramType> = JsonMissing.of(),
        ) : this(commercialChoiceOmni, fleet, programType, mutableMapOf())

        /**
         * Details for a Commercial Choice Omni card. Present if and only if `program_type` is equal
         * to `commercial_choice_omni`.
         *
         * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun commercialChoiceOmni(): CommercialChoiceOmni? =
            commercialChoiceOmni.getNullable("commercial_choice_omni")

        /**
         * Details for a fleet card. Present if and only if `program_type` is equal to `fleet`.
         *
         * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun fleet(): Fleet? = fleet.getNullable("fleet")

        /**
         * The type of card.
         *
         * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun programType(): ProgramType = programType.getRequired("program_type")

        /**
         * Returns the raw JSON value of [commercialChoiceOmni].
         *
         * Unlike [commercialChoiceOmni], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("commercial_choice_omni")
        @ExcludeMissing
        fun _commercialChoiceOmni(): JsonField<CommercialChoiceOmni> = commercialChoiceOmni

        /**
         * Returns the raw JSON value of [fleet].
         *
         * Unlike [fleet], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("fleet") @ExcludeMissing fun _fleet(): JsonField<Fleet> = fleet

        /**
         * Returns the raw JSON value of [programType].
         *
         * Unlike [programType], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("program_type")
        @ExcludeMissing
        fun _programType(): JsonField<ProgramType> = programType

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [CardProgram].
             *
             * The following fields are required:
             * ```kotlin
             * .commercialChoiceOmni()
             * .fleet()
             * .programType()
             * ```
             */
            fun builder() = Builder()
        }

        /** A builder for [CardProgram]. */
        class Builder internal constructor() {

            private var commercialChoiceOmni: JsonField<CommercialChoiceOmni>? = null
            private var fleet: JsonField<Fleet>? = null
            private var programType: JsonField<ProgramType>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(cardProgram: CardProgram) = apply {
                commercialChoiceOmni = cardProgram.commercialChoiceOmni
                fleet = cardProgram.fleet
                programType = cardProgram.programType
                additionalProperties = cardProgram.additionalProperties.toMutableMap()
            }

            /**
             * Details for a Commercial Choice Omni card. Present if and only if `program_type` is
             * equal to `commercial_choice_omni`.
             */
            fun commercialChoiceOmni(commercialChoiceOmni: CommercialChoiceOmni?) =
                commercialChoiceOmni(JsonField.ofNullable(commercialChoiceOmni))

            /**
             * Sets [Builder.commercialChoiceOmni] to an arbitrary JSON value.
             *
             * You should usually call [Builder.commercialChoiceOmni] with a well-typed
             * [CommercialChoiceOmni] value instead. This method is primarily for setting the field
             * to an undocumented or not yet supported value.
             */
            fun commercialChoiceOmni(commercialChoiceOmni: JsonField<CommercialChoiceOmni>) =
                apply {
                    this.commercialChoiceOmni = commercialChoiceOmni
                }

            /**
             * Details for a fleet card. Present if and only if `program_type` is equal to `fleet`.
             */
            fun fleet(fleet: Fleet?) = fleet(JsonField.ofNullable(fleet))

            /**
             * Sets [Builder.fleet] to an arbitrary JSON value.
             *
             * You should usually call [Builder.fleet] with a well-typed [Fleet] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun fleet(fleet: JsonField<Fleet>) = apply { this.fleet = fleet }

            /** The type of card. */
            fun programType(programType: ProgramType) = programType(JsonField.of(programType))

            /**
             * Sets [Builder.programType] to an arbitrary JSON value.
             *
             * You should usually call [Builder.programType] with a well-typed [ProgramType] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun programType(programType: JsonField<ProgramType>) = apply {
                this.programType = programType
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [CardProgram].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```kotlin
             * .commercialChoiceOmni()
             * .fleet()
             * .programType()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): CardProgram =
                CardProgram(
                    checkRequired("commercialChoiceOmni", commercialChoiceOmni),
                    checkRequired("fleet", fleet),
                    checkRequired("programType", programType),
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws IncreaseInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): CardProgram = apply {
            if (validated) {
                return@apply
            }

            commercialChoiceOmni()?.validate()
            fleet()?.validate()
            programType().validate()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: IncreaseInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        internal fun validity(): Int =
            (commercialChoiceOmni.asKnown()?.validity() ?: 0) +
                (fleet.asKnown()?.validity() ?: 0) +
                (programType.asKnown()?.validity() ?: 0)

        /**
         * Details for a Commercial Choice Omni card. Present if and only if `program_type` is equal
         * to `commercial_choice_omni`.
         */
        class CommercialChoiceOmni
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val rate: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("rate") @ExcludeMissing rate: JsonField<String> = JsonMissing.of()
            ) : this(rate, mutableMapOf())

            /**
             * The interchange rate for the card as a string containing a decimal number. For
             * example, 2.5% would be represented as "0.025".
             *
             * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun rate(): String? = rate.getNullable("rate")

            /**
             * Returns the raw JSON value of [rate].
             *
             * Unlike [rate], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("rate") @ExcludeMissing fun _rate(): JsonField<String> = rate

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            fun toBuilder() = Builder().from(this)

            companion object {

                /**
                 * Returns a mutable builder for constructing an instance of [CommercialChoiceOmni].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .rate()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [CommercialChoiceOmni]. */
            class Builder internal constructor() {

                private var rate: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(commercialChoiceOmni: CommercialChoiceOmni) = apply {
                    rate = commercialChoiceOmni.rate
                    additionalProperties = commercialChoiceOmni.additionalProperties.toMutableMap()
                }

                /**
                 * The interchange rate for the card as a string containing a decimal number. For
                 * example, 2.5% would be represented as "0.025".
                 */
                fun rate(rate: String?) = rate(JsonField.ofNullable(rate))

                /**
                 * Sets [Builder.rate] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.rate] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun rate(rate: JsonField<String>) = apply { this.rate = rate }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [CommercialChoiceOmni].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .rate()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): CommercialChoiceOmni =
                    CommercialChoiceOmni(
                        checkRequired("rate", rate),
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws IncreaseInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): CommercialChoiceOmni = apply {
                if (validated) {
                    return@apply
                }

                rate()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: IncreaseInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int = (if (rate.asKnown() == null) 0 else 1)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is CommercialChoiceOmni &&
                    rate == other.rate &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(rate, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "CommercialChoiceOmni{rate=$rate, additionalProperties=$additionalProperties}"
        }

        /** Details for a fleet card. Present if and only if `program_type` is equal to `fleet`. */
        class Fleet
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val prompts: JsonField<List<Prompt>>,
            private val purchaseRestrictions: JsonField<PurchaseRestrictions>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("prompts")
                @ExcludeMissing
                prompts: JsonField<List<Prompt>> = JsonMissing.of(),
                @JsonProperty("purchase_restrictions")
                @ExcludeMissing
                purchaseRestrictions: JsonField<PurchaseRestrictions> = JsonMissing.of(),
            ) : this(prompts, purchaseRestrictions, mutableMapOf())

            /**
             * The data the terminal prompts the cardholder for when the card is used, in order. If
             * not present, the cardholder is not prompted.
             *
             * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun prompts(): List<Prompt>? = prompts.getNullable("prompts")

            /**
             * Restricts what the card can be used to purchase at fuel merchants. If not present,
             * the card is not restricted.
             *
             * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun purchaseRestrictions(): PurchaseRestrictions? =
                purchaseRestrictions.getNullable("purchase_restrictions")

            /**
             * Returns the raw JSON value of [prompts].
             *
             * Unlike [prompts], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("prompts")
            @ExcludeMissing
            fun _prompts(): JsonField<List<Prompt>> = prompts

            /**
             * Returns the raw JSON value of [purchaseRestrictions].
             *
             * Unlike [purchaseRestrictions], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("purchase_restrictions")
            @ExcludeMissing
            fun _purchaseRestrictions(): JsonField<PurchaseRestrictions> = purchaseRestrictions

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            fun toBuilder() = Builder().from(this)

            companion object {

                /**
                 * Returns a mutable builder for constructing an instance of [Fleet].
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .prompts()
                 * .purchaseRestrictions()
                 * ```
                 */
                fun builder() = Builder()
            }

            /** A builder for [Fleet]. */
            class Builder internal constructor() {

                private var prompts: JsonField<MutableList<Prompt>>? = null
                private var purchaseRestrictions: JsonField<PurchaseRestrictions>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                internal fun from(fleet: Fleet) = apply {
                    prompts = fleet.prompts.map { it.toMutableList() }
                    purchaseRestrictions = fleet.purchaseRestrictions
                    additionalProperties = fleet.additionalProperties.toMutableMap()
                }

                /**
                 * The data the terminal prompts the cardholder for when the card is used, in order.
                 * If not present, the cardholder is not prompted.
                 */
                fun prompts(prompts: List<Prompt>?) = prompts(JsonField.ofNullable(prompts))

                /**
                 * Sets [Builder.prompts] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.prompts] with a well-typed `List<Prompt>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun prompts(prompts: JsonField<List<Prompt>>) = apply {
                    this.prompts = prompts.map { it.toMutableList() }
                }

                /**
                 * Adds a single [Prompt] to [prompts].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addPrompt(prompt: Prompt) = apply {
                    prompts =
                        (prompts ?: JsonField.of(mutableListOf())).also {
                            checkKnown("prompts", it).add(prompt)
                        }
                }

                /**
                 * Restricts what the card can be used to purchase at fuel merchants. If not
                 * present, the card is not restricted.
                 */
                fun purchaseRestrictions(purchaseRestrictions: PurchaseRestrictions?) =
                    purchaseRestrictions(JsonField.ofNullable(purchaseRestrictions))

                /**
                 * Sets [Builder.purchaseRestrictions] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.purchaseRestrictions] with a well-typed
                 * [PurchaseRestrictions] value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun purchaseRestrictions(purchaseRestrictions: JsonField<PurchaseRestrictions>) =
                    apply {
                        this.purchaseRestrictions = purchaseRestrictions
                    }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Fleet].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```kotlin
                 * .prompts()
                 * .purchaseRestrictions()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Fleet =
                    Fleet(
                        checkRequired("prompts", prompts).map { it.toImmutable() },
                        checkRequired("purchaseRestrictions", purchaseRestrictions),
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws IncreaseInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): Fleet = apply {
                if (validated) {
                    return@apply
                }

                prompts()?.forEach { it.validate() }
                purchaseRestrictions()?.validate()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: IncreaseInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int =
                (prompts.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                    (purchaseRestrictions.asKnown()?.validity() ?: 0)

            class Prompt
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val category: JsonField<Category>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("category")
                    @ExcludeMissing
                    category: JsonField<Category> = JsonMissing.of()
                ) : this(category, mutableMapOf())

                /**
                 * The data to prompt for.
                 *
                 * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or
                 *   is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun category(): Category = category.getRequired("category")

                /**
                 * Returns the raw JSON value of [category].
                 *
                 * Unlike [category], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("category")
                @ExcludeMissing
                fun _category(): JsonField<Category> = category

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [Prompt].
                     *
                     * The following fields are required:
                     * ```kotlin
                     * .category()
                     * ```
                     */
                    fun builder() = Builder()
                }

                /** A builder for [Prompt]. */
                class Builder internal constructor() {

                    private var category: JsonField<Category>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    internal fun from(prompt: Prompt) = apply {
                        category = prompt.category
                        additionalProperties = prompt.additionalProperties.toMutableMap()
                    }

                    /** The data to prompt for. */
                    fun category(category: Category) = category(JsonField.of(category))

                    /**
                     * Sets [Builder.category] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.category] with a well-typed [Category] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun category(category: JsonField<Category>) = apply { this.category = category }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Prompt].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```kotlin
                     * .category()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Prompt =
                        Prompt(
                            checkRequired("category", category),
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws IncreaseInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): Prompt = apply {
                    if (validated) {
                        return@apply
                    }

                    category().validate()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: IncreaseInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                internal fun validity(): Int = (category.asKnown()?.validity() ?: 0)

                /** The data to prompt for. */
                class Category
                @JsonCreator
                private constructor(private val value: JsonField<String>) : Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        /** A generic identifier. The terminal prompts for "User ID". */
                        val GENERIC_IDENTIFIER = of("generic_identifier")

                        /** The identifier of the vehicle. */
                        val VEHICLE_IDENTIFIER = of("vehicle_identifier")

                        /** The identifier of the driver. */
                        val DRIVER_IDENTIFIER = of("driver_identifier")

                        /** The odometer reading of the vehicle. */
                        val ODOMETER_READING = of("odometer_reading")

                        /** The trailer number. */
                        val TRAILER_NUMBER = of("trailer_number")

                        /** The employee number. */
                        val EMPLOYEE_NUMBER = of("employee_number")

                        /**
                         * The work order or purchase order number. Do not use this for cards that
                         * are also stored on file with merchants.
                         */
                        val WORK_ORDER_OR_PURCHASE_ORDER_NUMBER =
                            of("work_order_or_purchase_order_number")

                        fun of(value: String) = Category(JsonField.of(value))
                    }

                    /** An enum containing [Category]'s known values. */
                    enum class Known {
                        /** A generic identifier. The terminal prompts for "User ID". */
                        GENERIC_IDENTIFIER,
                        /** The identifier of the vehicle. */
                        VEHICLE_IDENTIFIER,
                        /** The identifier of the driver. */
                        DRIVER_IDENTIFIER,
                        /** The odometer reading of the vehicle. */
                        ODOMETER_READING,
                        /** The trailer number. */
                        TRAILER_NUMBER,
                        /** The employee number. */
                        EMPLOYEE_NUMBER,
                        /**
                         * The work order or purchase order number. Do not use this for cards that
                         * are also stored on file with merchants.
                         */
                        WORK_ORDER_OR_PURCHASE_ORDER_NUMBER,
                    }

                    /**
                     * An enum containing [Category]'s known values, as well as an [_UNKNOWN]
                     * member.
                     *
                     * An instance of [Category] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        /** A generic identifier. The terminal prompts for "User ID". */
                        GENERIC_IDENTIFIER,
                        /** The identifier of the vehicle. */
                        VEHICLE_IDENTIFIER,
                        /** The identifier of the driver. */
                        DRIVER_IDENTIFIER,
                        /** The odometer reading of the vehicle. */
                        ODOMETER_READING,
                        /** The trailer number. */
                        TRAILER_NUMBER,
                        /** The employee number. */
                        EMPLOYEE_NUMBER,
                        /**
                         * The work order or purchase order number. Do not use this for cards that
                         * are also stored on file with merchants.
                         */
                        WORK_ORDER_OR_PURCHASE_ORDER_NUMBER,
                        /**
                         * An enum member indicating that [Category] was instantiated with an
                         * unknown value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            GENERIC_IDENTIFIER -> Value.GENERIC_IDENTIFIER
                            VEHICLE_IDENTIFIER -> Value.VEHICLE_IDENTIFIER
                            DRIVER_IDENTIFIER -> Value.DRIVER_IDENTIFIER
                            ODOMETER_READING -> Value.ODOMETER_READING
                            TRAILER_NUMBER -> Value.TRAILER_NUMBER
                            EMPLOYEE_NUMBER -> Value.EMPLOYEE_NUMBER
                            WORK_ORDER_OR_PURCHASE_ORDER_NUMBER ->
                                Value.WORK_ORDER_OR_PURCHASE_ORDER_NUMBER
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws IncreaseInvalidDataException if this class instance's value is a not
                     *   a known member.
                     */
                    fun known(): Known =
                        when (this) {
                            GENERIC_IDENTIFIER -> Known.GENERIC_IDENTIFIER
                            VEHICLE_IDENTIFIER -> Known.VEHICLE_IDENTIFIER
                            DRIVER_IDENTIFIER -> Known.DRIVER_IDENTIFIER
                            ODOMETER_READING -> Known.ODOMETER_READING
                            TRAILER_NUMBER -> Known.TRAILER_NUMBER
                            EMPLOYEE_NUMBER -> Known.EMPLOYEE_NUMBER
                            WORK_ORDER_OR_PURCHASE_ORDER_NUMBER ->
                                Known.WORK_ORDER_OR_PURCHASE_ORDER_NUMBER
                            else -> throw IncreaseInvalidDataException("Unknown Category: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws IncreaseInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString()
                            ?: throw IncreaseInvalidDataException("Value is not a String")

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws IncreaseInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): Category = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: IncreaseInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Category && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Prompt &&
                        category == other.category &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy { Objects.hash(category, additionalProperties) }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Prompt{category=$category, additionalProperties=$additionalProperties}"
            }

            /**
             * Restricts what the card can be used to purchase at fuel merchants. If not present,
             * the card is not restricted.
             */
            class PurchaseRestrictions
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val allowedCategories: JsonField<List<AllowedCategory>>,
                private val allowedGasolineGrades: JsonField<List<AllowedGasolineGrade>>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("allowed_categories")
                    @ExcludeMissing
                    allowedCategories: JsonField<List<AllowedCategory>> = JsonMissing.of(),
                    @JsonProperty("allowed_gasoline_grades")
                    @ExcludeMissing
                    allowedGasolineGrades: JsonField<List<AllowedGasolineGrade>> = JsonMissing.of(),
                ) : this(allowedCategories, allowedGasolineGrades, mutableMapOf())

                /**
                 * The categories of products and services the card can be used to purchase.
                 * Purchases in every other category are restricted.
                 *
                 * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or
                 *   is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun allowedCategories(): List<AllowedCategory> =
                    allowedCategories.getRequired("allowed_categories")

                /**
                 * The grades of gasoline the card can be used to purchase. If not present, every
                 * grade is allowed.
                 *
                 * @throws IncreaseInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun allowedGasolineGrades(): List<AllowedGasolineGrade>? =
                    allowedGasolineGrades.getNullable("allowed_gasoline_grades")

                /**
                 * Returns the raw JSON value of [allowedCategories].
                 *
                 * Unlike [allowedCategories], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("allowed_categories")
                @ExcludeMissing
                fun _allowedCategories(): JsonField<List<AllowedCategory>> = allowedCategories

                /**
                 * Returns the raw JSON value of [allowedGasolineGrades].
                 *
                 * Unlike [allowedGasolineGrades], this method doesn't throw if the JSON field has
                 * an unexpected type.
                 */
                @JsonProperty("allowed_gasoline_grades")
                @ExcludeMissing
                fun _allowedGasolineGrades(): JsonField<List<AllowedGasolineGrade>> =
                    allowedGasolineGrades

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of
                     * [PurchaseRestrictions].
                     *
                     * The following fields are required:
                     * ```kotlin
                     * .allowedCategories()
                     * .allowedGasolineGrades()
                     * ```
                     */
                    fun builder() = Builder()
                }

                /** A builder for [PurchaseRestrictions]. */
                class Builder internal constructor() {

                    private var allowedCategories: JsonField<MutableList<AllowedCategory>>? = null
                    private var allowedGasolineGrades:
                        JsonField<MutableList<AllowedGasolineGrade>>? =
                        null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    internal fun from(purchaseRestrictions: PurchaseRestrictions) = apply {
                        allowedCategories =
                            purchaseRestrictions.allowedCategories.map { it.toMutableList() }
                        allowedGasolineGrades =
                            purchaseRestrictions.allowedGasolineGrades.map { it.toMutableList() }
                        additionalProperties =
                            purchaseRestrictions.additionalProperties.toMutableMap()
                    }

                    /**
                     * The categories of products and services the card can be used to purchase.
                     * Purchases in every other category are restricted.
                     */
                    fun allowedCategories(allowedCategories: List<AllowedCategory>) =
                        allowedCategories(JsonField.of(allowedCategories))

                    /**
                     * Sets [Builder.allowedCategories] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.allowedCategories] with a well-typed
                     * `List<AllowedCategory>` value instead. This method is primarily for setting
                     * the field to an undocumented or not yet supported value.
                     */
                    fun allowedCategories(allowedCategories: JsonField<List<AllowedCategory>>) =
                        apply {
                            this.allowedCategories = allowedCategories.map { it.toMutableList() }
                        }

                    /**
                     * Adds a single [AllowedCategory] to [allowedCategories].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addAllowedCategory(allowedCategory: AllowedCategory) = apply {
                        allowedCategories =
                            (allowedCategories ?: JsonField.of(mutableListOf())).also {
                                checkKnown("allowedCategories", it).add(allowedCategory)
                            }
                    }

                    /**
                     * The grades of gasoline the card can be used to purchase. If not present,
                     * every grade is allowed.
                     */
                    fun allowedGasolineGrades(allowedGasolineGrades: List<AllowedGasolineGrade>?) =
                        allowedGasolineGrades(JsonField.ofNullable(allowedGasolineGrades))

                    /**
                     * Sets [Builder.allowedGasolineGrades] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.allowedGasolineGrades] with a well-typed
                     * `List<AllowedGasolineGrade>` value instead. This method is primarily for
                     * setting the field to an undocumented or not yet supported value.
                     */
                    fun allowedGasolineGrades(
                        allowedGasolineGrades: JsonField<List<AllowedGasolineGrade>>
                    ) = apply {
                        this.allowedGasolineGrades =
                            allowedGasolineGrades.map { it.toMutableList() }
                    }

                    /**
                     * Adds a single [AllowedGasolineGrade] to [allowedGasolineGrades].
                     *
                     * @throws IllegalStateException if the field was previously set to a non-list.
                     */
                    fun addAllowedGasolineGrade(allowedGasolineGrade: AllowedGasolineGrade) =
                        apply {
                            allowedGasolineGrades =
                                (allowedGasolineGrades ?: JsonField.of(mutableListOf())).also {
                                    checkKnown("allowedGasolineGrades", it)
                                        .add(allowedGasolineGrade)
                                }
                        }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [PurchaseRestrictions].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```kotlin
                     * .allowedCategories()
                     * .allowedGasolineGrades()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): PurchaseRestrictions =
                        PurchaseRestrictions(
                            checkRequired("allowedCategories", allowedCategories).map {
                                it.toImmutable()
                            },
                            checkRequired("allowedGasolineGrades", allowedGasolineGrades).map {
                                it.toImmutable()
                            },
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws IncreaseInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): PurchaseRestrictions = apply {
                    if (validated) {
                        return@apply
                    }

                    allowedCategories().forEach { it.validate() }
                    allowedGasolineGrades()?.forEach { it.validate() }
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: IncreaseInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                internal fun validity(): Int =
                    (allowedCategories.asKnown()?.sumOf { it.validity().toInt() } ?: 0) +
                        (allowedGasolineGrades.asKnown()?.sumOf { it.validity().toInt() } ?: 0)

                class AllowedCategory
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val category: JsonField<Category>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("category")
                        @ExcludeMissing
                        category: JsonField<Category> = JsonMissing.of()
                    ) : this(category, mutableMapOf())

                    /**
                     * The category that is allowed.
                     *
                     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type
                     *   or is unexpectedly missing or null (e.g. if the server responded with an
                     *   unexpected value).
                     */
                    fun category(): Category = category.getRequired("category")

                    /**
                     * Returns the raw JSON value of [category].
                     *
                     * Unlike [category], this method doesn't throw if the JSON field has an
                     * unexpected type.
                     */
                    @JsonProperty("category")
                    @ExcludeMissing
                    fun _category(): JsonField<Category> = category

                    @JsonAnySetter
                    private fun putAdditionalProperty(key: String, value: JsonValue) {
                        additionalProperties.put(key, value)
                    }

                    @JsonAnyGetter
                    @ExcludeMissing
                    fun _additionalProperties(): Map<String, JsonValue> =
                        Collections.unmodifiableMap(additionalProperties)

                    fun toBuilder() = Builder().from(this)

                    companion object {

                        /**
                         * Returns a mutable builder for constructing an instance of
                         * [AllowedCategory].
                         *
                         * The following fields are required:
                         * ```kotlin
                         * .category()
                         * ```
                         */
                        fun builder() = Builder()
                    }

                    /** A builder for [AllowedCategory]. */
                    class Builder internal constructor() {

                        private var category: JsonField<Category>? = null
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        internal fun from(allowedCategory: AllowedCategory) = apply {
                            category = allowedCategory.category
                            additionalProperties =
                                allowedCategory.additionalProperties.toMutableMap()
                        }

                        /** The category that is allowed. */
                        fun category(category: Category) = category(JsonField.of(category))

                        /**
                         * Sets [Builder.category] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.category] with a well-typed [Category]
                         * value instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun category(category: JsonField<Category>) = apply {
                            this.category = category
                        }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [AllowedCategory].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```kotlin
                         * .category()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): AllowedCategory =
                            AllowedCategory(
                                checkRequired("category", category),
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws IncreaseInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): AllowedCategory = apply {
                        if (validated) {
                            return@apply
                        }

                        category().validate()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: IncreaseInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    internal fun validity(): Int = (category.asKnown()?.validity() ?: 0)

                    /** The category that is allowed. */
                    class Category
                    @JsonCreator
                    private constructor(private val value: JsonField<String>) : Enum {

                        /**
                         * Returns this class instance's raw value.
                         *
                         * This is usually only useful if this instance was deserialized from data
                         * that doesn't match any known member, and you want to know that value. For
                         * example, if the SDK is on an older version than the API, then the API may
                         * respond with new members that the SDK is unaware of.
                         */
                        @com.fasterxml.jackson.annotation.JsonValue
                        fun _value(): JsonField<String> = value

                        companion object {

                            /** Dispensed gasoline, including ethanol blends. */
                            val GASOLINE = of("gasoline")

                            /**
                             * Dispensed diesel, including biodiesel, diesel exhaust fluid, and
                             * heating oil.
                             */
                            val DIESEL = of("diesel")

                            /**
                             * Dispensed off-road fuels, such as non-taxable gasoline and diesel and
                             * reefer fuel.
                             */
                            val OFF_ROAD_FUEL = of("off_road_fuel")

                            /** Electric vehicle charging. */
                            val ELECTRIC_VEHICLE_CHARGING = of("electric_vehicle_charging")

                            /**
                             * Dispensed compressed or liquefied natural gas, including hydrogen
                             * blends.
                             */
                            val NATURAL_GAS = of("natural_gas")

                            /** Dispensed kerosene. */
                            val KEROSENE = of("kerosene")

                            /** Aviation fuels. */
                            val AVIATION_FUEL = of("aviation_fuel")

                            /** Marine fuels. */
                            val MARINE_FUEL = of("marine_fuel")

                            /**
                             * Packaged fuels sold in bulk, including containers of diesel exhaust
                             * fluid.
                             */
                            val PACKAGED_FUEL = of("packaged_fuel")

                            /**
                             * Vehicle products and services, such as motor oil, car washes, and
                             * repairs.
                             */
                            val VEHICLE_PRODUCTS_AND_SERVICES = of("vehicle_products_and_services")

                            /** Aviation products and services. */
                            val AVIATION_PRODUCTS_AND_SERVICES =
                                of("aviation_products_and_services")

                            /** Marine products and services. */
                            val MARINE_PRODUCTS_AND_SERVICES = of("marine_products_and_services")

                            /** General merchandise. */
                            val MERCHANDISE = of("merchandise")

                            /** Store services. */
                            val STORE_SERVICES = of("store_services")

                            /** Tobacco products. */
                            val TOBACCO = of("tobacco")

                            /** Alcohol. */
                            val ALCOHOL = of("alcohol")

                            /** Food and non-alcoholic beverages. */
                            val FOOD = of("food")

                            /** Lottery tickets. */
                            val LOTTERY = of("lottery")

                            /** Money orders. */
                            val MONEY_ORDERS = of("money_orders")

                            /** Health and beauty care products. */
                            val HEALTH_AND_BEAUTY = of("health_and_beauty")

                            /** General publications, such as newspapers and magazines. */
                            val GENERAL_PUBLICATIONS = of("general_publications")

                            /** Prepaid cards and bill payments. */
                            val PREPAID_AND_BILL_PAY = of("prepaid_and_bill_pay")

                            /** Cannabinoid products. */
                            val CANNABINOIDS = of("cannabinoids")

                            fun of(value: String) = Category(JsonField.of(value))
                        }

                        /** An enum containing [Category]'s known values. */
                        enum class Known {
                            /** Dispensed gasoline, including ethanol blends. */
                            GASOLINE,
                            /**
                             * Dispensed diesel, including biodiesel, diesel exhaust fluid, and
                             * heating oil.
                             */
                            DIESEL,
                            /**
                             * Dispensed off-road fuels, such as non-taxable gasoline and diesel and
                             * reefer fuel.
                             */
                            OFF_ROAD_FUEL,
                            /** Electric vehicle charging. */
                            ELECTRIC_VEHICLE_CHARGING,
                            /**
                             * Dispensed compressed or liquefied natural gas, including hydrogen
                             * blends.
                             */
                            NATURAL_GAS,
                            /** Dispensed kerosene. */
                            KEROSENE,
                            /** Aviation fuels. */
                            AVIATION_FUEL,
                            /** Marine fuels. */
                            MARINE_FUEL,
                            /**
                             * Packaged fuels sold in bulk, including containers of diesel exhaust
                             * fluid.
                             */
                            PACKAGED_FUEL,
                            /**
                             * Vehicle products and services, such as motor oil, car washes, and
                             * repairs.
                             */
                            VEHICLE_PRODUCTS_AND_SERVICES,
                            /** Aviation products and services. */
                            AVIATION_PRODUCTS_AND_SERVICES,
                            /** Marine products and services. */
                            MARINE_PRODUCTS_AND_SERVICES,
                            /** General merchandise. */
                            MERCHANDISE,
                            /** Store services. */
                            STORE_SERVICES,
                            /** Tobacco products. */
                            TOBACCO,
                            /** Alcohol. */
                            ALCOHOL,
                            /** Food and non-alcoholic beverages. */
                            FOOD,
                            /** Lottery tickets. */
                            LOTTERY,
                            /** Money orders. */
                            MONEY_ORDERS,
                            /** Health and beauty care products. */
                            HEALTH_AND_BEAUTY,
                            /** General publications, such as newspapers and magazines. */
                            GENERAL_PUBLICATIONS,
                            /** Prepaid cards and bill payments. */
                            PREPAID_AND_BILL_PAY,
                            /** Cannabinoid products. */
                            CANNABINOIDS,
                        }

                        /**
                         * An enum containing [Category]'s known values, as well as an [_UNKNOWN]
                         * member.
                         *
                         * An instance of [Category] can contain an unknown value in a couple of
                         * cases:
                         * - It was deserialized from data that doesn't match any known member. For
                         *   example, if the SDK is on an older version than the API, then the API
                         *   may respond with new members that the SDK is unaware of.
                         * - It was constructed with an arbitrary value using the [of] method.
                         */
                        enum class Value {
                            /** Dispensed gasoline, including ethanol blends. */
                            GASOLINE,
                            /**
                             * Dispensed diesel, including biodiesel, diesel exhaust fluid, and
                             * heating oil.
                             */
                            DIESEL,
                            /**
                             * Dispensed off-road fuels, such as non-taxable gasoline and diesel and
                             * reefer fuel.
                             */
                            OFF_ROAD_FUEL,
                            /** Electric vehicle charging. */
                            ELECTRIC_VEHICLE_CHARGING,
                            /**
                             * Dispensed compressed or liquefied natural gas, including hydrogen
                             * blends.
                             */
                            NATURAL_GAS,
                            /** Dispensed kerosene. */
                            KEROSENE,
                            /** Aviation fuels. */
                            AVIATION_FUEL,
                            /** Marine fuels. */
                            MARINE_FUEL,
                            /**
                             * Packaged fuels sold in bulk, including containers of diesel exhaust
                             * fluid.
                             */
                            PACKAGED_FUEL,
                            /**
                             * Vehicle products and services, such as motor oil, car washes, and
                             * repairs.
                             */
                            VEHICLE_PRODUCTS_AND_SERVICES,
                            /** Aviation products and services. */
                            AVIATION_PRODUCTS_AND_SERVICES,
                            /** Marine products and services. */
                            MARINE_PRODUCTS_AND_SERVICES,
                            /** General merchandise. */
                            MERCHANDISE,
                            /** Store services. */
                            STORE_SERVICES,
                            /** Tobacco products. */
                            TOBACCO,
                            /** Alcohol. */
                            ALCOHOL,
                            /** Food and non-alcoholic beverages. */
                            FOOD,
                            /** Lottery tickets. */
                            LOTTERY,
                            /** Money orders. */
                            MONEY_ORDERS,
                            /** Health and beauty care products. */
                            HEALTH_AND_BEAUTY,
                            /** General publications, such as newspapers and magazines. */
                            GENERAL_PUBLICATIONS,
                            /** Prepaid cards and bill payments. */
                            PREPAID_AND_BILL_PAY,
                            /** Cannabinoid products. */
                            CANNABINOIDS,
                            /**
                             * An enum member indicating that [Category] was instantiated with an
                             * unknown value.
                             */
                            _UNKNOWN,
                        }

                        /**
                         * Returns an enum member corresponding to this class instance's value, or
                         * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                         *
                         * Use the [known] method instead if you're certain the value is always
                         * known or if you want to throw for the unknown case.
                         */
                        fun value(): Value =
                            when (this) {
                                GASOLINE -> Value.GASOLINE
                                DIESEL -> Value.DIESEL
                                OFF_ROAD_FUEL -> Value.OFF_ROAD_FUEL
                                ELECTRIC_VEHICLE_CHARGING -> Value.ELECTRIC_VEHICLE_CHARGING
                                NATURAL_GAS -> Value.NATURAL_GAS
                                KEROSENE -> Value.KEROSENE
                                AVIATION_FUEL -> Value.AVIATION_FUEL
                                MARINE_FUEL -> Value.MARINE_FUEL
                                PACKAGED_FUEL -> Value.PACKAGED_FUEL
                                VEHICLE_PRODUCTS_AND_SERVICES -> Value.VEHICLE_PRODUCTS_AND_SERVICES
                                AVIATION_PRODUCTS_AND_SERVICES ->
                                    Value.AVIATION_PRODUCTS_AND_SERVICES
                                MARINE_PRODUCTS_AND_SERVICES -> Value.MARINE_PRODUCTS_AND_SERVICES
                                MERCHANDISE -> Value.MERCHANDISE
                                STORE_SERVICES -> Value.STORE_SERVICES
                                TOBACCO -> Value.TOBACCO
                                ALCOHOL -> Value.ALCOHOL
                                FOOD -> Value.FOOD
                                LOTTERY -> Value.LOTTERY
                                MONEY_ORDERS -> Value.MONEY_ORDERS
                                HEALTH_AND_BEAUTY -> Value.HEALTH_AND_BEAUTY
                                GENERAL_PUBLICATIONS -> Value.GENERAL_PUBLICATIONS
                                PREPAID_AND_BILL_PAY -> Value.PREPAID_AND_BILL_PAY
                                CANNABINOIDS -> Value.CANNABINOIDS
                                else -> Value._UNKNOWN
                            }

                        /**
                         * Returns an enum member corresponding to this class instance's value.
                         *
                         * Use the [value] method instead if you're uncertain the value is always
                         * known and don't want to throw for the unknown case.
                         *
                         * @throws IncreaseInvalidDataException if this class instance's value is a
                         *   not a known member.
                         */
                        fun known(): Known =
                            when (this) {
                                GASOLINE -> Known.GASOLINE
                                DIESEL -> Known.DIESEL
                                OFF_ROAD_FUEL -> Known.OFF_ROAD_FUEL
                                ELECTRIC_VEHICLE_CHARGING -> Known.ELECTRIC_VEHICLE_CHARGING
                                NATURAL_GAS -> Known.NATURAL_GAS
                                KEROSENE -> Known.KEROSENE
                                AVIATION_FUEL -> Known.AVIATION_FUEL
                                MARINE_FUEL -> Known.MARINE_FUEL
                                PACKAGED_FUEL -> Known.PACKAGED_FUEL
                                VEHICLE_PRODUCTS_AND_SERVICES -> Known.VEHICLE_PRODUCTS_AND_SERVICES
                                AVIATION_PRODUCTS_AND_SERVICES ->
                                    Known.AVIATION_PRODUCTS_AND_SERVICES
                                MARINE_PRODUCTS_AND_SERVICES -> Known.MARINE_PRODUCTS_AND_SERVICES
                                MERCHANDISE -> Known.MERCHANDISE
                                STORE_SERVICES -> Known.STORE_SERVICES
                                TOBACCO -> Known.TOBACCO
                                ALCOHOL -> Known.ALCOHOL
                                FOOD -> Known.FOOD
                                LOTTERY -> Known.LOTTERY
                                MONEY_ORDERS -> Known.MONEY_ORDERS
                                HEALTH_AND_BEAUTY -> Known.HEALTH_AND_BEAUTY
                                GENERAL_PUBLICATIONS -> Known.GENERAL_PUBLICATIONS
                                PREPAID_AND_BILL_PAY -> Known.PREPAID_AND_BILL_PAY
                                CANNABINOIDS -> Known.CANNABINOIDS
                                else ->
                                    throw IncreaseInvalidDataException("Unknown Category: $value")
                            }

                        /**
                         * Returns this class instance's primitive wire representation.
                         *
                         * This differs from the [toString] method because that method is primarily
                         * for debugging and generally doesn't throw.
                         *
                         * @throws IncreaseInvalidDataException if this class instance's value does
                         *   not have the expected primitive type.
                         */
                        fun asString(): String =
                            _value().asString()
                                ?: throw IncreaseInvalidDataException("Value is not a String")

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws IncreaseInvalidDataException if any value type in this object
                         *   doesn't match its expected type.
                         */
                        fun validate(): Category = apply {
                            if (validated) {
                                return@apply
                            }

                            known()
                            validated = true
                        }

                        fun isValid(): Boolean =
                            try {
                                validate()
                                true
                            } catch (e: IncreaseInvalidDataException) {
                                false
                            }

                        /**
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is Category && value == other.value
                        }

                        override fun hashCode() = value.hashCode()

                        override fun toString() = value.toString()
                    }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is AllowedCategory &&
                            category == other.category &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy {
                        Objects.hash(category, additionalProperties)
                    }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "AllowedCategory{category=$category, additionalProperties=$additionalProperties}"
                }

                class AllowedGasolineGrade
                @JsonCreator(mode = JsonCreator.Mode.DISABLED)
                private constructor(
                    private val grade: JsonField<Grade>,
                    private val additionalProperties: MutableMap<String, JsonValue>,
                ) {

                    @JsonCreator
                    private constructor(
                        @JsonProperty("grade")
                        @ExcludeMissing
                        grade: JsonField<Grade> = JsonMissing.of()
                    ) : this(grade, mutableMapOf())

                    /**
                     * The grade of gasoline that is allowed.
                     *
                     * @throws IncreaseInvalidDataException if the JSON field has an unexpected type
                     *   or is unexpectedly missing or null (e.g. if the server responded with an
                     *   unexpected value).
                     */
                    fun grade(): Grade = grade.getRequired("grade")

                    /**
                     * Returns the raw JSON value of [grade].
                     *
                     * Unlike [grade], this method doesn't throw if the JSON field has an unexpected
                     * type.
                     */
                    @JsonProperty("grade") @ExcludeMissing fun _grade(): JsonField<Grade> = grade

                    @JsonAnySetter
                    private fun putAdditionalProperty(key: String, value: JsonValue) {
                        additionalProperties.put(key, value)
                    }

                    @JsonAnyGetter
                    @ExcludeMissing
                    fun _additionalProperties(): Map<String, JsonValue> =
                        Collections.unmodifiableMap(additionalProperties)

                    fun toBuilder() = Builder().from(this)

                    companion object {

                        /**
                         * Returns a mutable builder for constructing an instance of
                         * [AllowedGasolineGrade].
                         *
                         * The following fields are required:
                         * ```kotlin
                         * .grade()
                         * ```
                         */
                        fun builder() = Builder()
                    }

                    /** A builder for [AllowedGasolineGrade]. */
                    class Builder internal constructor() {

                        private var grade: JsonField<Grade>? = null
                        private var additionalProperties: MutableMap<String, JsonValue> =
                            mutableMapOf()

                        internal fun from(allowedGasolineGrade: AllowedGasolineGrade) = apply {
                            grade = allowedGasolineGrade.grade
                            additionalProperties =
                                allowedGasolineGrade.additionalProperties.toMutableMap()
                        }

                        /** The grade of gasoline that is allowed. */
                        fun grade(grade: Grade) = grade(JsonField.of(grade))

                        /**
                         * Sets [Builder.grade] to an arbitrary JSON value.
                         *
                         * You should usually call [Builder.grade] with a well-typed [Grade] value
                         * instead. This method is primarily for setting the field to an
                         * undocumented or not yet supported value.
                         */
                        fun grade(grade: JsonField<Grade>) = apply { this.grade = grade }

                        fun additionalProperties(additionalProperties: Map<String, JsonValue>) =
                            apply {
                                this.additionalProperties.clear()
                                putAllAdditionalProperties(additionalProperties)
                            }

                        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                            additionalProperties.put(key, value)
                        }

                        fun putAllAdditionalProperties(
                            additionalProperties: Map<String, JsonValue>
                        ) = apply { this.additionalProperties.putAll(additionalProperties) }

                        fun removeAdditionalProperty(key: String) = apply {
                            additionalProperties.remove(key)
                        }

                        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                            keys.forEach(::removeAdditionalProperty)
                        }

                        /**
                         * Returns an immutable instance of [AllowedGasolineGrade].
                         *
                         * Further updates to this [Builder] will not mutate the returned instance.
                         *
                         * The following fields are required:
                         * ```kotlin
                         * .grade()
                         * ```
                         *
                         * @throws IllegalStateException if any required field is unset.
                         */
                        fun build(): AllowedGasolineGrade =
                            AllowedGasolineGrade(
                                checkRequired("grade", grade),
                                additionalProperties.toMutableMap(),
                            )
                    }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws IncreaseInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
                     */
                    fun validate(): AllowedGasolineGrade = apply {
                        if (validated) {
                            return@apply
                        }

                        grade().validate()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: IncreaseInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    internal fun validity(): Int = (grade.asKnown()?.validity() ?: 0)

                    /** The grade of gasoline that is allowed. */
                    class Grade
                    @JsonCreator
                    private constructor(private val value: JsonField<String>) : Enum {

                        /**
                         * Returns this class instance's raw value.
                         *
                         * This is usually only useful if this instance was deserialized from data
                         * that doesn't match any known member, and you want to know that value. For
                         * example, if the SDK is on an older version than the API, then the API may
                         * respond with new members that the SDK is unaware of.
                         */
                        @com.fasterxml.jackson.annotation.JsonValue
                        fun _value(): JsonField<String> = value

                        companion object {

                            /** Regular gasoline, including blends. */
                            val REGULAR = of("regular")

                            /** Mid-grade or plus gasoline, including blends. */
                            val MID_OR_PLUS = of("mid_or_plus")

                            /** Premium or super gasoline, including blends. */
                            val PREMIUM_OR_SUPER = of("premium_or_super")

                            fun of(value: String) = Grade(JsonField.of(value))
                        }

                        /** An enum containing [Grade]'s known values. */
                        enum class Known {
                            /** Regular gasoline, including blends. */
                            REGULAR,
                            /** Mid-grade or plus gasoline, including blends. */
                            MID_OR_PLUS,
                            /** Premium or super gasoline, including blends. */
                            PREMIUM_OR_SUPER,
                        }

                        /**
                         * An enum containing [Grade]'s known values, as well as an [_UNKNOWN]
                         * member.
                         *
                         * An instance of [Grade] can contain an unknown value in a couple of cases:
                         * - It was deserialized from data that doesn't match any known member. For
                         *   example, if the SDK is on an older version than the API, then the API
                         *   may respond with new members that the SDK is unaware of.
                         * - It was constructed with an arbitrary value using the [of] method.
                         */
                        enum class Value {
                            /** Regular gasoline, including blends. */
                            REGULAR,
                            /** Mid-grade or plus gasoline, including blends. */
                            MID_OR_PLUS,
                            /** Premium or super gasoline, including blends. */
                            PREMIUM_OR_SUPER,
                            /**
                             * An enum member indicating that [Grade] was instantiated with an
                             * unknown value.
                             */
                            _UNKNOWN,
                        }

                        /**
                         * Returns an enum member corresponding to this class instance's value, or
                         * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                         *
                         * Use the [known] method instead if you're certain the value is always
                         * known or if you want to throw for the unknown case.
                         */
                        fun value(): Value =
                            when (this) {
                                REGULAR -> Value.REGULAR
                                MID_OR_PLUS -> Value.MID_OR_PLUS
                                PREMIUM_OR_SUPER -> Value.PREMIUM_OR_SUPER
                                else -> Value._UNKNOWN
                            }

                        /**
                         * Returns an enum member corresponding to this class instance's value.
                         *
                         * Use the [value] method instead if you're uncertain the value is always
                         * known and don't want to throw for the unknown case.
                         *
                         * @throws IncreaseInvalidDataException if this class instance's value is a
                         *   not a known member.
                         */
                        fun known(): Known =
                            when (this) {
                                REGULAR -> Known.REGULAR
                                MID_OR_PLUS -> Known.MID_OR_PLUS
                                PREMIUM_OR_SUPER -> Known.PREMIUM_OR_SUPER
                                else -> throw IncreaseInvalidDataException("Unknown Grade: $value")
                            }

                        /**
                         * Returns this class instance's primitive wire representation.
                         *
                         * This differs from the [toString] method because that method is primarily
                         * for debugging and generally doesn't throw.
                         *
                         * @throws IncreaseInvalidDataException if this class instance's value does
                         *   not have the expected primitive type.
                         */
                        fun asString(): String =
                            _value().asString()
                                ?: throw IncreaseInvalidDataException("Value is not a String")

                        private var validated: Boolean = false

                        /**
                         * Validates that the types of all values in this object match their
                         * expected types recursively.
                         *
                         * This method is _not_ forwards compatible with new types from the API for
                         * existing fields.
                         *
                         * @throws IncreaseInvalidDataException if any value type in this object
                         *   doesn't match its expected type.
                         */
                        fun validate(): Grade = apply {
                            if (validated) {
                                return@apply
                            }

                            known()
                            validated = true
                        }

                        fun isValid(): Boolean =
                            try {
                                validate()
                                true
                            } catch (e: IncreaseInvalidDataException) {
                                false
                            }

                        /**
                         * Returns a score indicating how many valid values are contained in this
                         * object recursively.
                         *
                         * Used for best match union deserialization.
                         */
                        internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                        override fun equals(other: Any?): Boolean {
                            if (this === other) {
                                return true
                            }

                            return other is Grade && value == other.value
                        }

                        override fun hashCode() = value.hashCode()

                        override fun toString() = value.toString()
                    }

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is AllowedGasolineGrade &&
                            grade == other.grade &&
                            additionalProperties == other.additionalProperties
                    }

                    private val hashCode: Int by lazy { Objects.hash(grade, additionalProperties) }

                    override fun hashCode(): Int = hashCode

                    override fun toString() =
                        "AllowedGasolineGrade{grade=$grade, additionalProperties=$additionalProperties}"
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is PurchaseRestrictions &&
                        allowedCategories == other.allowedCategories &&
                        allowedGasolineGrades == other.allowedGasolineGrades &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(allowedCategories, allowedGasolineGrades, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "PurchaseRestrictions{allowedCategories=$allowedCategories, allowedGasolineGrades=$allowedGasolineGrades, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Fleet &&
                    prompts == other.prompts &&
                    purchaseRestrictions == other.purchaseRestrictions &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(prompts, purchaseRestrictions, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Fleet{prompts=$prompts, purchaseRestrictions=$purchaseRestrictions, additionalProperties=$additionalProperties}"
        }

        /** The type of card. */
        class ProgramType @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                /** A corporate credit card. */
                val CORPORATE_CREDIT = of("corporate_credit")

                /** A corporate prepaid card. */
                val CORPORATE_PREPAID = of("corporate_prepaid")

                /** A business credit card. */
                val BUSINESS_CREDIT = of("business_credit")

                /** A business debit card. */
                val BUSINESS_DEBIT = of("business_debit")

                /** A consumer credit card. */
                val CONSUMER_CREDIT = of("consumer_credit")

                /** A consumer debit card. */
                val CONSUMER_DEBIT = of("consumer_debit")

                /** A prepaid card for workplace benefits (FSA/HRA). */
                val WORKPLACE_BENEFITS_PREPAID = of("workplace_benefits_prepaid")

                /** A fleet card for managing fuel and vehicle expenses. */
                val FLEET = of("fleet")

                /** A virtual-only commercial card product for custom interchange agreements. */
                val COMMERCIAL_CHOICE_OMNI = of("commercial_choice_omni")

                /** A prepaid card for employee benefits, such as a health savings account (HSA). */
                val EMPLOYEE_BENEFITS_PREPAID = of("employee_benefits_prepaid")

                fun of(value: String) = ProgramType(JsonField.of(value))
            }

            /** An enum containing [ProgramType]'s known values. */
            enum class Known {
                /** A corporate credit card. */
                CORPORATE_CREDIT,
                /** A corporate prepaid card. */
                CORPORATE_PREPAID,
                /** A business credit card. */
                BUSINESS_CREDIT,
                /** A business debit card. */
                BUSINESS_DEBIT,
                /** A consumer credit card. */
                CONSUMER_CREDIT,
                /** A consumer debit card. */
                CONSUMER_DEBIT,
                /** A prepaid card for workplace benefits (FSA/HRA). */
                WORKPLACE_BENEFITS_PREPAID,
                /** A fleet card for managing fuel and vehicle expenses. */
                FLEET,
                /** A virtual-only commercial card product for custom interchange agreements. */
                COMMERCIAL_CHOICE_OMNI,
                /** A prepaid card for employee benefits, such as a health savings account (HSA). */
                EMPLOYEE_BENEFITS_PREPAID,
            }

            /**
             * An enum containing [ProgramType]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [ProgramType] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                /** A corporate credit card. */
                CORPORATE_CREDIT,
                /** A corporate prepaid card. */
                CORPORATE_PREPAID,
                /** A business credit card. */
                BUSINESS_CREDIT,
                /** A business debit card. */
                BUSINESS_DEBIT,
                /** A consumer credit card. */
                CONSUMER_CREDIT,
                /** A consumer debit card. */
                CONSUMER_DEBIT,
                /** A prepaid card for workplace benefits (FSA/HRA). */
                WORKPLACE_BENEFITS_PREPAID,
                /** A fleet card for managing fuel and vehicle expenses. */
                FLEET,
                /** A virtual-only commercial card product for custom interchange agreements. */
                COMMERCIAL_CHOICE_OMNI,
                /** A prepaid card for employee benefits, such as a health savings account (HSA). */
                EMPLOYEE_BENEFITS_PREPAID,
                /**
                 * An enum member indicating that [ProgramType] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    CORPORATE_CREDIT -> Value.CORPORATE_CREDIT
                    CORPORATE_PREPAID -> Value.CORPORATE_PREPAID
                    BUSINESS_CREDIT -> Value.BUSINESS_CREDIT
                    BUSINESS_DEBIT -> Value.BUSINESS_DEBIT
                    CONSUMER_CREDIT -> Value.CONSUMER_CREDIT
                    CONSUMER_DEBIT -> Value.CONSUMER_DEBIT
                    WORKPLACE_BENEFITS_PREPAID -> Value.WORKPLACE_BENEFITS_PREPAID
                    FLEET -> Value.FLEET
                    COMMERCIAL_CHOICE_OMNI -> Value.COMMERCIAL_CHOICE_OMNI
                    EMPLOYEE_BENEFITS_PREPAID -> Value.EMPLOYEE_BENEFITS_PREPAID
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws IncreaseInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    CORPORATE_CREDIT -> Known.CORPORATE_CREDIT
                    CORPORATE_PREPAID -> Known.CORPORATE_PREPAID
                    BUSINESS_CREDIT -> Known.BUSINESS_CREDIT
                    BUSINESS_DEBIT -> Known.BUSINESS_DEBIT
                    CONSUMER_CREDIT -> Known.CONSUMER_CREDIT
                    CONSUMER_DEBIT -> Known.CONSUMER_DEBIT
                    WORKPLACE_BENEFITS_PREPAID -> Known.WORKPLACE_BENEFITS_PREPAID
                    FLEET -> Known.FLEET
                    COMMERCIAL_CHOICE_OMNI -> Known.COMMERCIAL_CHOICE_OMNI
                    EMPLOYEE_BENEFITS_PREPAID -> Known.EMPLOYEE_BENEFITS_PREPAID
                    else -> throw IncreaseInvalidDataException("Unknown ProgramType: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws IncreaseInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString() ?: throw IncreaseInvalidDataException("Value is not a String")

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws IncreaseInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): ProgramType = apply {
                if (validated) {
                    return@apply
                }

                known()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: IncreaseInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is ProgramType && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is CardProgram &&
                commercialChoiceOmni == other.commercialChoiceOmni &&
                fleet == other.fleet &&
                programType == other.programType &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(commercialChoiceOmni, fleet, programType, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "CardProgram{commercialChoiceOmni=$commercialChoiceOmni, fleet=$fleet, programType=$programType, additionalProperties=$additionalProperties}"
    }

    /**
     * The name of the cardholder. Used to respond to Account Name Inquiry requests from acquirers
     * in Card Validations.
     */
    class CardholderName
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val first: JsonField<String>,
        private val last: JsonField<String>,
        private val middle: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("first") @ExcludeMissing first: JsonField<String> = JsonMissing.of(),
            @JsonProperty("last") @ExcludeMissing last: JsonField<String> = JsonMissing.of(),
            @JsonProperty("middle") @ExcludeMissing middle: JsonField<String> = JsonMissing.of(),
        ) : this(first, last, middle, mutableMapOf())

        /**
         * The cardholder's first name.
         *
         * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun first(): String = first.getRequired("first")

        /**
         * The cardholder's last name.
         *
         * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun last(): String = last.getRequired("last")

        /**
         * The cardholder's middle name.
         *
         * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun middle(): String? = middle.getNullable("middle")

        /**
         * Returns the raw JSON value of [first].
         *
         * Unlike [first], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("first") @ExcludeMissing fun _first(): JsonField<String> = first

        /**
         * Returns the raw JSON value of [last].
         *
         * Unlike [last], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("last") @ExcludeMissing fun _last(): JsonField<String> = last

        /**
         * Returns the raw JSON value of [middle].
         *
         * Unlike [middle], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("middle") @ExcludeMissing fun _middle(): JsonField<String> = middle

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [CardholderName].
             *
             * The following fields are required:
             * ```kotlin
             * .first()
             * .last()
             * .middle()
             * ```
             */
            fun builder() = Builder()
        }

        /** A builder for [CardholderName]. */
        class Builder internal constructor() {

            private var first: JsonField<String>? = null
            private var last: JsonField<String>? = null
            private var middle: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(cardholderName: CardholderName) = apply {
                first = cardholderName.first
                last = cardholderName.last
                middle = cardholderName.middle
                additionalProperties = cardholderName.additionalProperties.toMutableMap()
            }

            /** The cardholder's first name. */
            fun first(first: String) = first(JsonField.of(first))

            /**
             * Sets [Builder.first] to an arbitrary JSON value.
             *
             * You should usually call [Builder.first] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun first(first: JsonField<String>) = apply { this.first = first }

            /** The cardholder's last name. */
            fun last(last: String) = last(JsonField.of(last))

            /**
             * Sets [Builder.last] to an arbitrary JSON value.
             *
             * You should usually call [Builder.last] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun last(last: JsonField<String>) = apply { this.last = last }

            /** The cardholder's middle name. */
            fun middle(middle: String?) = middle(JsonField.ofNullable(middle))

            /**
             * Sets [Builder.middle] to an arbitrary JSON value.
             *
             * You should usually call [Builder.middle] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun middle(middle: JsonField<String>) = apply { this.middle = middle }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [CardholderName].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```kotlin
             * .first()
             * .last()
             * .middle()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): CardholderName =
                CardholderName(
                    checkRequired("first", first),
                    checkRequired("last", last),
                    checkRequired("middle", middle),
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws IncreaseInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): CardholderName = apply {
            if (validated) {
                return@apply
            }

            first()
            last()
            middle()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: IncreaseInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        internal fun validity(): Int =
            (if (first.asKnown() == null) 0 else 1) +
                (if (last.asKnown() == null) 0 else 1) +
                (if (middle.asKnown() == null) 0 else 1)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is CardholderName &&
                first == other.first &&
                last == other.last &&
                middle == other.middle &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(first, last, middle, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "CardholderName{first=$first, last=$last, middle=$middle, additionalProperties=$additionalProperties}"
    }

    /**
     * The contact information used in the two-factor steps for digital wallet card creation. At
     * least one field must be present to complete the digital wallet steps.
     */
    class DigitalWallet
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val digitalCardProfileId: JsonField<String>,
        private val email: JsonField<String>,
        private val phone: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("digital_card_profile_id")
            @ExcludeMissing
            digitalCardProfileId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("email") @ExcludeMissing email: JsonField<String> = JsonMissing.of(),
            @JsonProperty("phone") @ExcludeMissing phone: JsonField<String> = JsonMissing.of(),
        ) : this(digitalCardProfileId, email, phone, mutableMapOf())

        /**
         * The digital card profile assigned to this digital card. Card profiles may also be
         * assigned at the program level.
         *
         * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun digitalCardProfileId(): String? =
            digitalCardProfileId.getNullable("digital_card_profile_id")

        /**
         * An email address that can be used to verify the cardholder via one-time passcode over
         * email.
         *
         * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun email(): String? = email.getNullable("email")

        /**
         * A phone number that can be used to verify the cardholder via one-time passcode over SMS.
         * Returned in [E.164](https://en.wikipedia.org/wiki/E.164) format, for example
         * `+14155550123`.
         *
         * @throws IncreaseInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun phone(): String? = phone.getNullable("phone")

        /**
         * Returns the raw JSON value of [digitalCardProfileId].
         *
         * Unlike [digitalCardProfileId], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("digital_card_profile_id")
        @ExcludeMissing
        fun _digitalCardProfileId(): JsonField<String> = digitalCardProfileId

        /**
         * Returns the raw JSON value of [email].
         *
         * Unlike [email], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("email") @ExcludeMissing fun _email(): JsonField<String> = email

        /**
         * Returns the raw JSON value of [phone].
         *
         * Unlike [phone], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("phone") @ExcludeMissing fun _phone(): JsonField<String> = phone

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [DigitalWallet].
             *
             * The following fields are required:
             * ```kotlin
             * .digitalCardProfileId()
             * .email()
             * .phone()
             * ```
             */
            fun builder() = Builder()
        }

        /** A builder for [DigitalWallet]. */
        class Builder internal constructor() {

            private var digitalCardProfileId: JsonField<String>? = null
            private var email: JsonField<String>? = null
            private var phone: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(digitalWallet: DigitalWallet) = apply {
                digitalCardProfileId = digitalWallet.digitalCardProfileId
                email = digitalWallet.email
                phone = digitalWallet.phone
                additionalProperties = digitalWallet.additionalProperties.toMutableMap()
            }

            /**
             * The digital card profile assigned to this digital card. Card profiles may also be
             * assigned at the program level.
             */
            fun digitalCardProfileId(digitalCardProfileId: String?) =
                digitalCardProfileId(JsonField.ofNullable(digitalCardProfileId))

            /**
             * Sets [Builder.digitalCardProfileId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.digitalCardProfileId] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun digitalCardProfileId(digitalCardProfileId: JsonField<String>) = apply {
                this.digitalCardProfileId = digitalCardProfileId
            }

            /**
             * An email address that can be used to verify the cardholder via one-time passcode over
             * email.
             */
            fun email(email: String?) = email(JsonField.ofNullable(email))

            /**
             * Sets [Builder.email] to an arbitrary JSON value.
             *
             * You should usually call [Builder.email] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun email(email: JsonField<String>) = apply { this.email = email }

            /**
             * A phone number that can be used to verify the cardholder via one-time passcode over
             * SMS. Returned in [E.164](https://en.wikipedia.org/wiki/E.164) format, for example
             * `+14155550123`.
             */
            fun phone(phone: String?) = phone(JsonField.ofNullable(phone))

            /**
             * Sets [Builder.phone] to an arbitrary JSON value.
             *
             * You should usually call [Builder.phone] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun phone(phone: JsonField<String>) = apply { this.phone = phone }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [DigitalWallet].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```kotlin
             * .digitalCardProfileId()
             * .email()
             * .phone()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): DigitalWallet =
                DigitalWallet(
                    checkRequired("digitalCardProfileId", digitalCardProfileId),
                    checkRequired("email", email),
                    checkRequired("phone", phone),
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws IncreaseInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): DigitalWallet = apply {
            if (validated) {
                return@apply
            }

            digitalCardProfileId()
            email()
            phone()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: IncreaseInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        internal fun validity(): Int =
            (if (digitalCardProfileId.asKnown() == null) 0 else 1) +
                (if (email.asKnown() == null) 0 else 1) +
                (if (phone.asKnown() == null) 0 else 1)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is DigitalWallet &&
                digitalCardProfileId == other.digitalCardProfileId &&
                email == other.email &&
                phone == other.phone &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(digitalCardProfileId, email, phone, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "DigitalWallet{digitalCardProfileId=$digitalCardProfileId, email=$email, phone=$phone, additionalProperties=$additionalProperties}"
    }

    class Renewal
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val previousExpirationMonth: JsonField<Long>,
        private val previousExpirationYear: JsonField<Long>,
        private val renewedAt: JsonField<OffsetDateTime>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("previous_expiration_month")
            @ExcludeMissing
            previousExpirationMonth: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("previous_expiration_year")
            @ExcludeMissing
            previousExpirationYear: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("renewed_at")
            @ExcludeMissing
            renewedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        ) : this(previousExpirationMonth, previousExpirationYear, renewedAt, mutableMapOf())

        /**
         * The month the Card expired in before this renewal, in M format (e.g., August is 8).
         *
         * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun previousExpirationMonth(): Long =
            previousExpirationMonth.getRequired("previous_expiration_month")

        /**
         * The year the Card expired in before this renewal, in YYYY format (e.g., 2025).
         *
         * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun previousExpirationYear(): Long =
            previousExpirationYear.getRequired("previous_expiration_year")

        /**
         * The [ISO 8601](https://en.wikipedia.org/wiki/ISO_8601) date and time at which the Card
         * was renewed.
         *
         * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun renewedAt(): OffsetDateTime = renewedAt.getRequired("renewed_at")

        /**
         * Returns the raw JSON value of [previousExpirationMonth].
         *
         * Unlike [previousExpirationMonth], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("previous_expiration_month")
        @ExcludeMissing
        fun _previousExpirationMonth(): JsonField<Long> = previousExpirationMonth

        /**
         * Returns the raw JSON value of [previousExpirationYear].
         *
         * Unlike [previousExpirationYear], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("previous_expiration_year")
        @ExcludeMissing
        fun _previousExpirationYear(): JsonField<Long> = previousExpirationYear

        /**
         * Returns the raw JSON value of [renewedAt].
         *
         * Unlike [renewedAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("renewed_at")
        @ExcludeMissing
        fun _renewedAt(): JsonField<OffsetDateTime> = renewedAt

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [Renewal].
             *
             * The following fields are required:
             * ```kotlin
             * .previousExpirationMonth()
             * .previousExpirationYear()
             * .renewedAt()
             * ```
             */
            fun builder() = Builder()
        }

        /** A builder for [Renewal]. */
        class Builder internal constructor() {

            private var previousExpirationMonth: JsonField<Long>? = null
            private var previousExpirationYear: JsonField<Long>? = null
            private var renewedAt: JsonField<OffsetDateTime>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(renewal: Renewal) = apply {
                previousExpirationMonth = renewal.previousExpirationMonth
                previousExpirationYear = renewal.previousExpirationYear
                renewedAt = renewal.renewedAt
                additionalProperties = renewal.additionalProperties.toMutableMap()
            }

            /**
             * The month the Card expired in before this renewal, in M format (e.g., August is 8).
             */
            fun previousExpirationMonth(previousExpirationMonth: Long) =
                previousExpirationMonth(JsonField.of(previousExpirationMonth))

            /**
             * Sets [Builder.previousExpirationMonth] to an arbitrary JSON value.
             *
             * You should usually call [Builder.previousExpirationMonth] with a well-typed [Long]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun previousExpirationMonth(previousExpirationMonth: JsonField<Long>) = apply {
                this.previousExpirationMonth = previousExpirationMonth
            }

            /** The year the Card expired in before this renewal, in YYYY format (e.g., 2025). */
            fun previousExpirationYear(previousExpirationYear: Long) =
                previousExpirationYear(JsonField.of(previousExpirationYear))

            /**
             * Sets [Builder.previousExpirationYear] to an arbitrary JSON value.
             *
             * You should usually call [Builder.previousExpirationYear] with a well-typed [Long]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun previousExpirationYear(previousExpirationYear: JsonField<Long>) = apply {
                this.previousExpirationYear = previousExpirationYear
            }

            /**
             * The [ISO 8601](https://en.wikipedia.org/wiki/ISO_8601) date and time at which the
             * Card was renewed.
             */
            fun renewedAt(renewedAt: OffsetDateTime) = renewedAt(JsonField.of(renewedAt))

            /**
             * Sets [Builder.renewedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.renewedAt] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun renewedAt(renewedAt: JsonField<OffsetDateTime>) = apply {
                this.renewedAt = renewedAt
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [Renewal].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```kotlin
             * .previousExpirationMonth()
             * .previousExpirationYear()
             * .renewedAt()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Renewal =
                Renewal(
                    checkRequired("previousExpirationMonth", previousExpirationMonth),
                    checkRequired("previousExpirationYear", previousExpirationYear),
                    checkRequired("renewedAt", renewedAt),
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws IncreaseInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Renewal = apply {
            if (validated) {
                return@apply
            }

            previousExpirationMonth()
            previousExpirationYear()
            renewedAt()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: IncreaseInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        internal fun validity(): Int =
            (if (previousExpirationMonth.asKnown() == null) 0 else 1) +
                (if (previousExpirationYear.asKnown() == null) 0 else 1) +
                (if (renewedAt.asKnown() == null) 0 else 1)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Renewal &&
                previousExpirationMonth == other.previousExpirationMonth &&
                previousExpirationYear == other.previousExpirationYear &&
                renewedAt == other.renewedAt &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                previousExpirationMonth,
                previousExpirationYear,
                renewedAt,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Renewal{previousExpirationMonth=$previousExpirationMonth, previousExpirationYear=$previousExpirationYear, renewedAt=$renewedAt, additionalProperties=$additionalProperties}"
    }

    /** Details about the Card this Card replaces, if it was created as a replacement. */
    class ReplacementFor
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val cardId: JsonField<String>,
        private val reason: JsonField<Reason>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("card_id") @ExcludeMissing cardId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("reason") @ExcludeMissing reason: JsonField<Reason> = JsonMissing.of(),
        ) : this(cardId, reason, mutableMapOf())

        /**
         * The identifier of the replaced Card.
         *
         * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun cardId(): String = cardId.getRequired("card_id")

        /**
         * Why the Card was replaced. Only `expiring` notifies merchants that have the replaced Card
         * on file of the new Card and moves Digital Wallet Tokens on the replaced Card that have
         * not been deactivated to the new Card.
         *
         * @throws IncreaseInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun reason(): Reason = reason.getRequired("reason")

        /**
         * Returns the raw JSON value of [cardId].
         *
         * Unlike [cardId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("card_id") @ExcludeMissing fun _cardId(): JsonField<String> = cardId

        /**
         * Returns the raw JSON value of [reason].
         *
         * Unlike [reason], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("reason") @ExcludeMissing fun _reason(): JsonField<Reason> = reason

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [ReplacementFor].
             *
             * The following fields are required:
             * ```kotlin
             * .cardId()
             * .reason()
             * ```
             */
            fun builder() = Builder()
        }

        /** A builder for [ReplacementFor]. */
        class Builder internal constructor() {

            private var cardId: JsonField<String>? = null
            private var reason: JsonField<Reason>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            internal fun from(replacementFor: ReplacementFor) = apply {
                cardId = replacementFor.cardId
                reason = replacementFor.reason
                additionalProperties = replacementFor.additionalProperties.toMutableMap()
            }

            /** The identifier of the replaced Card. */
            fun cardId(cardId: String) = cardId(JsonField.of(cardId))

            /**
             * Sets [Builder.cardId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.cardId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun cardId(cardId: JsonField<String>) = apply { this.cardId = cardId }

            /**
             * Why the Card was replaced. Only `expiring` notifies merchants that have the replaced
             * Card on file of the new Card and moves Digital Wallet Tokens on the replaced Card
             * that have not been deactivated to the new Card.
             */
            fun reason(reason: Reason) = reason(JsonField.of(reason))

            /**
             * Sets [Builder.reason] to an arbitrary JSON value.
             *
             * You should usually call [Builder.reason] with a well-typed [Reason] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun reason(reason: JsonField<Reason>) = apply { this.reason = reason }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [ReplacementFor].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```kotlin
             * .cardId()
             * .reason()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): ReplacementFor =
                ReplacementFor(
                    checkRequired("cardId", cardId),
                    checkRequired("reason", reason),
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws IncreaseInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): ReplacementFor = apply {
            if (validated) {
                return@apply
            }

            cardId()
            reason().validate()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: IncreaseInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        internal fun validity(): Int =
            (if (cardId.asKnown() == null) 0 else 1) + (reason.asKnown()?.validity() ?: 0)

        /**
         * Why the Card was replaced. Only `expiring` notifies merchants that have the replaced Card
         * on file of the new Card and moves Digital Wallet Tokens on the replaced Card that have
         * not been deactivated to the new Card.
         */
        class Reason @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                /**
                 * The replaced card is expiring. Merchants with the replaced card on file will be
                 * notified of the new card, and its digital wallet tokens that have not been
                 * deactivated will move to the new card.
                 */
                val EXPIRING = of("expiring")

                /** The replaced card was lost. Merchants will not be notified of the new card. */
                val LOST = of("lost")

                /** The replaced card was stolen. Merchants will not be notified of the new card. */
                val STOLEN = of("stolen")

                /**
                 * The replaced card was used fraudulently. Merchants will not be notified of the
                 * new card.
                 */
                val FRAUD = of("fraud")

                fun of(value: String) = Reason(JsonField.of(value))
            }

            /** An enum containing [Reason]'s known values. */
            enum class Known {
                /**
                 * The replaced card is expiring. Merchants with the replaced card on file will be
                 * notified of the new card, and its digital wallet tokens that have not been
                 * deactivated will move to the new card.
                 */
                EXPIRING,
                /** The replaced card was lost. Merchants will not be notified of the new card. */
                LOST,
                /** The replaced card was stolen. Merchants will not be notified of the new card. */
                STOLEN,
                /**
                 * The replaced card was used fraudulently. Merchants will not be notified of the
                 * new card.
                 */
                FRAUD,
            }

            /**
             * An enum containing [Reason]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Reason] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                /**
                 * The replaced card is expiring. Merchants with the replaced card on file will be
                 * notified of the new card, and its digital wallet tokens that have not been
                 * deactivated will move to the new card.
                 */
                EXPIRING,
                /** The replaced card was lost. Merchants will not be notified of the new card. */
                LOST,
                /** The replaced card was stolen. Merchants will not be notified of the new card. */
                STOLEN,
                /**
                 * The replaced card was used fraudulently. Merchants will not be notified of the
                 * new card.
                 */
                FRAUD,
                /**
                 * An enum member indicating that [Reason] was instantiated with an unknown value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    EXPIRING -> Value.EXPIRING
                    LOST -> Value.LOST
                    STOLEN -> Value.STOLEN
                    FRAUD -> Value.FRAUD
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws IncreaseInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    EXPIRING -> Known.EXPIRING
                    LOST -> Known.LOST
                    STOLEN -> Known.STOLEN
                    FRAUD -> Known.FRAUD
                    else -> throw IncreaseInvalidDataException("Unknown Reason: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws IncreaseInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString() ?: throw IncreaseInvalidDataException("Value is not a String")

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws IncreaseInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): Reason = apply {
                if (validated) {
                    return@apply
                }

                known()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: IncreaseInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Reason && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ReplacementFor &&
                cardId == other.cardId &&
                reason == other.reason &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(cardId, reason, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "ReplacementFor{cardId=$cardId, reason=$reason, additionalProperties=$additionalProperties}"
    }

    /** This indicates if payments can be made with the card. */
    class Status @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            /** The card is active. */
            val ACTIVE = of("active")

            /** The card is temporarily disabled. */
            val DISABLED = of("disabled")

            /** The card is permanently canceled. */
            val CANCELED = of("canceled")

            fun of(value: String) = Status(JsonField.of(value))
        }

        /** An enum containing [Status]'s known values. */
        enum class Known {
            /** The card is active. */
            ACTIVE,
            /** The card is temporarily disabled. */
            DISABLED,
            /** The card is permanently canceled. */
            CANCELED,
        }

        /**
         * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Status] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            /** The card is active. */
            ACTIVE,
            /** The card is temporarily disabled. */
            DISABLED,
            /** The card is permanently canceled. */
            CANCELED,
            /** An enum member indicating that [Status] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                ACTIVE -> Value.ACTIVE
                DISABLED -> Value.DISABLED
                CANCELED -> Value.CANCELED
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws IncreaseInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                ACTIVE -> Known.ACTIVE
                DISABLED -> Known.DISABLED
                CANCELED -> Known.CANCELED
                else -> throw IncreaseInvalidDataException("Unknown Status: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws IncreaseInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString() ?: throw IncreaseInvalidDataException("Value is not a String")

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws IncreaseInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Status = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: IncreaseInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Status && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** A constant representing the object's type. For this resource it will always be `card`. */
    class Type @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            val CARD = of("card")

            fun of(value: String) = Type(JsonField.of(value))
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            CARD
        }

        /**
         * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Type] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            CARD,
            /** An enum member indicating that [Type] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                CARD -> Value.CARD
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws IncreaseInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                CARD -> Known.CARD
                else -> throw IncreaseInvalidDataException("Unknown Type: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws IncreaseInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString() ?: throw IncreaseInvalidDataException("Value is not a String")

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws IncreaseInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Type = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: IncreaseInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Type && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is Card &&
            id == other.id &&
            accountId == other.accountId &&
            authorizationControls == other.authorizationControls &&
            billingAddress == other.billingAddress &&
            bin == other.bin &&
            cardProgram == other.cardProgram &&
            cardholderName == other.cardholderName &&
            createdAt == other.createdAt &&
            description == other.description &&
            digitalWallet == other.digitalWallet &&
            entityId == other.entityId &&
            expirationMonth == other.expirationMonth &&
            expirationYear == other.expirationYear &&
            idempotencyKey == other.idempotencyKey &&
            last4 == other.last4 &&
            renewals == other.renewals &&
            replacementFor == other.replacementFor &&
            status == other.status &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            accountId,
            authorizationControls,
            billingAddress,
            bin,
            cardProgram,
            cardholderName,
            createdAt,
            description,
            digitalWallet,
            entityId,
            expirationMonth,
            expirationYear,
            idempotencyKey,
            last4,
            renewals,
            replacementFor,
            status,
            type,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "Card{id=$id, accountId=$accountId, authorizationControls=$authorizationControls, billingAddress=$billingAddress, bin=$bin, cardProgram=$cardProgram, cardholderName=$cardholderName, createdAt=$createdAt, description=$description, digitalWallet=$digitalWallet, entityId=$entityId, expirationMonth=$expirationMonth, expirationYear=$expirationYear, idempotencyKey=$idempotencyKey, last4=$last4, renewals=$renewals, replacementFor=$replacementFor, status=$status, type=$type, additionalProperties=$additionalProperties}"
}
