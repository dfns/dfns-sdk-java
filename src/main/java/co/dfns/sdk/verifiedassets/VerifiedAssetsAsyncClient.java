package co.dfns.sdk.verifiedassets;

import co.dfns.sdk.internal.DfnsHttpClient;
import co.dfns.sdk.verifiedassets.model.*;
import java.util.List;
import co.dfns.sdk.PaginatedList;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class VerifiedAssetsAsyncClient {
    private final DfnsHttpClient httpClient;

    public VerifiedAssetsAsyncClient(DfnsHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** List Verified Assets */
    public CompletableFuture<PaginatedList<VerifiedAsset>> listVerifiedAssets(ListVerifiedAssetsQuery query) {
        return httpClient.getAsync("/wallets/verified-assets", query.toMap(), new com.fasterxml.jackson.core.type.TypeReference<PaginatedList<VerifiedAsset>>() {});
    }

    /** Create Verified Asset */
    @SuppressWarnings("unchecked")
    public CompletableFuture<Map<String, Object>> createVerifiedAsset(CreateVerifiedAssetRequest body) {
        return httpClient.postAsync("/wallets/verified-assets", java.util.Map.of(), body, (Class<Map<String, Object>>) (Class<?>) Map.class, true);
    }

    /** Delete Verified Asset */
    @SuppressWarnings("unchecked")
    public CompletableFuture<Map<String, Object>> deleteVerifiedAsset(String verifiedAssetId) {
        return httpClient.deleteAsync("/wallets/verified-assets/" + verifiedAssetId, java.util.Map.of(), null, (Class<Map<String, Object>>) (Class<?>) Map.class, true);
    }
}
