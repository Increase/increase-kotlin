// File generated from our OpenAPI spec by Stainless.

package com.increase.api.services.blocking.simulations

import com.increase.api.core.ClientOptions
import com.increase.api.core.RequestOptions
import com.increase.api.core.handlers.errorBodyHandler
import com.increase.api.core.handlers.errorHandler
import com.increase.api.core.handlers.jsonHandler
import com.increase.api.core.http.HttpMethod
import com.increase.api.core.http.HttpRequest
import com.increase.api.core.http.HttpResponse
import com.increase.api.core.http.HttpResponse.Handler
import com.increase.api.core.http.HttpResponseFor
import com.increase.api.core.http.json
import com.increase.api.core.http.parseable
import com.increase.api.core.prepare
import com.increase.api.models.securityauditlogs.SecurityAuditLog
import com.increase.api.models.simulations.securityauditlogs.SecurityAuditLogCreateParams

class SecurityAuditLogServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    SecurityAuditLogService {

    private val withRawResponse: SecurityAuditLogService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): SecurityAuditLogService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: (ClientOptions.Builder) -> Unit): SecurityAuditLogService =
        SecurityAuditLogServiceImpl(clientOptions.toBuilder().apply(modifier).build())

    override fun create(
        params: SecurityAuditLogCreateParams,
        requestOptions: RequestOptions,
    ): SecurityAuditLog =
        // post /simulations/security_audit_logs
        withRawResponse().create(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        SecurityAuditLogService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): SecurityAuditLogService.WithRawResponse =
            SecurityAuditLogServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier).build()
            )

        private val createHandler: Handler<SecurityAuditLog> =
            jsonHandler<SecurityAuditLog>(clientOptions.jsonMapper)

        override fun create(
            params: SecurityAuditLogCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SecurityAuditLog> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("simulations", "security_audit_logs")
                    .apply { params._body()?.let { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { createHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
