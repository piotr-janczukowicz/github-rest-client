package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCreatePushProtectionBypassPayload(
        GitHubSecretScanningPushProtectionBypassReason reason, String placeholderId) {
    public GitHubCreatePushProtectionBypassPayload {
        requireNonNull(reason, "reason");
        requireNonNull(placeholderId, "placeholderId");
    }
}
