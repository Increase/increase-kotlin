// File generated from our OpenAPI spec by Stainless.

package com.increase.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.increase.api.core.ClientOptions
import com.increase.api.core.RequestOptions
import com.increase.api.core.http.HttpResponseFor
import com.increase.api.models.securityauditlogs.SecurityAuditLog
import com.increase.api.models.securityauditlogs.SecurityAuditLogListPage
import com.increase.api.models.securityauditlogs.SecurityAuditLogListParams
import com.increase.api.models.securityauditlogs.SecurityAuditLogRetrieveParams

interface SecurityAuditLogService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): SecurityAuditLogService

    /** Retrieve a Security Audit Log */
    fun retrieve(
        securityAuditLogId: String,
        params: SecurityAuditLogRetrieveParams = SecurityAuditLogRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SecurityAuditLog =
        retrieve(params.toBuilder().securityAuditLogId(securityAuditLogId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        params: SecurityAuditLogRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SecurityAuditLog

    /** @see retrieve */
    fun retrieve(securityAuditLogId: String, requestOptions: RequestOptions): SecurityAuditLog =
        retrieve(securityAuditLogId, SecurityAuditLogRetrieveParams.none(), requestOptions)

    /** List Security Audit Logs */
    fun list(
        params: SecurityAuditLogListParams = SecurityAuditLogListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SecurityAuditLogListPage

    /** @see list */
    fun list(requestOptions: RequestOptions): SecurityAuditLogListPage =
        list(SecurityAuditLogListParams.none(), requestOptions)

    /**
     * A view of [SecurityAuditLogService] that provides access to raw HTTP responses for each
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
        ): SecurityAuditLogService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /security_audit_logs/{security_audit_log_id}`, but
         * is otherwise the same as [SecurityAuditLogService.retrieve].
         */
        @MustBeClosed
        fun retrieve(
            securityAuditLogId: String,
            params: SecurityAuditLogRetrieveParams = SecurityAuditLogRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SecurityAuditLog> =
            retrieve(
                params.toBuilder().securityAuditLogId(securityAuditLogId).build(),
                requestOptions,
            )

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: SecurityAuditLogRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SecurityAuditLog>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            securityAuditLogId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SecurityAuditLog> =
            retrieve(securityAuditLogId, SecurityAuditLogRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /security_audit_logs`, but is otherwise the same as
         * [SecurityAuditLogService.list].
         */
        @MustBeClosed
        fun list(
            params: SecurityAuditLogListParams = SecurityAuditLogListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SecurityAuditLogListPage>

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<SecurityAuditLogListPage> =
            list(SecurityAuditLogListParams.none(), requestOptions)
    }
}
