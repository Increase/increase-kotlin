// File generated from our OpenAPI spec by Stainless.

package com.increase.api.models.securityauditlogs

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SecurityAuditLogRetrieveParamsTest {

    @Test
    fun create() {
        SecurityAuditLogRetrieveParams.builder()
            .securityAuditLogId("security_audit_log_j8yr0rnv3ohe4mn1jaef")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            SecurityAuditLogRetrieveParams.builder()
                .securityAuditLogId("security_audit_log_j8yr0rnv3ohe4mn1jaef")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("security_audit_log_j8yr0rnv3ohe4mn1jaef")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }
}
