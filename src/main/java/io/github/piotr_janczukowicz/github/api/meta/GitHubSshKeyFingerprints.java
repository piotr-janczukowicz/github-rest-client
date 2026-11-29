package io.github.piotr_janczukowicz.github.api.meta;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSshKeyFingerprints(
        @JsonProperty("SHA256_RSA") @Nullable String sha256Rsa,
        @JsonProperty("SHA256_DSA") @Nullable String sha256Dsa,
        @JsonProperty("SHA256_ECDSA") @Nullable String sha256Ecdsa,
        @JsonProperty("SHA256_ED25519") @Nullable String sha256Ed25519) {}
