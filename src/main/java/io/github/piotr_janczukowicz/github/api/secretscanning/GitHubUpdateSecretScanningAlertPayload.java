package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdateSecretScanningAlertPayload(
        @Nullable GitHubSecretScanningAlertState state,
        @Nullable OptionalNull<GitHubSecretScanningAlertResolution> resolution,
        @Nullable OptionalNull<String> resolutionComment,
        @Nullable OptionalNull<String> assignee,
        @Nullable OptionalNull<GitHubSecretScanningAlertUpdateValidity> validity) {
    public GitHubUpdateSecretScanningAlertPayload {
        if (state == null && assignee == null && validity == null) {
            throw new IllegalArgumentException("at least one of state, assignee or validity is required");
        }
        if (state == GitHubSecretScanningAlertState.RESOLVED && (resolution == null || resolution.value() == null)) {
            throw new IllegalArgumentException("resolution is required when state is resolved");
        }
    }
}
