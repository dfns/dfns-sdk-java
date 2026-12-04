package co.dfns.sdk.wallets.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public record BatchGetWalletAssetsRequest(
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty("walletIds") List<String> walletIds,
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty("assets") String assets,
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty("tokens") List<Map<String, Object>> tokens,
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty("includeTotals") Boolean includeTotals,
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty("paginationToken") String paginationToken
) {}
