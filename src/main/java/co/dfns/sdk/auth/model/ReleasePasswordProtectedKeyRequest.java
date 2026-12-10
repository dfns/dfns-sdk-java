package co.dfns.sdk.auth.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ReleasePasswordProtectedKeyRequest(
    @JsonProperty("challengeIdentifier") String challengeIdentifier,
    @JsonProperty("proofs") List<Map<String, Object>> proofs
) {}
