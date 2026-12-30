// File generated from our OpenAPI spec by Stainless.

package com.increase.api.services.async

import com.increase.api.core.ClientOptions
import com.increase.api.services.async.simulations.AccountRevenuePaymentServiceAsync
import com.increase.api.services.async.simulations.AccountStatementServiceAsync
import com.increase.api.services.async.simulations.AchTransferServiceAsync
import com.increase.api.services.async.simulations.CardAuthenticationServiceAsync
import com.increase.api.services.async.simulations.CardAuthorizationExpirationServiceAsync
import com.increase.api.services.async.simulations.CardAuthorizationServiceAsync
import com.increase.api.services.async.simulations.CardBalanceInquiryServiceAsync
import com.increase.api.services.async.simulations.CardDisputeServiceAsync
import com.increase.api.services.async.simulations.CardFinancialServiceAsync
import com.increase.api.services.async.simulations.CardFuelConfirmationServiceAsync
import com.increase.api.services.async.simulations.CardIncrementServiceAsync
import com.increase.api.services.async.simulations.CardPurchaseSupplementServiceAsync
import com.increase.api.services.async.simulations.CardRefundServiceAsync
import com.increase.api.services.async.simulations.CardReversalServiceAsync
import com.increase.api.services.async.simulations.CardSettlementServiceAsync
import com.increase.api.services.async.simulations.CardTokenServiceAsync
import com.increase.api.services.async.simulations.CardValidationServiceAsync
import com.increase.api.services.async.simulations.CheckDepositServiceAsync
import com.increase.api.services.async.simulations.CheckTransferServiceAsync
import com.increase.api.services.async.simulations.CheckbookServiceAsync
import com.increase.api.services.async.simulations.DigitalWalletTokenRequestServiceAsync
import com.increase.api.services.async.simulations.EntityOnboardingSessionServiceAsync
import com.increase.api.services.async.simulations.EntityServiceAsync
import com.increase.api.services.async.simulations.ExportServiceAsync
import com.increase.api.services.async.simulations.FednowTransferServiceAsync
import com.increase.api.services.async.simulations.InboundAchTransferServiceAsync
import com.increase.api.services.async.simulations.InboundCheckDepositServiceAsync
import com.increase.api.services.async.simulations.InboundFednowTransferServiceAsync
import com.increase.api.services.async.simulations.InboundMailItemServiceAsync
import com.increase.api.services.async.simulations.InboundRealTimePaymentsTransferServiceAsync
import com.increase.api.services.async.simulations.InboundWireDrawdownRequestServiceAsync
import com.increase.api.services.async.simulations.InboundWireTransferServiceAsync
import com.increase.api.services.async.simulations.InterestPaymentServiceAsync
import com.increase.api.services.async.simulations.PendingTransactionServiceAsync
import com.increase.api.services.async.simulations.PhysicalCardServiceAsync
import com.increase.api.services.async.simulations.ProgramServiceAsync
import com.increase.api.services.async.simulations.RealTimePaymentsTransferServiceAsync
import com.increase.api.services.async.simulations.SecurityAuditLogServiceAsync
import com.increase.api.services.async.simulations.WireDrawdownRequestServiceAsync
import com.increase.api.services.async.simulations.WireTransferServiceAsync

