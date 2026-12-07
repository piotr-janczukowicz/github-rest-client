package io.github.piotr_janczukowicz.github.api.agentautomations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubCreateRepoAutomationTagPayload(
        String name, @Nullable String description, String idempotencyKey) {
    public GitHubCreateRepoAutomationTagPayload {
        requireNonNull(name, "name");
        requireNonNull(idempotencyKey, "idempotencyKey");
        requireMinLength(idempotencyKey, 1, "idempotencyKey");
    }
}
