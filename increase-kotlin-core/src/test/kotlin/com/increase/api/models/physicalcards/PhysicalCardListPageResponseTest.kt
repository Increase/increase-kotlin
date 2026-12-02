// File generated from our OpenAPI spec by Stainless.

package com.increase.api.models.physicalcards

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.increase.api.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PhysicalCardListPageResponseTest {

    @Test
    fun create() {
        val physicalCardListPageResponse =
            PhysicalCardListPageResponse.builder()
                .addData(
                    PhysicalCard.builder()
                        .id("physical_card_ode8duyq5v2ynhjoharl")
                        .accountId("account_in71c4amph0vgo2qllky")
                        .cardId("card_oubs0hwk5rn6knuecxg2")
                        .cardholder(
                            PhysicalCard.Cardholder.builder()
                                .firstName("Ian")
                                .lastName("Crease")
                                .build()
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
                                                .createdAt(
                                                    OffsetDateTime.parse("2020-01-31T23:59:59Z")
                                                )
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
                )
                .nextCursor("v57w5d")
                .build()

        assertThat(physicalCardListPageResponse.data())
            .containsExactly(
                PhysicalCard.builder()
                    .id("physical_card_ode8duyq5v2ynhjoharl")
                    .accountId("account_in71c4amph0vgo2qllky")
                    .cardId("card_oubs0hwk5rn6knuecxg2")
                    .cardholder(
                        PhysicalCard.Cardholder.builder()
                            .firstName("Ian")
                            .lastName("Crease")
                            .build()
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
            )
        assertThat(physicalCardListPageResponse.nextCursor()).isEqualTo("v57w5d")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val physicalCardListPageResponse =
            PhysicalCardListPageResponse.builder()
                .addData(
                    PhysicalCard.builder()
                        .id("physical_card_ode8duyq5v2ynhjoharl")
                        .accountId("account_in71c4amph0vgo2qllky")
                        .cardId("card_oubs0hwk5rn6knuecxg2")
                        .cardholder(
                            PhysicalCard.Cardholder.builder()
                                .firstName("Ian")
                                .lastName("Crease")
                                .build()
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
                                                .createdAt(
                                                    OffsetDateTime.parse("2020-01-31T23:59:59Z")
                                                )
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
                )
                .nextCursor("v57w5d")
                .build()

        val roundtrippedPhysicalCardListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(physicalCardListPageResponse),
                jacksonTypeRef<PhysicalCardListPageResponse>(),
            )

        assertThat(roundtrippedPhysicalCardListPageResponse).isEqualTo(physicalCardListPageResponse)
    }
}
