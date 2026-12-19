// File generated from our OpenAPI spec by Stainless.

package com.increase.api.services.blocking

import com.increase.api.TestServerExtension
import com.increase.api.client.okhttp.IncreaseOkHttpClient
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class SecurityAuditLogServiceTest {

    @Test
    fun retrieve() {
        val client =
            IncreaseOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val securityAuditLogService = client.securityAuditLogs()

        val securityAuditLog =
            securityAuditLogService.retrieve("security_audit_log_j8yr0rnv3ohe4mn1jaef")

        securityAuditLog.validate()
    }

    @Test
    fun list() {
        val client =
            IncreaseOkHttpClient.builder()
                .baseUrl(TestServerExtension.BASE_URL)
                .apiKey("My API Key")
                .build()
        val securityAuditLogService = client.securityAuditLogs()

        val page = securityAuditLogService.list()

        page.response().validate()
    }
}
