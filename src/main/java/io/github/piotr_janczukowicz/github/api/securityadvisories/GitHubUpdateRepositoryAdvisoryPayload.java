package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubUpdateRepositoryAdvisoryPayload(
        @Nullable String summary,
        @Nullable String description,
        @Nullable OptionalNull<String> cveId,
        @Nullable List<GitHubRepositoryAdvisoryVulnerabilityPayload> vulnerabilities,
        @Nullable OptionalNull<List<String>> cweIds,
        @Nullable OptionalNull<List<GitHubRepositoryAdvisoryCreditPayload>> credits,
        @Nullable OptionalNull<GitHubRepositoryAdvisorySeverity> severity,
        @Nullable OptionalNull<String> cvssVectorString,
        @Nullable GitHubRepositoryAdvisoryUpdateState state,
        @Nullable OptionalNull<List<String>> collaboratingUsers,
        @Nullable OptionalNull<List<String>> collaboratingTeams) {
    public GitHubUpdateRepositoryAdvisoryPayload {
        requireMaxLength(summary, 1024, "summary");
        requireMaxLength(description, 65_535, "description");
        vulnerabilities = ListUtils.copy(vulnerabilities);
        if (cweIds != null && cweIds.value() != null) {
            cweIds = OptionalNull.of(ListUtils.copyOf(cweIds.value(), "cweIds"));
        }
        if (credits != null && credits.value() != null) {
            credits = OptionalNull.of(ListUtils.copyOf(credits.value(), "credits"));
        }
        if (collaboratingUsers != null && collaboratingUsers.value() != null) {
            collaboratingUsers = OptionalNull.of(ListUtils.copyOf(collaboratingUsers.value(), "collaboratingUsers"));
        }
        if (collaboratingTeams != null && collaboratingTeams.value() != null) {
            collaboratingTeams = OptionalNull.of(ListUtils.copyOf(collaboratingTeams.value(), "collaboratingTeams"));
        }
    }
}
