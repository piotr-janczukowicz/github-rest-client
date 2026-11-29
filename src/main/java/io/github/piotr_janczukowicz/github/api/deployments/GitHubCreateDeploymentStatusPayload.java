package io.github.piotr_janczukowicz.github.api.deployments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateDeploymentStatusPayload(
        GitHubDeploymentStatusState state,
        @Nullable String targetUrl,
        @Nullable String logUrl,
        @Nullable String description,
        @Nullable String environment,
        @Nullable String environmentUrl,
        @Nullable Boolean autoInactive) {
    public GitHubCreateDeploymentStatusPayload {
        requireNonNull(state, "state");
        requireMaxLength(description, 140, "description");
    }
}
