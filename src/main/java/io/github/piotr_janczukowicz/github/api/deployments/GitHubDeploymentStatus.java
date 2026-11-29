package io.github.piotr_janczukowicz.github.api.deployments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubDeploymentStatus(
        String url,
        long id,
        String nodeId,
        GitHubDeploymentStatusState state,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser creator,
        String description,
        @Nullable String environment,
        String targetUrl,
        Instant createdAt,
        Instant updatedAt,
        String deploymentUrl,
        String repositoryUrl,
        @Nullable String environmentUrl,
        @Nullable String logUrl,
        @Nullable GitHubIntegration performedViaGithubApp) {
    public GitHubDeploymentStatus {
        requireNonNull(url, "url");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(state, "state");
        requireNonNull(description, "description");
        requireMaxLength(description, 140, "description");
        requireNonNull(targetUrl, "targetUrl");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(deploymentUrl, "deploymentUrl");
        requireNonNull(repositoryUrl, "repositoryUrl");
    }
}
