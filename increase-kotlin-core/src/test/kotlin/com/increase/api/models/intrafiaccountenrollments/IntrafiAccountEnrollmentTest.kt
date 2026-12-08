// File generated from our OpenAPI spec by Stainless.

package com.increase.api.models.intrafiaccountenrollments

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.increase.api.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IntrafiAccountEnrollmentTest {

    @Test
    fun create() {
        val intrafiAccountEnrollment =
            IntrafiAccountEnrollment.builder()
                .id("intrafi_account_enrollment_w8l97znzreopkwf2tg75")
                .accountId("account_in71c4amph0vgo2qllky")
                .createdAt(OffsetDateTime.parse("2020-01-31T23:59:59Z"))
                .emailAddress("user@example.com")
                .idempotencyKey(null)
                .intrafiId("01234abcd")
                .status(IntrafiAccountEnrollment.Status.PENDING_ENROLLING)
                .type(IntrafiAccountEnrollment.Type.INTRAFI_ACCOUNT_ENROLLMENT)
                .build()

        assertThat(intrafiAccountEnrollment.id())
            .isEqualTo("intrafi_account_enrollment_w8l97znzreopkwf2tg75")
        assertThat(intrafiAccountEnrollment.accountId()).isEqualTo("account_in71c4amph0vgo2qllky")
        assertThat(intrafiAccountEnrollment.createdAt())
            .isEqualTo(OffsetDateTime.parse("2020-01-31T23:59:59Z"))
        assertThat(intrafiAccountEnrollment.emailAddress()).isEqualTo("user@example.com")
        assertThat(intrafiAccountEnrollment.idempotencyKey()).isNull()
        assertThat(intrafiAccountEnrollment.intrafiId()).isEqualTo("01234abcd")
        assertThat(intrafiAccountEnrollment.status())
            .isEqualTo(IntrafiAccountEnrollment.Status.PENDING_ENROLLING)
        assertThat(intrafiAccountEnrollment.type())
            .isEqualTo(IntrafiAccountEnrollment.Type.INTRAFI_ACCOUNT_ENROLLMENT)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val intrafiAccountEnrollment =
            IntrafiAccountEnrollment.builder()
                .id("intrafi_account_enrollment_w8l97znzreopkwf2tg75")
                .accountId("account_in71c4amph0vgo2qllky")
                .createdAt(OffsetDateTime.parse("2020-01-31T23:59:59Z"))
                .emailAddress("user@example.com")
                .idempotencyKey(null)
                .intrafiId("01234abcd")
                .status(IntrafiAccountEnrollment.Status.PENDING_ENROLLING)
                .type(IntrafiAccountEnrollment.Type.INTRAFI_ACCOUNT_ENROLLMENT)
                .build()

        val roundtrippedIntrafiAccountEnrollment =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(intrafiAccountEnrollment),
                jacksonTypeRef<IntrafiAccountEnrollment>(),
            )

        assertThat(roundtrippedIntrafiAccountEnrollment).isEqualTo(intrafiAccountEnrollment)
    }
}
