// File generated from our OpenAPI spec by Stainless.

package com.increase.api.models.lockboxaddresses

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class LockboxAddressCreateParamsTest {

    @Test
    fun create() {
        LockboxAddressCreateParams.builder()
            .description("Lockbox Address 1")
            .state(LockboxAddressCreateParams.State.TX)
            .build()
    }

    @Test
    fun body() {
        val params =
            LockboxAddressCreateParams.builder()
                .description("Lockbox Address 1")
                .state(LockboxAddressCreateParams.State.TX)
                .build()

        val body = params._body()

        assertThat(body.description()).isEqualTo("Lockbox Address 1")
        assertThat(body.state()).isEqualTo(LockboxAddressCreateParams.State.TX)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = LockboxAddressCreateParams.builder().build()

        val body = params._body()
    }
}
