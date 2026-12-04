// File generated from our OpenAPI spec by Stainless.

package com.increase.api.models.fednowtransfers

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class FednowTransferCreateParamsTest {

    @Test
    fun create() {
        FednowTransferCreateParams.builder()
            .amount(100L)
            .creditorName("Ian Crease")
            .debtorName("National Phonograph Company")
            .sourceAccountNumberId("account_number_v18nkfqm6afpsrvy82b2")
            .unstructuredRemittanceInformation("Invoice 29582")
            .accountNumber("987654321")
            .creditorAddress(
                FednowTransferCreateParams.CreditorAddress.builder()
                    .city("New York")
                    .country("US")
                    .postalCode("10045")
                    .state("NY")
                    .line1("33 Liberty Street")
                    .build()
            )
            .debtorAddress(
                FednowTransferCreateParams.DebtorAddress.builder()
                    .city("x")
                    .country("x")
                    .postalCode("postal_code")
                    .state("state")
                    .line1("x")
                    .build()
            )
            .externalAccountId("external_account_id")
            .requireApproval(true)
            .routingNumber("101050001")
            .build()
    }

    @Test
    fun body() {
        val params =
            FednowTransferCreateParams.builder()
                .amount(100L)
                .creditorName("Ian Crease")
                .debtorName("National Phonograph Company")
                .sourceAccountNumberId("account_number_v18nkfqm6afpsrvy82b2")
                .unstructuredRemittanceInformation("Invoice 29582")
                .accountNumber("987654321")
                .creditorAddress(
                    FednowTransferCreateParams.CreditorAddress.builder()
                        .city("New York")
                        .country("US")
                        .postalCode("10045")
                        .state("NY")
                        .line1("33 Liberty Street")
                        .build()
                )
                .debtorAddress(
                    FednowTransferCreateParams.DebtorAddress.builder()
                        .city("x")
                        .country("x")
                        .postalCode("postal_code")
                        .state("state")
                        .line1("x")
                        .build()
                )
                .externalAccountId("external_account_id")
                .requireApproval(true)
                .routingNumber("101050001")
                .build()

        val body = params._body()

        assertThat(body.amount()).isEqualTo(100L)
        assertThat(body.creditorName()).isEqualTo("Ian Crease")
        assertThat(body.debtorName()).isEqualTo("National Phonograph Company")
        assertThat(body.sourceAccountNumberId()).isEqualTo("account_number_v18nkfqm6afpsrvy82b2")
        assertThat(body.unstructuredRemittanceInformation()).isEqualTo("Invoice 29582")
        assertThat(body.accountNumber()).isEqualTo("987654321")
        assertThat(body.creditorAddress())
            .isEqualTo(
                FednowTransferCreateParams.CreditorAddress.builder()
                    .city("New York")
                    .country("US")
                    .postalCode("10045")
                    .state("NY")
                    .line1("33 Liberty Street")
                    .build()
            )
        assertThat(body.debtorAddress())
            .isEqualTo(
                FednowTransferCreateParams.DebtorAddress.builder()
                    .city("x")
                    .country("x")
                    .postalCode("postal_code")
                    .state("state")
                    .line1("x")
                    .build()
            )
        assertThat(body.externalAccountId()).isEqualTo("external_account_id")
        assertThat(body.requireApproval()).isEqualTo(true)
        assertThat(body.routingNumber()).isEqualTo("101050001")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            FednowTransferCreateParams.builder()
                .amount(100L)
                .creditorName("Ian Crease")
                .debtorName("National Phonograph Company")
                .sourceAccountNumberId("account_number_v18nkfqm6afpsrvy82b2")
                .unstructuredRemittanceInformation("Invoice 29582")
                .build()

        val body = params._body()

        assertThat(body.amount()).isEqualTo(100L)
        assertThat(body.creditorName()).isEqualTo("Ian Crease")
        assertThat(body.debtorName()).isEqualTo("National Phonograph Company")
        assertThat(body.sourceAccountNumberId()).isEqualTo("account_number_v18nkfqm6afpsrvy82b2")
        assertThat(body.unstructuredRemittanceInformation()).isEqualTo("Invoice 29582")
    }
}
