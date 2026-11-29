package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubUpdatePublicMonitoringAlertForEnterprisePayload(
        GitHubSecretScanningAlertState state,
        @Nullable OptionalNull<GitHubUpdatePublicMonitoringAlertForEnterpriseResolution> resolution,
        @Nullable OptionalNull<String> resolutionComment) {
    public GitHubUpdatePublicMonitoringAlertForEnterprisePayload {
        requireNonNull(state, "state");
        if (state == GitHubSecretScanningAlertState.RESOLVED && (resolution == null || resolution.value() == null)) {
            throw new IllegalArgumentException("resolution is required when state is resolved");
        }
    }
}
