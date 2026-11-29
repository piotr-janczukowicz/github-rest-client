package io.github.piotr_janczukowicz.github.api.deployments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubEnvironment(
        long id,
        String nodeId,
        String name,
        String url,
        String htmlUrl,
        Instant createdAt,
        Instant updatedAt,
        @Nullable List<GitHubEnvironmentProtectionRule> protectionRules,
        @Nullable GitHubDeploymentBranchPolicySettings deploymentBranchPolicy) {
    public GitHubEnvironment {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(name, "name");
        requireNonNull(url, "url");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
