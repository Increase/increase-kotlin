// File generated from our OpenAPI spec by Stainless.

package com.increase.api.models.files

import com.fasterxml.jackson.annotation.JsonCreator
import com.increase.api.core.Enum
import com.increase.api.core.JsonField
import com.increase.api.core.Params
import com.increase.api.core.http.Headers
import com.increase.api.core.http.QueryParams
import com.increase.api.core.toImmutable
import com.increase.api.errors.IncreaseInvalidDataException
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.util.Objects

/** List Files */
class FileListParams
private constructor(
    private val createdAt: CreatedAt?,
    private val cursor: String?,
    private val idempotencyKey: String?,
    private val limit: Long?,
    private val purpose: Purpose?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun createdAt(): CreatedAt? = createdAt

    /** Return the page of entries after this one. */
    fun cursor(): String? = cursor

    /**
     * Filter records to the one with the specified `idempotency_key` you chose for that object.
     * This value is unique across Increase and is used to ensure that a request is only processed
     * once. Learn more about [idempotency](https://increase.com/documentation/idempotency-keys).
     */
    fun idempotencyKey(): String? = idempotencyKey

    /**
     * Limit the size of the list that is returned. The default (and maximum) is 100 objects.
     *
     * Defaults to `100`.
     */
    fun limit(): Long? = limit

    fun purpose(): Purpose? = purpose

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        fun none(): FileListParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [FileListParams]. */
        fun builder() = Builder()
    }

    /** A builder for [FileListParams]. */
    class Builder internal constructor() {

        private var createdAt: CreatedAt? = null
        private var cursor: String? = null
        private var idempotencyKey: String? = null
        private var limit: Long? = null
        private var purpose: Purpose? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        internal fun from(fileListParams: FileListParams) = apply {
            createdAt = fileListParams.createdAt
            cursor = fileListParams.cursor
            idempotencyKey = fileListParams.idempotencyKey
            limit = fileListParams.limit
            purpose = fileListParams.purpose
            additionalHeaders = fileListParams.additionalHeaders.toBuilder()
            additionalQueryParams = fileListParams.additionalQueryParams.toBuilder()
        }

        fun createdAt(createdAt: CreatedAt?) = apply { this.createdAt = createdAt }

        /** Return the page of entries after this one. */
        fun cursor(cursor: String?) = apply { this.cursor = cursor }

        /**
         * Filter records to the one with the specified `idempotency_key` you chose for that object.
         * This value is unique across Increase and is used to ensure that a request is only
         * processed once. Learn more about
         * [idempotency](https://increase.com/documentation/idempotency-keys).
         */
        fun idempotencyKey(idempotencyKey: String?) = apply { this.idempotencyKey = idempotencyKey }

        /**
         * Limit the size of the list that is returned. The default (and maximum) is 100 objects.
         *
         * Defaults to `100`.
         */
        fun limit(limit: Long?) = apply { this.limit = limit }

        /**
         * Alias for [Builder.limit].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun limit(limit: Long) = limit(limit as Long?)

        fun purpose(purpose: Purpose?) = apply { this.purpose = purpose }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [FileListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): FileListParams =
            FileListParams(
                createdAt,
                cursor,
                idempotencyKey,
                limit,
                purpose,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                createdAt?.let {
                    it.after()?.let {
                        put("created_at.after", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it))
                    }
                    it.before()?.let {
                        put("created_at.before", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it))
                    }
                    it.onOrAfter()?.let {
                        put(
                            "created_at.on_or_after",
                            DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it),
                        )
                    }
                    it.onOrBefore()?.let {
                        put(
                            "created_at.on_or_before",
                            DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it),
                        )
                    }
                    it._additionalProperties().keys().forEach { key ->
                        it._additionalProperties().values(key).forEach { value ->
                            put("created_at.$key", value)
                        }
                    }
                }
                cursor?.let { put("cursor", it) }
                idempotencyKey?.let { put("idempotency_key", it) }
                limit?.let { put("limit", it.toString()) }
                purpose?.let {
                    it.in_()?.let { put("purpose.in", it.joinToString(",") { it.toString() }) }
                    it._additionalProperties().keys().forEach { key ->
                        it._additionalProperties().values(key).forEach { value ->
                            put("purpose.$key", value)
                        }
                    }
                }
                putAll(additionalQueryParams)
            }
            .build()

    class CreatedAt
    private constructor(
        private val after: OffsetDateTime?,
        private val before: OffsetDateTime?,
        private val onOrAfter: OffsetDateTime?,
        private val onOrBefore: OffsetDateTime?,
        private val additionalProperties: QueryParams,
    ) {

        /**
         * Return results after this [ISO 8601](https://en.wikipedia.org/wiki/ISO_8601) timestamp.
         */
        fun after(): OffsetDateTime? = after

        /**
         * Return results before this [ISO 8601](https://en.wikipedia.org/wiki/ISO_8601) timestamp.
         */
        fun before(): OffsetDateTime? = before

        /**
         * Return results on or after this [ISO 8601](https://en.wikipedia.org/wiki/ISO_8601)
         * timestamp.
         */
        fun onOrAfter(): OffsetDateTime? = onOrAfter

        /**
         * Return results on or before this [ISO 8601](https://en.wikipedia.org/wiki/ISO_8601)
         * timestamp.
         */
        fun onOrBefore(): OffsetDateTime? = onOrBefore

        /** Query params to send with the request. */
        fun _additionalProperties(): QueryParams = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [CreatedAt]. */
            fun builder() = Builder()
        }

        /** A builder for [CreatedAt]. */
        class Builder internal constructor() {

            private var after: OffsetDateTime? = null
            private var before: OffsetDateTime? = null
            private var onOrAfter: OffsetDateTime? = null
            private var onOrBefore: OffsetDateTime? = null
            private var additionalProperties: QueryParams.Builder = QueryParams.builder()

            internal fun from(createdAt: CreatedAt) = apply {
                after = createdAt.after
                before = createdAt.before
                onOrAfter = createdAt.onOrAfter
                onOrBefore = createdAt.onOrBefore
                additionalProperties = createdAt.additionalProperties.toBuilder()
            }

            /**
             * Return results after this [ISO 8601](https://en.wikipedia.org/wiki/ISO_8601)
             * timestamp.
             */
            fun after(after: OffsetDateTime?) = apply { this.after = after }

            /**
             * Return results before this [ISO 8601](https://en.wikipedia.org/wiki/ISO_8601)
             * timestamp.
             */
            fun before(before: OffsetDateTime?) = apply { this.before = before }

            /**
             * Return results on or after this [ISO 8601](https://en.wikipedia.org/wiki/ISO_8601)
             * timestamp.
             */
            fun onOrAfter(onOrAfter: OffsetDateTime?) = apply { this.onOrAfter = onOrAfter }

            /**
             * Return results on or before this [ISO 8601](https://en.wikipedia.org/wiki/ISO_8601)
             * timestamp.
             */
            fun onOrBefore(onOrBefore: OffsetDateTime?) = apply { this.onOrBefore = onOrBefore }

            fun additionalProperties(additionalProperties: QueryParams) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun additionalProperties(additionalProperties: Map<String, Iterable<String>>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: String) = apply {
                additionalProperties.put(key, value)
            }

            fun putAdditionalProperties(key: String, values: Iterable<String>) = apply {
                additionalProperties.put(key, values)
            }

            fun putAllAdditionalProperties(additionalProperties: QueryParams) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, Iterable<String>>) =
                apply {
                    this.additionalProperties.putAll(additionalProperties)
                }

            fun replaceAdditionalProperties(key: String, value: String) = apply {
                additionalProperties.replace(key, value)
            }

            fun replaceAdditionalProperties(key: String, values: Iterable<String>) = apply {
                additionalProperties.replace(key, values)
            }

            fun replaceAllAdditionalProperties(additionalProperties: QueryParams) = apply {
                this.additionalProperties.replaceAll(additionalProperties)
            }

            fun replaceAllAdditionalProperties(
                additionalProperties: Map<String, Iterable<String>>
            ) = apply { this.additionalProperties.replaceAll(additionalProperties) }

            fun removeAdditionalProperties(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                additionalProperties.removeAll(keys)
            }

            /**
             * Returns an immutable instance of [CreatedAt].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): CreatedAt =
                CreatedAt(after, before, onOrAfter, onOrBefore, additionalProperties.build())
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is CreatedAt &&
                after == other.after &&
                before == other.before &&
                onOrAfter == other.onOrAfter &&
                onOrBefore == other.onOrBefore &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(after, before, onOrAfter, onOrBefore, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "CreatedAt{after=$after, before=$before, onOrAfter=$onOrAfter, onOrBefore=$onOrBefore, additionalProperties=$additionalProperties}"
    }

    class Purpose
    private constructor(private val in_: List<In>?, private val additionalProperties: QueryParams) {

        /**
         * Filter Files for those with the specified purpose or purposes. For GET requests, this
         * should be encoded as a comma-delimited string, such as `?in=one,two,three`.
         */
        fun in_(): List<In>? = in_

        /** Query params to send with the request. */
        fun _additionalProperties(): QueryParams = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Purpose]. */
            fun builder() = Builder()
        }

        /** A builder for [Purpose]. */
        class Builder internal constructor() {

            private var in_: MutableList<In>? = null
            private var additionalProperties: QueryParams.Builder = QueryParams.builder()

            internal fun from(purpose: Purpose) = apply {
                in_ = purpose.in_?.toMutableList()
                additionalProperties = purpose.additionalProperties.toBuilder()
            }

            /**
             * Filter Files for those with the specified purpose or purposes. For GET requests, this
             * should be encoded as a comma-delimited string, such as `?in=one,two,three`.
             */
            fun in_(in_: List<In>?) = apply { this.in_ = in_?.toMutableList() }

            /**
             * Adds a single [In] to [Builder.in_].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addIn(in_: In) = apply {
                this.in_ = (this.in_ ?: mutableListOf()).apply { add(in_) }
            }

            fun additionalProperties(additionalProperties: QueryParams) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun additionalProperties(additionalProperties: Map<String, Iterable<String>>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: String) = apply {
                additionalProperties.put(key, value)
            }

            fun putAdditionalProperties(key: String, values: Iterable<String>) = apply {
                additionalProperties.put(key, values)
            }

            fun putAllAdditionalProperties(additionalProperties: QueryParams) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, Iterable<String>>) =
                apply {
                    this.additionalProperties.putAll(additionalProperties)
                }

            fun replaceAdditionalProperties(key: String, value: String) = apply {
                additionalProperties.replace(key, value)
            }

            fun replaceAdditionalProperties(key: String, values: Iterable<String>) = apply {
                additionalProperties.replace(key, values)
            }

            fun replaceAllAdditionalProperties(additionalProperties: QueryParams) = apply {
                this.additionalProperties.replaceAll(additionalProperties)
            }

            fun replaceAllAdditionalProperties(
                additionalProperties: Map<String, Iterable<String>>
            ) = apply { this.additionalProperties.replaceAll(additionalProperties) }

            fun removeAdditionalProperties(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                additionalProperties.removeAll(keys)
            }

            /**
             * Returns an immutable instance of [Purpose].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Purpose = Purpose(in_?.toImmutable(), additionalProperties.build())
        }

        class In @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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
                 * A file to be attached to a Card Dispute. This must be a PDF, JPEG, TIFF, or PNG.
                 */
                val CARD_DISPUTE_ATTACHMENT = of("card_dispute_attachment")

                /** An image of the front of a check, used for check deposits. */
                val CHECK_IMAGE_FRONT = of("check_image_front")

                /** An image of the back of a check, used for check deposits. */
                val CHECK_IMAGE_BACK = of("check_image_back")

                /**
                 * An image of the front of a deposited check after processing by Increase and
                 * submission to the Federal Reserve.
                 */
                val PROCESSED_CHECK_IMAGE_FRONT = of("processed_check_image_front")

                /**
                 * An image of the back of a deposited check after processing by Increase and
                 * submission to the Federal Reserve.
                 */
                val PROCESSED_CHECK_IMAGE_BACK = of("processed_check_image_back")

                /** An image of a check that was mailed to a recipient. */
                val MAILED_CHECK_IMAGE = of("mailed_check_image")

                /**
                 * A document to be printed on an additional page and mailed with a check that
                 * you've requested Increase print. This must be a PDF whose pages are all US letter
                 * size and all have the same orientation.
                 */
                val CHECK_ATTACHMENT = of("check_attachment")

                /**
                 * An image to be used as the check voucher image, which is printed in the middle of
                 * the trifold area of a check. This must be a 2550x1100 pixel PNG.
                 */
                val CHECK_VOUCHER_IMAGE = of("check_voucher_image")

                /**
                 * A signature image to be printed on a check. This must be a 1320x120 pixel PNG.
                 */
                val CHECK_SIGNATURE = of("check_signature")

                /** A scanned mail item sent to Increase. */
                val INBOUND_MAIL_ITEM = of("inbound_mail_item")

                /** IRS Form 1099-INT. */
                val FORM_1099_INT = of("form_1099_int")

                /** IRS Form 1099-MISC. */
                val FORM_1099_MISC = of("form_1099_misc")

                /** IRS Form SS-4. */
                val FORM_SS_4 = of("form_ss_4")

                /** An image of a government-issued ID. */
                val IDENTITY_DOCUMENT = of("identity_document")

                /** A statement generated by Increase. */
                val INCREASE_STATEMENT = of("increase_statement")

                /** A supplemental document for a Loan Application. */
                val LOAN_APPLICATION_SUPPLEMENTAL_DOCUMENT =
                    of("loan_application_supplemental_document")

                /** A file purpose not covered by any of the other cases. */
                val OTHER = of("other")

                /** A legal document forming a trust. */
                val TRUST_FORMATION_DOCUMENT = of("trust_formation_document")

                /**
                 * A card image to be rendered inside digital wallet apps. This must be a 1536x969
                 * pixel PNG with the Visa Brand Mark sized and placed as in the digital card
                 * template.
                 */
                val DIGITAL_WALLET_ARTWORK = of("digital_wallet_artwork")

                /**
                 * An icon for you app to be rendered inside digital wallet apps. This must be a
                 * 100x100 pixel PNG.
                 */
                val DIGITAL_WALLET_APP_ICON = of("digital_wallet_app_icon")

                /**
                 * A card image to be printed on the front of a physical card. This must be a
                 * 2100x1344 pixel PNG with a density of 600 dots per inch (DPI) and no other color
                 * but black.
                 */
                val PHYSICAL_CARD_FRONT = of("physical_card_front")

                /** The image to be printed on the back of a physical card. */
                val PHYSICAL_CARD_BACK = of("physical_card_back")

                /**
                 * An image representing the entirety of the carrier used for a physical card. This
                 * must be a 2550x3300 pixel PNG with a density of 300 dots per inch (DPI) and no
                 * other color but black.
                 */
                val PHYSICAL_CARD_CARRIER = of("physical_card_carrier")

                /** A document requested by Increase. */
                val DOCUMENT_REQUEST = of("document_request")

                /** A supplemental document associated an an Entity. */
                val ENTITY_SUPPLEMENTAL_DOCUMENT = of("entity_supplemental_document")

                /** The results of an Export you requested via the dashboard or API. */
                val EXPORT = of("export")

                /** A fee statement. */
                val FEE_STATEMENT = of("fee_statement")

                /** An attachment to an Unusual Activity Report. */
                val UNUSUAL_ACTIVITY_REPORT_ATTACHMENT = of("unusual_activity_report_attachment")

                /** A document granting another entity access to the funds into your account. */
                val DEPOSIT_ACCOUNT_CONTROL_AGREEMENT = of("deposit_account_control_agreement")

                /**
                 * A file containing additional evidence for a Proof of Authorization Request
                 * Submission.
                 */
                val PROOF_OF_AUTHORIZATION_REQUEST_SUBMISSION =
                    of("proof_of_authorization_request_submission")

                /** An account verification letter. */
                val ACCOUNT_VERIFICATION_LETTER = of("account_verification_letter")

                /** Funding instructions. */
                val FUNDING_INSTRUCTIONS = of("funding_instructions")

                /** A Hold Harmless Letter. */
                val HOLD_HARMLESS_LETTER = of("hold_harmless_letter")

                /**
                 * A document to be printed on pages at the front of a Checkbook. This must be a PDF
                 * whose pages are all US letter size and all have the same orientation.
                 */
                val CHECKBOOK_LEADING_PAGES = of("checkbook_leading_pages")

                fun of(value: String) = In(JsonField.of(value))
            }

            /** An enum containing [In]'s known values. */
            enum class Known {
                /**
                 * A file to be attached to a Card Dispute. This must be a PDF, JPEG, TIFF, or PNG.
                 */
                CARD_DISPUTE_ATTACHMENT,
                /** An image of the front of a check, used for check deposits. */
                CHECK_IMAGE_FRONT,
                /** An image of the back of a check, used for check deposits. */
                CHECK_IMAGE_BACK,
                /**
                 * An image of the front of a deposited check after processing by Increase and
                 * submission to the Federal Reserve.
                 */
                PROCESSED_CHECK_IMAGE_FRONT,
                /**
                 * An image of the back of a deposited check after processing by Increase and
                 * submission to the Federal Reserve.
                 */
                PROCESSED_CHECK_IMAGE_BACK,
                /** An image of a check that was mailed to a recipient. */
                MAILED_CHECK_IMAGE,
                /**
                 * A document to be printed on an additional page and mailed with a check that
                 * you've requested Increase print. This must be a PDF whose pages are all US letter
                 * size and all have the same orientation.
                 */
                CHECK_ATTACHMENT,
                /**
                 * An image to be used as the check voucher image, which is printed in the middle of
                 * the trifold area of a check. This must be a 2550x1100 pixel PNG.
                 */
                CHECK_VOUCHER_IMAGE,
                /**
                 * A signature image to be printed on a check. This must be a 1320x120 pixel PNG.
                 */
                CHECK_SIGNATURE,
                /** A scanned mail item sent to Increase. */
                INBOUND_MAIL_ITEM,
                /** IRS Form 1099-INT. */
                FORM_1099_INT,
                /** IRS Form 1099-MISC. */
                FORM_1099_MISC,
                /** IRS Form SS-4. */
                FORM_SS_4,
                /** An image of a government-issued ID. */
                IDENTITY_DOCUMENT,
                /** A statement generated by Increase. */
                INCREASE_STATEMENT,
                /** A supplemental document for a Loan Application. */
                LOAN_APPLICATION_SUPPLEMENTAL_DOCUMENT,
                /** A file purpose not covered by any of the other cases. */
                OTHER,
                /** A legal document forming a trust. */
                TRUST_FORMATION_DOCUMENT,
                /**
                 * A card image to be rendered inside digital wallet apps. This must be a 1536x969
                 * pixel PNG with the Visa Brand Mark sized and placed as in the digital card
                 * template.
                 */
                DIGITAL_WALLET_ARTWORK,
                /**
                 * An icon for you app to be rendered inside digital wallet apps. This must be a
                 * 100x100 pixel PNG.
                 */
                DIGITAL_WALLET_APP_ICON,
                /**
                 * A card image to be printed on the front of a physical card. This must be a
                 * 2100x1344 pixel PNG with a density of 600 dots per inch (DPI) and no other color
                 * but black.
                 */
                PHYSICAL_CARD_FRONT,
                /** The image to be printed on the back of a physical card. */
                PHYSICAL_CARD_BACK,
                /**
                 * An image representing the entirety of the carrier used for a physical card. This
                 * must be a 2550x3300 pixel PNG with a density of 300 dots per inch (DPI) and no
                 * other color but black.
                 */
                PHYSICAL_CARD_CARRIER,
                /** A document requested by Increase. */
                DOCUMENT_REQUEST,
                /** A supplemental document associated an an Entity. */
                ENTITY_SUPPLEMENTAL_DOCUMENT,
                /** The results of an Export you requested via the dashboard or API. */
                EXPORT,
                /** A fee statement. */
                FEE_STATEMENT,
                /** An attachment to an Unusual Activity Report. */
                UNUSUAL_ACTIVITY_REPORT_ATTACHMENT,
                /** A document granting another entity access to the funds into your account. */
                DEPOSIT_ACCOUNT_CONTROL_AGREEMENT,
                /**
                 * A file containing additional evidence for a Proof of Authorization Request
                 * Submission.
                 */
                PROOF_OF_AUTHORIZATION_REQUEST_SUBMISSION,
                /** An account verification letter. */
                ACCOUNT_VERIFICATION_LETTER,
                /** Funding instructions. */
                FUNDING_INSTRUCTIONS,
                /** A Hold Harmless Letter. */
                HOLD_HARMLESS_LETTER,
                /**
                 * A document to be printed on pages at the front of a Checkbook. This must be a PDF
                 * whose pages are all US letter size and all have the same orientation.
                 */
                CHECKBOOK_LEADING_PAGES,
            }

            /**
             * An enum containing [In]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [In] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                /**
                 * A file to be attached to a Card Dispute. This must be a PDF, JPEG, TIFF, or PNG.
                 */
                CARD_DISPUTE_ATTACHMENT,
                /** An image of the front of a check, used for check deposits. */
                CHECK_IMAGE_FRONT,
                /** An image of the back of a check, used for check deposits. */
                CHECK_IMAGE_BACK,
                /**
                 * An image of the front of a deposited check after processing by Increase and
                 * submission to the Federal Reserve.
                 */
                PROCESSED_CHECK_IMAGE_FRONT,
                /**
                 * An image of the back of a deposited check after processing by Increase and
                 * submission to the Federal Reserve.
                 */
                PROCESSED_CHECK_IMAGE_BACK,
                /** An image of a check that was mailed to a recipient. */
                MAILED_CHECK_IMAGE,
                /**
                 * A document to be printed on an additional page and mailed with a check that
                 * you've requested Increase print. This must be a PDF whose pages are all US letter
                 * size and all have the same orientation.
                 */
                CHECK_ATTACHMENT,
                /**
                 * An image to be used as the check voucher image, which is printed in the middle of
                 * the trifold area of a check. This must be a 2550x1100 pixel PNG.
                 */
                CHECK_VOUCHER_IMAGE,
                /**
                 * A signature image to be printed on a check. This must be a 1320x120 pixel PNG.
                 */
                CHECK_SIGNATURE,
                /** A scanned mail item sent to Increase. */
                INBOUND_MAIL_ITEM,
                /** IRS Form 1099-INT. */
                FORM_1099_INT,
                /** IRS Form 1099-MISC. */
                FORM_1099_MISC,
                /** IRS Form SS-4. */
                FORM_SS_4,
                /** An image of a government-issued ID. */
                IDENTITY_DOCUMENT,
                /** A statement generated by Increase. */
                INCREASE_STATEMENT,
                /** A supplemental document for a Loan Application. */
                LOAN_APPLICATION_SUPPLEMENTAL_DOCUMENT,
                /** A file purpose not covered by any of the other cases. */
                OTHER,
                /** A legal document forming a trust. */
                TRUST_FORMATION_DOCUMENT,
                /**
                 * A card image to be rendered inside digital wallet apps. This must be a 1536x969
                 * pixel PNG with the Visa Brand Mark sized and placed as in the digital card
                 * template.
                 */
                DIGITAL_WALLET_ARTWORK,
                /**
                 * An icon for you app to be rendered inside digital wallet apps. This must be a
                 * 100x100 pixel PNG.
                 */
                DIGITAL_WALLET_APP_ICON,
                /**
                 * A card image to be printed on the front of a physical card. This must be a
                 * 2100x1344 pixel PNG with a density of 600 dots per inch (DPI) and no other color
                 * but black.
                 */
                PHYSICAL_CARD_FRONT,
                /** The image to be printed on the back of a physical card. */
                PHYSICAL_CARD_BACK,
                /**
                 * An image representing the entirety of the carrier used for a physical card. This
                 * must be a 2550x3300 pixel PNG with a density of 300 dots per inch (DPI) and no
                 * other color but black.
                 */
                PHYSICAL_CARD_CARRIER,
                /** A document requested by Increase. */
                DOCUMENT_REQUEST,
                /** A supplemental document associated an an Entity. */
                ENTITY_SUPPLEMENTAL_DOCUMENT,
                /** The results of an Export you requested via the dashboard or API. */
                EXPORT,
                /** A fee statement. */
                FEE_STATEMENT,
                /** An attachment to an Unusual Activity Report. */
                UNUSUAL_ACTIVITY_REPORT_ATTACHMENT,
                /** A document granting another entity access to the funds into your account. */
                DEPOSIT_ACCOUNT_CONTROL_AGREEMENT,
                /**
                 * A file containing additional evidence for a Proof of Authorization Request
                 * Submission.
                 */
                PROOF_OF_AUTHORIZATION_REQUEST_SUBMISSION,
                /** An account verification letter. */
                ACCOUNT_VERIFICATION_LETTER,
                /** Funding instructions. */
                FUNDING_INSTRUCTIONS,
                /** A Hold Harmless Letter. */
                HOLD_HARMLESS_LETTER,
                /**
                 * A document to be printed on pages at the front of a Checkbook. This must be a PDF
                 * whose pages are all US letter size and all have the same orientation.
                 */
                CHECKBOOK_LEADING_PAGES,
                /** An enum member indicating that [In] was instantiated with an unknown value. */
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
                    CARD_DISPUTE_ATTACHMENT -> Value.CARD_DISPUTE_ATTACHMENT
                    CHECK_IMAGE_FRONT -> Value.CHECK_IMAGE_FRONT
                    CHECK_IMAGE_BACK -> Value.CHECK_IMAGE_BACK
                    PROCESSED_CHECK_IMAGE_FRONT -> Value.PROCESSED_CHECK_IMAGE_FRONT
                    PROCESSED_CHECK_IMAGE_BACK -> Value.PROCESSED_CHECK_IMAGE_BACK
                    MAILED_CHECK_IMAGE -> Value.MAILED_CHECK_IMAGE
                    CHECK_ATTACHMENT -> Value.CHECK_ATTACHMENT
                    CHECK_VOUCHER_IMAGE -> Value.CHECK_VOUCHER_IMAGE
                    CHECK_SIGNATURE -> Value.CHECK_SIGNATURE
                    INBOUND_MAIL_ITEM -> Value.INBOUND_MAIL_ITEM
                    FORM_1099_INT -> Value.FORM_1099_INT
                    FORM_1099_MISC -> Value.FORM_1099_MISC
                    FORM_SS_4 -> Value.FORM_SS_4
                    IDENTITY_DOCUMENT -> Value.IDENTITY_DOCUMENT
                    INCREASE_STATEMENT -> Value.INCREASE_STATEMENT
                    LOAN_APPLICATION_SUPPLEMENTAL_DOCUMENT ->
                        Value.LOAN_APPLICATION_SUPPLEMENTAL_DOCUMENT
                    OTHER -> Value.OTHER
                    TRUST_FORMATION_DOCUMENT -> Value.TRUST_FORMATION_DOCUMENT
                    DIGITAL_WALLET_ARTWORK -> Value.DIGITAL_WALLET_ARTWORK
                    DIGITAL_WALLET_APP_ICON -> Value.DIGITAL_WALLET_APP_ICON
                    PHYSICAL_CARD_FRONT -> Value.PHYSICAL_CARD_FRONT
                    PHYSICAL_CARD_BACK -> Value.PHYSICAL_CARD_BACK
                    PHYSICAL_CARD_CARRIER -> Value.PHYSICAL_CARD_CARRIER
                    DOCUMENT_REQUEST -> Value.DOCUMENT_REQUEST
                    ENTITY_SUPPLEMENTAL_DOCUMENT -> Value.ENTITY_SUPPLEMENTAL_DOCUMENT
                    EXPORT -> Value.EXPORT
                    FEE_STATEMENT -> Value.FEE_STATEMENT
                    UNUSUAL_ACTIVITY_REPORT_ATTACHMENT -> Value.UNUSUAL_ACTIVITY_REPORT_ATTACHMENT
                    DEPOSIT_ACCOUNT_CONTROL_AGREEMENT -> Value.DEPOSIT_ACCOUNT_CONTROL_AGREEMENT
                    PROOF_OF_AUTHORIZATION_REQUEST_SUBMISSION ->
                        Value.PROOF_OF_AUTHORIZATION_REQUEST_SUBMISSION
                    ACCOUNT_VERIFICATION_LETTER -> Value.ACCOUNT_VERIFICATION_LETTER
                    FUNDING_INSTRUCTIONS -> Value.FUNDING_INSTRUCTIONS
                    HOLD_HARMLESS_LETTER -> Value.HOLD_HARMLESS_LETTER
                    CHECKBOOK_LEADING_PAGES -> Value.CHECKBOOK_LEADING_PAGES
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
                    CARD_DISPUTE_ATTACHMENT -> Known.CARD_DISPUTE_ATTACHMENT
                    CHECK_IMAGE_FRONT -> Known.CHECK_IMAGE_FRONT
                    CHECK_IMAGE_BACK -> Known.CHECK_IMAGE_BACK
                    PROCESSED_CHECK_IMAGE_FRONT -> Known.PROCESSED_CHECK_IMAGE_FRONT
                    PROCESSED_CHECK_IMAGE_BACK -> Known.PROCESSED_CHECK_IMAGE_BACK
                    MAILED_CHECK_IMAGE -> Known.MAILED_CHECK_IMAGE
                    CHECK_ATTACHMENT -> Known.CHECK_ATTACHMENT
                    CHECK_VOUCHER_IMAGE -> Known.CHECK_VOUCHER_IMAGE
                    CHECK_SIGNATURE -> Known.CHECK_SIGNATURE
                    INBOUND_MAIL_ITEM -> Known.INBOUND_MAIL_ITEM
                    FORM_1099_INT -> Known.FORM_1099_INT
                    FORM_1099_MISC -> Known.FORM_1099_MISC
                    FORM_SS_4 -> Known.FORM_SS_4
                    IDENTITY_DOCUMENT -> Known.IDENTITY_DOCUMENT
                    INCREASE_STATEMENT -> Known.INCREASE_STATEMENT
                    LOAN_APPLICATION_SUPPLEMENTAL_DOCUMENT ->
                        Known.LOAN_APPLICATION_SUPPLEMENTAL_DOCUMENT
                    OTHER -> Known.OTHER
                    TRUST_FORMATION_DOCUMENT -> Known.TRUST_FORMATION_DOCUMENT
                    DIGITAL_WALLET_ARTWORK -> Known.DIGITAL_WALLET_ARTWORK
                    DIGITAL_WALLET_APP_ICON -> Known.DIGITAL_WALLET_APP_ICON
                    PHYSICAL_CARD_FRONT -> Known.PHYSICAL_CARD_FRONT
                    PHYSICAL_CARD_BACK -> Known.PHYSICAL_CARD_BACK
                    PHYSICAL_CARD_CARRIER -> Known.PHYSICAL_CARD_CARRIER
                    DOCUMENT_REQUEST -> Known.DOCUMENT_REQUEST
                    ENTITY_SUPPLEMENTAL_DOCUMENT -> Known.ENTITY_SUPPLEMENTAL_DOCUMENT
                    EXPORT -> Known.EXPORT
                    FEE_STATEMENT -> Known.FEE_STATEMENT
                    UNUSUAL_ACTIVITY_REPORT_ATTACHMENT -> Known.UNUSUAL_ACTIVITY_REPORT_ATTACHMENT
                    DEPOSIT_ACCOUNT_CONTROL_AGREEMENT -> Known.DEPOSIT_ACCOUNT_CONTROL_AGREEMENT
                    PROOF_OF_AUTHORIZATION_REQUEST_SUBMISSION ->
                        Known.PROOF_OF_AUTHORIZATION_REQUEST_SUBMISSION
                    ACCOUNT_VERIFICATION_LETTER -> Known.ACCOUNT_VERIFICATION_LETTER
                    FUNDING_INSTRUCTIONS -> Known.FUNDING_INSTRUCTIONS
                    HOLD_HARMLESS_LETTER -> Known.HOLD_HARMLESS_LETTER
                    CHECKBOOK_LEADING_PAGES -> Known.CHECKBOOK_LEADING_PAGES
                    else -> throw IncreaseInvalidDataException("Unknown In: $value")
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
            fun validate(): In = apply {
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

                return other is In && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Purpose &&
                in_ == other.in_ &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(in_, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Purpose{in_=$in_, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is FileListParams &&
            createdAt == other.createdAt &&
            cursor == other.cursor &&
            idempotencyKey == other.idempotencyKey &&
            limit == other.limit &&
            purpose == other.purpose &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            createdAt,
            cursor,
            idempotencyKey,
            limit,
            purpose,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "FileListParams{createdAt=$createdAt, cursor=$cursor, idempotencyKey=$idempotencyKey, limit=$limit, purpose=$purpose, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
