package co.dfns.sdk.verifiedassets;

import co.dfns.sdk.internal.DfnsHttpClient;
import co.dfns.sdk.verifiedassets.model.*;
import java.util.List;
import co.dfns.sdk.PaginatedList;
import java.util.Map;

public class VerifiedAssetsClient {
    private final DfnsHttpClient httpClient;

    public VerifiedAssetsClient(DfnsHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** List Verified Assets */
    public PaginatedList<VerifiedAsset> listVerifiedAssets(ListVerifiedAssetsQuery query) {
        return httpClient.get("/wallets/verified-assets", query.toMap(), new com.fasterxml.jackson.core.type.TypeReference<PaginatedList<VerifiedAsset>>() {});
    }

    /** Create Verified Asset */
    @SuppressWarnings("unchecked")
    public Map<String, Object> createVerifiedAsset(CreateVerifiedAssetRequest body) {
        return httpClient.post("/wallets/verified-assets", java.util.Map.of(), body, (Class<Map<String, Object>>) (Class<?>) Map.class, true);
    }

    /** Delete Verified Asset */
    @SuppressWarnings("unchecked")
    public Map<String, Object> deleteVerifiedAsset(String verifiedAssetId) {
        return httpClient.delete("/wallets/verified-assets/" + verifiedAssetId, java.util.Map.of(), null, (Class<Map<String, Object>>) (Class<?>) Map.class, true);
    }
}
