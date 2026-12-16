package co.dfns.sdk.verifiedassets.model;

import java.util.HashMap;
import java.util.Map;

public class ListVerifiedAssetsQuery {
    private Long limit;
    private String paginationToken;
    private String sort;
    private Network network;

    public ListVerifiedAssetsQuery limit(Long limit) {
        this.limit = limit;
        return this;
    }

    public ListVerifiedAssetsQuery paginationToken(String paginationToken) {
        this.paginationToken = paginationToken;
        return this;
    }

    public ListVerifiedAssetsQuery sort(String sort) {
        this.sort = sort;
        return this;
    }

    public ListVerifiedAssetsQuery network(Network network) {
        this.network = network;
        return this;
    }

    public Map<String, String> toMap() {
        Map<String, String> map = new HashMap<>();
        if (limit != null) map.put("limit", String.valueOf(limit));
        if (paginationToken != null) map.put("paginationToken", String.valueOf(paginationToken));
        if (sort != null) map.put("sort", String.valueOf(sort));
        if (network != null) map.put("network", String.valueOf(network));
        return map;
    }
}
