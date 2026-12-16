package co.dfns.sdk.verifiedassets.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CreateVerifiedAssetRequest(
    @JsonProperty("network") Network network,
    @JsonProperty("tid") String tid
) {}
