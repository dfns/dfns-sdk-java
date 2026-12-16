package co.dfns.sdk.verifiedassets;

import co.dfns.sdk.internal.DfnsHttpClient;
import co.dfns.sdk.verifiedassets.model.*;
import java.util.List;
import co.dfns.sdk.PaginatedList;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import co.dfns.sdk.auth.UserActionChallenge;
import co.dfns.sdk.auth.CredentialAssertion;

public class DelegatedVerifiedAssetsAsyncClient {
    private final DfnsHttpClient httpClient;

    public DelegatedVerifiedAssetsAsyncClient(DfnsHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** List Verified Assets */
    public CompletableFuture<PaginatedList<VerifiedAsset>> listVerifiedAssets(ListVerifiedAssetsQuery query) {
        return httpClient.getAsync("/wallets/verified-assets", query.toMap(), new com.fasterxml.jackson.core.type.TypeReference<PaginatedList<VerifiedAsset>>() {});
    }

    /** Delegated signing step 1 for Create Verified Asset: returns the challenge to sign out-of-band. */
    public CompletableFuture<UserActionChallenge> createVerifiedAssetInit(CreateVerifiedAssetRequest body) {
        return httpClient.createUserActionChallengeAsync("POST", "/wallets/verified-assets", body);
    }

    /** Delegated signing step 2 for Create Verified Asset: submits the signed challenge and issues the request. */
    @SuppressWarnings("unchecked")
    public CompletableFuture<Map<String, Object>> createVerifiedAssetComplete(CreateVerifiedAssetRequest body, String challengeIdentifier, CredentialAssertion assertion) {
        return httpClient.completeUserActionSigningAsync(challengeIdentifier, assertion)
            .thenCompose(userAction -> httpClient.executeWithUserActionAsync("POST", "/wallets/verified-assets", java.util.Map.of(), body, (Class<Map<String, Object>>) (Class<?>) Map.class, userAction));
    }

    /** Delegated signing step 1 for Delete Verified Asset: returns the challenge to sign out-of-band. */
    public CompletableFuture<UserActionChallenge> deleteVerifiedAssetInit(String verifiedAssetId) {
        return httpClient.createUserActionChallengeAsync("DELETE", "/wallets/verified-assets/" + verifiedAssetId, null);
    }

    /** Delegated signing step 2 for Delete Verified Asset: submits the signed challenge and issues the request. */
    @SuppressWarnings("unchecked")
    public CompletableFuture<Map<String, Object>> deleteVerifiedAssetComplete(String verifiedAssetId, String challengeIdentifier, CredentialAssertion assertion) {
        return httpClient.completeUserActionSigningAsync(challengeIdentifier, assertion)
            .thenCompose(userAction -> httpClient.executeWithUserActionAsync("DELETE", "/wallets/verified-assets/" + verifiedAssetId, java.util.Map.of(), null, (Class<Map<String, Object>>) (Class<?>) Map.class, userAction));
    }
}
