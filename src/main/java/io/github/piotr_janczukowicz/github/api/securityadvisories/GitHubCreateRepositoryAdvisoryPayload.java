package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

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
public record GitHubCreateRepositoryAdvisoryPayload(
        String summary,
        String description,
        @Nullable OptionalNull<String> cveId,
        List<GitHubRepositoryAdvisoryVulnerabilityPayload> vulnerabilities,
        @Nullable OptionalNull<List<String>> cweIds,
        @Nullable OptionalNull<List<GitHubRepositoryAdvisoryCreditPayload>> credits,
        @Nullable OptionalNull<GitHubRepositoryAdvisorySeverity> severity,
        @Nullable OptionalNull<String> cvssVectorString,
        @Nullable Boolean startPrivateFork) {
    public GitHubCreateRepositoryAdvisoryPayload {
        requireNonNull(summary, "summary");
        requireMaxLength(summary, 1024, "summary");
        requireNonNull(description, "description");
        requireMaxLength(description, 65_535, "description");
        vulnerabilities = ListUtils.copyOf(vulnerabilities, "vulnerabilities");
        if (cweIds != null && cweIds.value() != null) {
            cweIds = OptionalNull.of(ListUtils.copyOf(cweIds.value(), "cweIds"));
        }
        if (credits != null && credits.value() != null) {
            credits = OptionalNull.of(ListUtils.copyOf(credits.value(), "credits"));
        }
    }
}
