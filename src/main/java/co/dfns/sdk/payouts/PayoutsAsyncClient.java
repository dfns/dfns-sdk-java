package co.dfns.sdk.payouts;

import co.dfns.sdk.internal.DfnsHttpClient;
import co.dfns.sdk.payouts.model.*;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class PayoutsAsyncClient {
    private final DfnsHttpClient httpClient;

    public PayoutsAsyncClient(DfnsHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** List Payouts */
    public CompletableFuture<ListPayoutsResponse> listPayouts(ListPayoutsQuery query) {
        return httpClient.getAsync("/payouts", query.toMap(), ListPayoutsResponse.class);
    }

    /** Create Payout */
    public CompletableFuture<Object> createPayout(Object body) {
        return httpClient.postAsync("/payouts", java.util.Map.of(), body, Object.class, true);
    }

    /** Request Payout Quote */
    public CompletableFuture<RequestPayoutQuoteResponse> requestPayoutQuote(Object body) {
        return httpClient.postAsync("/payouts/quote", java.util.Map.of(), body, RequestPayoutQuoteResponse.class, false);
    }

    /** @deprecated Use {@link #requestPayoutQuote} instead. */
    @Deprecated
    public CompletableFuture<RequestPayoutQuoteResponse> createPayoutQuote(Object body) {
        return requestPayoutQuote(body);
    }

    /** Get Payout Status */
    public CompletableFuture<Object> getPayout(String payoutId) {
        return httpClient.getAsync("/payouts/" + payoutId, java.util.Map.of(), Object.class);
    }

    /** @deprecated Use {@link #getPayout} instead. */
    @Deprecated
    public CompletableFuture<Object> getPayoutStatus(String payoutId) {
        return getPayout(payoutId);
    }

    /** Create Payout Action */
    @SuppressWarnings("unchecked")
    public CompletableFuture<Map<String, Object>> createPayoutAction(String payoutId, Object body) {
        return httpClient.postAsync("/payouts/" + payoutId + "/action", java.util.Map.of(), body, (Class<Map<String, Object>>) (Class<?>) Map.class, true);
    }
}
