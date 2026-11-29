package io.github.piotr_janczukowicz.github.api.checks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubDeploymentSimple(
        String url,
        long id,
        String nodeId,
        String task,
        @Nullable String originalEnvironment,
        String environment,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        Instant createdAt,
        Instant updatedAt,
        String statusesUrl,
        String repositoryUrl,
        @Nullable Boolean transientEnvironment,
        @Nullable Boolean productionEnvironment,
        @Nullable GitHubIntegration performedViaGithubApp) {
    public GitHubDeploymentSimple {
        requireNonNull(url, "url");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(task, "task");
        requireNonNull(environment, "environment");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(statusesUrl, "statusesUrl");
        requireNonNull(repositoryUrl, "repositoryUrl");
    }
}
