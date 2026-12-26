// File generated from our OpenAPI spec by Stainless.

package com.increase.api.services.blocking

import com.increase.api.core.ClientOptions
import com.increase.api.services.blocking.simulations.AccountRevenuePaymentService
import com.increase.api.services.blocking.simulations.AccountStatementService
import com.increase.api.services.blocking.simulations.AchTransferService
import com.increase.api.services.blocking.simulations.CardAuthenticationService
import com.increase.api.services.blocking.simulations.CardAuthorizationExpirationService
import com.increase.api.services.blocking.simulations.CardAuthorizationService
import com.increase.api.services.blocking.simulations.CardBalanceInquiryService
import com.increase.api.services.blocking.simulations.CardDisputeService
import com.increase.api.services.blocking.simulations.CardFinancialService
import com.increase.api.services.blocking.simulations.CardFuelConfirmationService
import com.increase.api.services.blocking.simulations.CardIncrementService
import com.increase.api.services.blocking.simulations.CardPurchaseSupplementService
import com.increase.api.services.blocking.simulations.CardRefundService
import com.increase.api.services.blocking.simulations.CardReversalService
import com.increase.api.services.blocking.simulations.CardSettlementService
import com.increase.api.services.blocking.simulations.CardTokenService
import com.increase.api.services.blocking.simulations.CardValidationService
import com.increase.api.services.blocking.simulations.CheckDepositService
import com.increase.api.services.blocking.simulations.CheckTransferService
import com.increase.api.services.blocking.simulations.CheckbookService
import com.increase.api.services.blocking.simulations.DigitalWalletTokenRequestService
import com.increase.api.services.blocking.simulations.EntityOnboardingSessionService
import com.increase.api.services.blocking.simulations.EntityService
import com.increase.api.services.blocking.simulations.ExportService
import com.increase.api.services.blocking.simulations.FednowTransferService
import com.increase.api.services.blocking.simulations.InboundAchTransferService
import com.increase.api.services.blocking.simulations.InboundCheckDepositService
import com.increase.api.services.blocking.simulations.InboundFednowTransferService
import com.increase.api.services.blocking.simulations.InboundMailItemService
import com.increase.api.services.blocking.simulations.InboundRealTimePaymentsTransferService
import com.increase.api.services.blocking.simulations.InboundWireDrawdownRequestService
import com.increase.api.services.blocking.simulations.InboundWireTransferService
import com.increase.api.services.blocking.simulations.InterestPaymentService
import com.increase.api.services.blocking.simulations.PendingTransactionService
import com.increase.api.services.blocking.simulations.PhysicalCardService
import com.increase.api.services.blocking.simulations.ProgramService
import com.increase.api.services.blocking.simulations.RealTimePaymentsTransferService
import com.increase.api.services.blocking.simulations.SecurityAuditLogService
import com.increase.api.services.blocking.simulations.WireDrawdownRequestService
import com.increase.api.services.blocking.simulations.WireTransferService

