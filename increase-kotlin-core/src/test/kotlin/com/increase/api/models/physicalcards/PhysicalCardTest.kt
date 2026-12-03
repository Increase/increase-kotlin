// File generated from our OpenAPI spec by Stainless.

package com.increase.api.models.physicalcards

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.increase.api.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PhysicalCardTest {

    @Test
    fun create() {
        val physicalCard =
            PhysicalCard.builder()
                .id("physical_card_ode8duyq5v2ynhjoharl")
                .accountId("account_in71c4amph0vgo2qllky")
                .cardId("card_oubs0hwk5rn6knuecxg2")
                .cardholder(
                    PhysicalCard.Cardholder.builder().firstName("Ian").lastName("Crease").build()
                )
                .companyName(null)
                .createdAt(OffsetDateTime.parse("2020-01-31T23:59:59Z"))
                .expirationMonth(11L)
                .expirationYear(2028L)
                .idempotencyKey(null)
                .physicalCardProfileId("physical_card_profile_m534d5rn9qyy9ufqxoec")
                .shipment(
                    PhysicalCard.Shipment.builder()
                        .address(
                            PhysicalCard.Shipment.Address.builder()
                                .city("New York")
                                .country("US")
                                .line1("33 Liberty Street")
                                .line2("Unit 2")
                                .line3(null)
                                .name("Ian Crease")
                                .phoneNumber(null)
                                .postalCode("10045")
                                .state("NY")
                                .build()
                        )
                        .method(PhysicalCard.Shipment.Method.USPS)
                        .schedule(PhysicalCard.Shipment.Schedule.NEXT_DAY)
                        .status(PhysicalCard.Shipment.Status.SHIPPED)
                        .tracking(
                            PhysicalCard.Shipment.Tracking.builder()
                                .number(null)
                                .returnNumber(null)
                                .returnReason(null)
                                .shippedAt(OffsetDateTime.parse("2020-01-31T23:59:59Z"))
                                .addUpdate(
                                    PhysicalCard.Shipment.Tracking.Update.builder()
                                        .carrierEstimatedDeliveryAt(null)
                                        .category(
                                            PhysicalCard.Shipment.Tracking.Update.Category
                                                .IN_TRANSIT
                                        )
                                        .city(null)
                                        .createdAt(OffsetDateTime.parse("2020-01-31T23:59:59Z"))
                                        .postalCode("10001")
                                        .state(null)
                                        .build()
                                )
                                .build()
                        )
                        .build()
                )
                .status(PhysicalCard.Status.ACTIVE)
                .type(PhysicalCard.Type.PHYSICAL_CARD)
                .build()

        assertThat(physicalCard.id()).isEqualTo("physical_card_ode8duyq5v2ynhjoharl")
        assertThat(physicalCard.accountId()).isEqualTo("account_in71c4amph0vgo2qllky")
        assertThat(physicalCard.cardId()).isEqualTo("card_oubs0hwk5rn6knuecxg2")
        assertThat(physicalCard.cardholder())
            .isEqualTo(
                PhysicalCard.Cardholder.builder().firstName("Ian").lastName("Crease").build()
            )
        assertThat(physicalCard.companyName()).isNull()
        assertThat(physicalCard.createdAt()).isEqualTo(OffsetDateTime.parse("2020-01-31T23:59:59Z"))
        assertThat(physicalCard.expirationMonth()).isEqualTo(11L)
        assertThat(physicalCard.expirationYear()).isEqualTo(2028L)
        assertThat(physicalCard.idempotencyKey()).isNull()
        assertThat(physicalCard.physicalCardProfileId())
            .isEqualTo("physical_card_profile_m534d5rn9qyy9ufqxoec")
        assertThat(physicalCard.shipment())
            .isEqualTo(
                PhysicalCard.Shipment.builder()
                    .address(
                        PhysicalCard.Shipment.Address.builder()
                            .city("New York")
                            .country("US")
                            .line1("33 Liberty Street")
                            .line2("Unit 2")
                            .line3(null)
                            .name("Ian Crease")
                            .phoneNumber(null)
                            .postalCode("10045")
                            .state("NY")
                            .build()
                    )
                    .method(PhysicalCard.Shipment.Method.USPS)
                    .schedule(PhysicalCard.Shipment.Schedule.NEXT_DAY)
                    .status(PhysicalCard.Shipment.Status.SHIPPED)
                    .tracking(
                        PhysicalCard.Shipment.Tracking.builder()
                            .number(null)
                            .returnNumber(null)
                            .returnReason(null)
                            .shippedAt(OffsetDateTime.parse("2020-01-31T23:59:59Z"))
                            .addUpdate(
                                PhysicalCard.Shipment.Tracking.Update.builder()
                                    .carrierEstimatedDeliveryAt(null)
                                    .category(
                                        PhysicalCard.Shipment.Tracking.Update.Category.IN_TRANSIT
                                    )
                                    .city(null)
                                    .createdAt(OffsetDateTime.parse("2020-01-31T23:59:59Z"))
                                    .postalCode("10001")
                                    .state(null)
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )
        assertThat(physicalCard.status()).isEqualTo(PhysicalCard.Status.ACTIVE)
        assertThat(physicalCard.type()).isEqualTo(PhysicalCard.Type.PHYSICAL_CARD)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val physicalCard =
            PhysicalCard.builder()
                .id("physical_card_ode8duyq5v2ynhjoharl")
                .accountId("account_in71c4amph0vgo2qllky")
                .cardId("card_oubs0hwk5rn6knuecxg2")
                .cardholder(
                    PhysicalCard.Cardholder.builder().firstName("Ian").lastName("Crease").build()
                )
                .companyName(null)
                .createdAt(OffsetDateTime.parse("2020-01-31T23:59:59Z"))
                .expirationMonth(11L)
                .expirationYear(2028L)
                .idempotencyKey(null)
                .physicalCardProfileId("physical_card_profile_m534d5rn9qyy9ufqxoec")
                .shipment(
                    PhysicalCard.Shipment.builder()
                        .address(
                            PhysicalCard.Shipment.Address.builder()
                                .city("New York")
                                .country("US")
                                .line1("33 Liberty Street")
                                .line2("Unit 2")
                                .line3(null)
                                .name("Ian Crease")
                                .phoneNumber(null)
                                .postalCode("10045")
                                .state("NY")
                                .build()
                        )
                        .method(PhysicalCard.Shipment.Method.USPS)
                        .schedule(PhysicalCard.Shipment.Schedule.NEXT_DAY)
                        .status(PhysicalCard.Shipment.Status.SHIPPED)
                        .tracking(
                            PhysicalCard.Shipment.Tracking.builder()
                                .number(null)
                                .returnNumber(null)
                                .returnReason(null)
                                .shippedAt(OffsetDateTime.parse("2020-01-31T23:59:59Z"))
                                .addUpdate(
                                    PhysicalCard.Shipment.Tracking.Update.builder()
                                        .carrierEstimatedDeliveryAt(null)
                                        .category(
                                            PhysicalCard.Shipment.Tracking.Update.Category
                                                .IN_TRANSIT
                                        )
                                        .city(null)
                                        .createdAt(OffsetDateTime.parse("2020-01-31T23:59:59Z"))
                                        .postalCode("10001")
                                        .state(null)
                                        .build()
                                )
                                .build()
                        )
                        .build()
                )
                .status(PhysicalCard.Status.ACTIVE)
                .type(PhysicalCard.Type.PHYSICAL_CARD)
                .build()

        val roundtrippedPhysicalCard =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(physicalCard),
                jacksonTypeRef<PhysicalCard>(),
            )

        assertThat(roundtrippedPhysicalCard).isEqualTo(physicalCard)
    }
}
