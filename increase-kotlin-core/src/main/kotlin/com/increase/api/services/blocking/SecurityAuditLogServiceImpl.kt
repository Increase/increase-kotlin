// File generated from our OpenAPI spec by Stainless.

package com.increase.api.services.blocking

import com.increase.api.core.ClientOptions
import com.increase.api.core.RequestOptions
import com.increase.api.core.checkRequired
import com.increase.api.core.handlers.errorBodyHandler
import com.increase.api.core.handlers.errorHandler
import com.increase.api.core.handlers.jsonHandler
import com.increase.api.core.http.HttpMethod
import com.increase.api.core.http.HttpRequest
import com.increase.api.core.http.HttpResponse
import com.increase.api.core.http.HttpResponse.Handler
import com.increase.api.core.http.HttpResponseFor
import com.increase.api.core.http.parseable
import com.increase.api.core.prepare
import com.increase.api.models.securityauditlogs.SecurityAuditLog
import com.increase.api.models.securityauditlogs.SecurityAuditLogListPage
import com.increase.api.models.securityauditlogs.SecurityAuditLogListPageResponse
import com.increase.api.models.securityauditlogs.SecurityAuditLogListParams
import com.increase.api.models.securityauditlogs.SecurityAuditLogRetrieveParams

class SecurityAuditLogServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    SecurityAuditLogService {

    private val withRawResponse: SecurityAuditLogService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): SecurityAuditLogService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: (ClientOptions.Builder) -> Unit): SecurityAuditLogService =
        SecurityAuditLogServiceImpl(clientOptions.toBuilder().apply(modifier).build())

    override fun retrieve(
        params: SecurityAuditLogRetrieveParams,
        requestOptions: RequestOptions,
    ): SecurityAuditLog =
        // get /security_audit_logs/{security_audit_log_id}
        withRawResponse().retrieve(params, requestOptions).parse()

    override fun list(
        params: SecurityAuditLogListParams,
        requestOptions: RequestOptions,
    ): SecurityAuditLogListPage =
        // get /security_audit_logs
        withRawResponse().list(params, requestOptions).parse()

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

        private val retrieveHandler: Handler<SecurityAuditLog> =
            jsonHandler<SecurityAuditLog>(clientOptions.jsonMapper)

        override fun retrieve(
            params: SecurityAuditLogRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SecurityAuditLog> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("securityAuditLogId", params.securityAuditLogId())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("security_audit_logs", params._pathParam(0))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val listHandler: Handler<SecurityAuditLogListPageResponse> =
            jsonHandler<SecurityAuditLogListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: SecurityAuditLogListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SecurityAuditLogListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("security_audit_logs")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { listHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
                    .let {
                        SecurityAuditLogListPage.builder()
                            .service(SecurityAuditLogServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }
    }
}
