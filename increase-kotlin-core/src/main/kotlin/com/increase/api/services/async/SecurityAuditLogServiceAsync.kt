// File generated from our OpenAPI spec by Stainless.

package com.increase.api.services.async

import com.google.errorprone.annotations.MustBeClosed
import com.increase.api.core.ClientOptions
import com.increase.api.core.RequestOptions
import com.increase.api.core.http.HttpResponseFor
import com.increase.api.models.securityauditlogs.SecurityAuditLog
import com.increase.api.models.securityauditlogs.SecurityAuditLogListPageAsync
import com.increase.api.models.securityauditlogs.SecurityAuditLogListParams
import com.increase.api.models.securityauditlogs.SecurityAuditLogRetrieveParams

interface SecurityAuditLogServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): SecurityAuditLogServiceAsync

    /** Retrieve a Security Audit Log */
    suspend fun retrieve(
        securityAuditLogId: String,
        params: SecurityAuditLogRetrieveParams = SecurityAuditLogRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SecurityAuditLog =
        retrieve(params.toBuilder().securityAuditLogId(securityAuditLogId).build(), requestOptions)

    /** @see retrieve */
    suspend fun retrieve(
        params: SecurityAuditLogRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SecurityAuditLog

    /** @see retrieve */
    suspend fun retrieve(
        securityAuditLogId: String,
        requestOptions: RequestOptions,
    ): SecurityAuditLog =
        retrieve(securityAuditLogId, SecurityAuditLogRetrieveParams.none(), requestOptions)

    /** List Security Audit Logs */
    suspend fun list(
        params: SecurityAuditLogListParams = SecurityAuditLogListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SecurityAuditLogListPageAsync

    /** @see list */
    suspend fun list(requestOptions: RequestOptions): SecurityAuditLogListPageAsync =
        list(SecurityAuditLogListParams.none(), requestOptions)

    /**
     * A view of [SecurityAuditLogServiceAsync] that provides access to raw HTTP responses for each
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
        ): SecurityAuditLogServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /security_audit_logs/{security_audit_log_id}`, but
         * is otherwise the same as [SecurityAuditLogServiceAsync.retrieve].
         */
        @MustBeClosed
        suspend fun retrieve(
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
        suspend fun retrieve(
            params: SecurityAuditLogRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SecurityAuditLog>

        /** @see retrieve */
        @MustBeClosed
        suspend fun retrieve(
            securityAuditLogId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SecurityAuditLog> =
            retrieve(securityAuditLogId, SecurityAuditLogRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /security_audit_logs`, but is otherwise the same as
         * [SecurityAuditLogServiceAsync.list].
         */
        @MustBeClosed
        suspend fun list(
            params: SecurityAuditLogListParams = SecurityAuditLogListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SecurityAuditLogListPageAsync>

        /** @see list */
        @MustBeClosed
        suspend fun list(
            requestOptions: RequestOptions
        ): HttpResponseFor<SecurityAuditLogListPageAsync> =
            list(SecurityAuditLogListParams.none(), requestOptions)
    }
}
