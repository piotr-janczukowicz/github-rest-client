package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleEnforcement;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
@GhesVersions(since = "3.23")
@RecordBuilder
public record GitHubActionsPolicy(
        long id,
        String name,
        GitHubActionsPolicyTarget target,
        GitHubActionsPolicySourceType sourceType,
        String source,
        GitHubRepositoryRuleEnforcement enforcement,
        @Nullable GitHubActionsPolicyConditions conditions,
        @Nullable List<GitHubActionsRule> rules,
        @Nullable String nodeId,
        @JsonProperty("_links") @Nullable GitHubActionsPolicyLinks links,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt) {
    public GitHubActionsPolicy {
        requireNonNull(name, "name");
        requireNonNull(target, "target");
        requireNonNull(sourceType, "sourceType");
        requireNonNull(source, "source");
        requireNonNull(enforcement, "enforcement");
    }
}
