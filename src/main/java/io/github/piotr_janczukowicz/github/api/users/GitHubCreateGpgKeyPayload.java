package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCreateGpgKeyPayload(@Nullable String name, String armoredPublicKey) {
    public GitHubCreateGpgKeyPayload {
        requireNonNull(armoredPublicKey, "armoredPublicKey");
    }
}