interface SimulationService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): SimulationService

    fun interestPayments(): InterestPaymentService

    fun accountRevenuePayments(): AccountRevenuePaymentService

    fun cardAuthorizations(): CardAuthorizationService

    fun cardBalanceInquiries(): CardBalanceInquiryService

    fun cardValidations(): CardValidationService

    fun cardFinancials(): CardFinancialService

    fun cardAuthorizationExpirations(): CardAuthorizationExpirationService

    fun cardSettlements(): CardSettlementService

    fun cardReversals(): CardReversalService

    fun cardIncrements(): CardIncrementService

    fun cardFuelConfirmations(): CardFuelConfirmationService

    fun cardRefunds(): CardRefundService

    fun cardAuthentications(): CardAuthenticationService

    fun cardPurchaseSupplements(): CardPurchaseSupplementService

    fun cardDisputes(): CardDisputeService

    fun physicalCards(): PhysicalCardService

    fun digitalWalletTokenRequests(): DigitalWalletTokenRequestService

    fun pendingTransactions(): PendingTransactionService

    fun achTransfers(): AchTransferService

    fun inboundAchTransfers(): InboundAchTransferService

    fun wireTransfers(): WireTransferService

    fun inboundWireTransfers(): InboundWireTransferService

    fun wireDrawdownRequests(): WireDrawdownRequestService

    fun inboundWireDrawdownRequests(): InboundWireDrawdownRequestService

    fun checkTransfers(): CheckTransferService

    fun checkbooks(): CheckbookService

    fun inboundCheckDeposits(): InboundCheckDepositService

    fun realTimePaymentsTransfers(): RealTimePaymentsTransferService

    fun inboundRealTimePaymentsTransfers(): InboundRealTimePaymentsTransferService

    fun fednowTransfers(): FednowTransferService

    fun inboundFednowTransfers(): InboundFednowTransferService

    fun checkDeposits(): CheckDepositService

    fun inboundMailItems(): InboundMailItemService

    fun entities(): EntityService

    fun entityOnboardingSessions(): EntityOnboardingSessionService

    fun programs(): ProgramService

    fun accountStatements(): AccountStatementService

    fun exports(): ExportService

    fun securityAuditLogs(): SecurityAuditLogService

    fun cardTokens(): CardTokenService

    /** A view of [SimulationService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): SimulationService.WithRawResponse

        fun interestPayments(): InterestPaymentService.WithRawResponse

        fun accountRevenuePayments(): AccountRevenuePaymentService.WithRawResponse

        fun cardAuthorizations(): CardAuthorizationService.WithRawResponse

        fun cardBalanceInquiries(): CardBalanceInquiryService.WithRawResponse

        fun cardValidations(): CardValidationService.WithRawResponse

        fun cardFinancials(): CardFinancialService.WithRawResponse

        fun cardAuthorizationExpirations(): CardAuthorizationExpirationService.WithRawResponse

        fun cardSettlements(): CardSettlementService.WithRawResponse

        fun cardReversals(): CardReversalService.WithRawResponse

        fun cardIncrements(): CardIncrementService.WithRawResponse

        fun cardFuelConfirmations(): CardFuelConfirmationService.WithRawResponse

        fun cardRefunds(): CardRefundService.WithRawResponse

        fun cardAuthentications(): CardAuthenticationService.WithRawResponse

        fun cardPurchaseSupplements(): CardPurchaseSupplementService.WithRawResponse

        fun cardDisputes(): CardDisputeService.WithRawResponse

        fun physicalCards(): PhysicalCardService.WithRawResponse

        fun digitalWalletTokenRequests(): DigitalWalletTokenRequestService.WithRawResponse

        fun pendingTransactions(): PendingTransactionService.WithRawResponse

        fun achTransfers(): AchTransferService.WithRawResponse

        fun inboundAchTransfers(): InboundAchTransferService.WithRawResponse

        fun wireTransfers(): WireTransferService.WithRawResponse

        fun inboundWireTransfers(): InboundWireTransferService.WithRawResponse

        fun wireDrawdownRequests(): WireDrawdownRequestService.WithRawResponse

        fun inboundWireDrawdownRequests(): InboundWireDrawdownRequestService.WithRawResponse

        fun checkTransfers(): CheckTransferService.WithRawResponse

        fun checkbooks(): CheckbookService.WithRawResponse

        fun inboundCheckDeposits(): InboundCheckDepositService.WithRawResponse

        fun realTimePaymentsTransfers(): RealTimePaymentsTransferService.WithRawResponse

        fun inboundRealTimePaymentsTransfers():
            InboundRealTimePaymentsTransferService.WithRawResponse

        fun fednowTransfers(): FednowTransferService.WithRawResponse

        fun inboundFednowTransfers(): InboundFednowTransferService.WithRawResponse

        fun checkDeposits(): CheckDepositService.WithRawResponse

        fun inboundMailItems(): InboundMailItemService.WithRawResponse

        fun entities(): EntityService.WithRawResponse

        fun entityOnboardingSessions(): EntityOnboardingSessionService.WithRawResponse

        fun programs(): ProgramService.WithRawResponse

        fun accountStatements(): AccountStatementService.WithRawResponse

        fun exports(): ExportService.WithRawResponse

        fun securityAuditLogs(): SecurityAuditLogService.WithRawResponse

        fun cardTokens(): CardTokenService.WithRawResponse
    }
}
