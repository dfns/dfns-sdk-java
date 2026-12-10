package co.dfns.sdk.auth.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CreateSecretsImportSessionResponse(
    @JsonProperty("publicKey") String publicKey,
    @JsonProperty("protectedHeader") Map<String, Object> protectedHeader
) {}
