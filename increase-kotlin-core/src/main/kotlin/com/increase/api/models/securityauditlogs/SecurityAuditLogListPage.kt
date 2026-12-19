// File generated from our OpenAPI spec by Stainless.

package com.increase.api.models.securityauditlogs

import com.increase.api.core.AutoPager
import com.increase.api.core.Page
import com.increase.api.core.checkRequired
import com.increase.api.services.blocking.SecurityAuditLogService
import java.util.Objects

/** @see SecurityAuditLogService.list */
class SecurityAuditLogListPage
private constructor(
    private val service: SecurityAuditLogService,
    private val params: SecurityAuditLogListParams,
    private val response: SecurityAuditLogListPageResponse,
) : Page<SecurityAuditLog> {

    /**
     * Delegates to [SecurityAuditLogListPageResponse], but gracefully handles missing data.
     *
     * @see SecurityAuditLogListPageResponse.data
     */
    fun data(): List<SecurityAuditLog> = response._data().getNullable("data") ?: emptyList()

    /**
     * Delegates to [SecurityAuditLogListPageResponse], but gracefully handles missing data.
     *
     * @see SecurityAuditLogListPageResponse.nextCursor
     */
    fun nextCursor(): String? = response._nextCursor().getNullable("next_cursor")

    override fun items(): List<SecurityAuditLog> = data()

    override fun hasNextPage(): Boolean = items().isNotEmpty() && nextCursor() != null

    fun nextPageParams(): SecurityAuditLogListParams {
        val nextCursor =
            nextCursor() ?: throw IllegalStateException("Cannot construct next page params")
        return params.toBuilder().cursor(nextCursor).build()
    }

    override fun nextPage(): SecurityAuditLogListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<SecurityAuditLog> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): SecurityAuditLogListParams = params

    /** The response that this page was parsed from. */
    fun response(): SecurityAuditLogListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [SecurityAuditLogListPage].
         *
         * The following fields are required:
         * ```kotlin
         * .service()
         * .params()
         * .response()
         * ```
         */
        fun builder() = Builder()
    }

    /** A builder for [SecurityAuditLogListPage]. */
    class Builder internal constructor() {

        private var service: SecurityAuditLogService? = null
        private var params: SecurityAuditLogListParams? = null
        private var response: SecurityAuditLogListPageResponse? = null

        internal fun from(securityAuditLogListPage: SecurityAuditLogListPage) = apply {
            service = securityAuditLogListPage.service
            params = securityAuditLogListPage.params
            response = securityAuditLogListPage.response
        }

        fun service(service: SecurityAuditLogService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: SecurityAuditLogListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: SecurityAuditLogListPageResponse) = apply {
            this.response = response
        }

        /**
         * Returns an immutable instance of [SecurityAuditLogListPage].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```kotlin
         * .service()
         * .params()
         * .response()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): SecurityAuditLogListPage =
            SecurityAuditLogListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SecurityAuditLogListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "SecurityAuditLogListPage{service=$service, params=$params, response=$response}"
}
