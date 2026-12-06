package io.github.piotr_janczukowicz.github.api.privateregistries;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubPrivateRegistriesPublicKey(String keyId, String key) {
    public GitHubPrivateRegistriesPublicKey {
        requireNonNull(keyId, "keyId");
        requireNonNull(key, "key");
    }
}
