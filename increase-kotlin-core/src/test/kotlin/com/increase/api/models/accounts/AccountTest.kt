// File generated from our OpenAPI spec by Stainless.

package com.increase.api.models.accounts

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.increase.api.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AccountTest {

    @Test
    fun create() {
        val account =
            Account.builder()
                .id("account_in71c4amph0vgo2qllky")
                .accountRevenueRate(null)
                .bank(Account.Bank.INCREASE_BANK)
                .closedAt(null)
                .createdAt(OffsetDateTime.parse("2020-01-31T23:59:59Z"))
                .currency(Account.Currency.USD)
                .entityId("entity_n8y8tnk2p9339ti393yi")
                .funding(Account.Funding.DEPOSITS)
                .idempotencyKey(null)
                .informationalEntityId(null)
                .interestRate("0.055")
                .name("My first account!")
                .programId("program_i2v2os4mwza1oetokh9i")
                .restrictions(
                    Account.Restrictions.builder()
                        .category(Account.Restrictions.Category.NO_WITHDRAWALS)
                        .restrictedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .status(Account.Status.OPEN)
                .type(Account.Type.ACCOUNT)
                .build()

        assertThat(account.id()).isEqualTo("account_in71c4amph0vgo2qllky")
        assertThat(account.accountRevenueRate()).isNull()
        assertThat(account.bank()).isEqualTo(Account.Bank.INCREASE_BANK)
        assertThat(account.closedAt()).isNull()
        assertThat(account.createdAt()).isEqualTo(OffsetDateTime.parse("2020-01-31T23:59:59Z"))
        assertThat(account.currency()).isEqualTo(Account.Currency.USD)
        assertThat(account.entityId()).isEqualTo("entity_n8y8tnk2p9339ti393yi")
        assertThat(account.funding()).isEqualTo(Account.Funding.DEPOSITS)
        assertThat(account.idempotencyKey()).isNull()
        assertThat(account.informationalEntityId()).isNull()
        assertThat(account.interestRate()).isEqualTo("0.055")
        assertThat(account.name()).isEqualTo("My first account!")
        assertThat(account.programId()).isEqualTo("program_i2v2os4mwza1oetokh9i")
        assertThat(account.restrictions())
            .isEqualTo(
                Account.Restrictions.builder()
                    .category(Account.Restrictions.Category.NO_WITHDRAWALS)
                    .restrictedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
        assertThat(account.status()).isEqualTo(Account.Status.OPEN)
        assertThat(account.type()).isEqualTo(Account.Type.ACCOUNT)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val account =
            Account.builder()
                .id("account_in71c4amph0vgo2qllky")
                .accountRevenueRate(null)
                .bank(Account.Bank.INCREASE_BANK)
                .closedAt(null)
                .createdAt(OffsetDateTime.parse("2020-01-31T23:59:59Z"))
                .currency(Account.Currency.USD)
                .entityId("entity_n8y8tnk2p9339ti393yi")
                .funding(Account.Funding.DEPOSITS)
                .idempotencyKey(null)
                .informationalEntityId(null)
                .interestRate("0.055")
                .name("My first account!")
                .programId("program_i2v2os4mwza1oetokh9i")
                .restrictions(
                    Account.Restrictions.builder()
                        .category(Account.Restrictions.Category.NO_WITHDRAWALS)
                        .restrictedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .status(Account.Status.OPEN)
                .type(Account.Type.ACCOUNT)
                .build()

        val roundtrippedAccount =
            jsonMapper.readValue(jsonMapper.writeValueAsString(account), jacksonTypeRef<Account>())

        assertThat(roundtrippedAccount).isEqualTo(account)
    }
}