interface SimulationServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: (ClientOptions.Builder) -> Unit): SimulationServiceAsync

    fun interestPayments(): InterestPaymentServiceAsync

    fun accountRevenuePayments(): AccountRevenuePaymentServiceAsync

    fun cardAuthorizations(): CardAuthorizationServiceAsync

    fun cardBalanceInquiries(): CardBalanceInquiryServiceAsync

    fun cardValidations(): CardValidationServiceAsync

    fun cardFinancials(): CardFinancialServiceAsync

    fun cardAuthorizationExpirations(): CardAuthorizationExpirationServiceAsync

    fun cardSettlements(): CardSettlementServiceAsync

    fun cardReversals(): CardReversalServiceAsync

    fun cardIncrements(): CardIncrementServiceAsync

    fun cardFuelConfirmations(): CardFuelConfirmationServiceAsync

    fun cardRefunds(): CardRefundServiceAsync

    fun cardAuthentications(): CardAuthenticationServiceAsync

    fun cardPurchaseSupplements(): CardPurchaseSupplementServiceAsync

    fun cardDisputes(): CardDisputeServiceAsync

    fun physicalCards(): PhysicalCardServiceAsync

    fun digitalWalletTokenRequests(): DigitalWalletTokenRequestServiceAsync

    fun pendingTransactions(): PendingTransactionServiceAsync

    fun achTransfers(): AchTransferServiceAsync

    fun inboundAchTransfers(): InboundAchTransferServiceAsync

    fun wireTransfers(): WireTransferServiceAsync

    fun inboundWireTransfers(): InboundWireTransferServiceAsync

    fun wireDrawdownRequests(): WireDrawdownRequestServiceAsync

    fun inboundWireDrawdownRequests(): InboundWireDrawdownRequestServiceAsync

    fun checkTransfers(): CheckTransferServiceAsync

    fun checkbooks(): CheckbookServiceAsync

    fun inboundCheckDeposits(): InboundCheckDepositServiceAsync

    fun realTimePaymentsTransfers(): RealTimePaymentsTransferServiceAsync

    fun inboundRealTimePaymentsTransfers(): InboundRealTimePaymentsTransferServiceAsync

    fun fednowTransfers(): FednowTransferServiceAsync

    fun inboundFednowTransfers(): InboundFednowTransferServiceAsync

    fun checkDeposits(): CheckDepositServiceAsync

    fun inboundMailItems(): InboundMailItemServiceAsync

    fun entities(): EntityServiceAsync

    fun entityOnboardingSessions(): EntityOnboardingSessionServiceAsync

    fun programs(): ProgramServiceAsync

    fun accountStatements(): AccountStatementServiceAsync

    fun exports(): ExportServiceAsync

    fun securityAuditLogs(): SecurityAuditLogServiceAsync

    fun cardTokens(): CardTokenServiceAsync

    /**
     * A view of [SimulationServiceAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: (ClientOptions.Builder) -> Unit
        ): SimulationServiceAsync.WithRawResponse

        fun interestPayments(): InterestPaymentServiceAsync.WithRawResponse

        fun accountRevenuePayments(): AccountRevenuePaymentServiceAsync.WithRawResponse

        fun cardAuthorizations(): CardAuthorizationServiceAsync.WithRawResponse

        fun cardBalanceInquiries(): CardBalanceInquiryServiceAsync.WithRawResponse

        fun cardValidations(): CardValidationServiceAsync.WithRawResponse

        fun cardFinancials(): CardFinancialServiceAsync.WithRawResponse

        fun cardAuthorizationExpirations(): CardAuthorizationExpirationServiceAsync.WithRawResponse

        fun cardSettlements(): CardSettlementServiceAsync.WithRawResponse

        fun cardReversals(): CardReversalServiceAsync.WithRawResponse

        fun cardIncrements(): CardIncrementServiceAsync.WithRawResponse

        fun cardFuelConfirmations(): CardFuelConfirmationServiceAsync.WithRawResponse

        fun cardRefunds(): CardRefundServiceAsync.WithRawResponse

        fun cardAuthentications(): CardAuthenticationServiceAsync.WithRawResponse

        fun cardPurchaseSupplements(): CardPurchaseSupplementServiceAsync.WithRawResponse

        fun cardDisputes(): CardDisputeServiceAsync.WithRawResponse

        fun physicalCards(): PhysicalCardServiceAsync.WithRawResponse

        fun digitalWalletTokenRequests(): DigitalWalletTokenRequestServiceAsync.WithRawResponse

        fun pendingTransactions(): PendingTransactionServiceAsync.WithRawResponse

        fun achTransfers(): AchTransferServiceAsync.WithRawResponse

        fun inboundAchTransfers(): InboundAchTransferServiceAsync.WithRawResponse

        fun wireTransfers(): WireTransferServiceAsync.WithRawResponse

        fun inboundWireTransfers(): InboundWireTransferServiceAsync.WithRawResponse

        fun wireDrawdownRequests(): WireDrawdownRequestServiceAsync.WithRawResponse

        fun inboundWireDrawdownRequests(): InboundWireDrawdownRequestServiceAsync.WithRawResponse

        fun checkTransfers(): CheckTransferServiceAsync.WithRawResponse

        fun checkbooks(): CheckbookServiceAsync.WithRawResponse

        fun inboundCheckDeposits(): InboundCheckDepositServiceAsync.WithRawResponse

        fun realTimePaymentsTransfers(): RealTimePaymentsTransferServiceAsync.WithRawResponse

        fun inboundRealTimePaymentsTransfers():
            InboundRealTimePaymentsTransferServiceAsync.WithRawResponse

        fun fednowTransfers(): FednowTransferServiceAsync.WithRawResponse

        fun inboundFednowTransfers(): InboundFednowTransferServiceAsync.WithRawResponse

        fun checkDeposits(): CheckDepositServiceAsync.WithRawResponse

        fun inboundMailItems(): InboundMailItemServiceAsync.WithRawResponse

        fun entities(): EntityServiceAsync.WithRawResponse

        fun entityOnboardingSessions(): EntityOnboardingSessionServiceAsync.WithRawResponse

        fun programs(): ProgramServiceAsync.WithRawResponse

        fun accountStatements(): AccountStatementServiceAsync.WithRawResponse

        fun exports(): ExportServiceAsync.WithRawResponse

        fun securityAuditLogs(): SecurityAuditLogServiceAsync.WithRawResponse

        fun cardTokens(): CardTokenServiceAsync.WithRawResponse
    }
}
