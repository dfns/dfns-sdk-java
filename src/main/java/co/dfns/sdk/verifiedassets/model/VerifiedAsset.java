package co.dfns.sdk.verifiedassets.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonIgnoreProperties(ignoreUnknown = true)
public record VerifiedAsset(
    @JsonProperty("id") String id,
    @JsonProperty("network") Network network,
    @JsonProperty("tid") String tid,
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty("address") String address,
    @JsonProperty("name") String name,
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonProperty("symbol") String symbol,
    @JsonProperty("dateCreated") String dateCreated
) {}
