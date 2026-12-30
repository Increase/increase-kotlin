// File generated from our OpenAPI spec by Stainless.

package com.increase.api.services.async.simulations

import com.google.errorprone.annotations.MustBeClosed
import com.increase.api.core.ClientOptions
import com.increase.api.core.RequestOptions
import com.increase.api.core.http.HttpResponseFor
import com.increase.api.models.securityauditlogs.SecurityAuditLog
import com.increase.api.models.simulations.securityauditlogs.SecurityAuditLogCreateParams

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

    /**
     * Simulate a [Security Audit Log](#security-audit-logs) in Sandbox, which are otherwise not
     * created in that environment. This creates a `changed_password` audit log. It does not
     * actually change any user's password.
     */
    suspend fun create(
        params: SecurityAuditLogCreateParams = SecurityAuditLogCreateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SecurityAuditLog

    /** @see create */
    suspend fun create(requestOptions: RequestOptions): SecurityAuditLog =
        create(SecurityAuditLogCreateParams.none(), requestOptions)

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
         * Returns a raw HTTP response for `post /simulations/security_audit_logs`, but is otherwise
         * the same as [SecurityAuditLogServiceAsync.create].
         */
        @MustBeClosed
        suspend fun create(
            params: SecurityAuditLogCreateParams = SecurityAuditLogCreateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SecurityAuditLog>

        /** @see create */
        @MustBeClosed
        suspend fun create(requestOptions: RequestOptions): HttpResponseFor<SecurityAuditLog> =
            create(SecurityAuditLogCreateParams.none(), requestOptions)
    }
}
