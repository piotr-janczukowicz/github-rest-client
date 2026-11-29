package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubCvssSeverities;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubRepositoryAdvisory(
        String ghsaId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String cveId,
        String url,
        String htmlUrl,
        String summary,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubRepositoryAdvisorySeverity severity,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser author,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser publisher,
        List<GitHubAdvisoryIdentifier> identifiers,
        GitHubRepositoryAdvisoryState state,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant createdAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant updatedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant publishedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant closedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant withdrawnAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubRepositoryAdvisorySubmission submission,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable List<GitHubRepositoryAdvisoryVulnerability> vulnerabilities,
        @Nullable GitHubCvssSeverities cvssSeverities,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable List<GitHubAdvisoryCwe> cwes,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable List<String> cweIds,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable List<GitHubRepositoryAdvisoryCreditSummary> credits,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable List<GitHubRepositoryAdvisoryCredit> creditsDetailed,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable List<GitHubSimpleUser> collaboratingUsers,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable List<GitHubTeam> collaboratingTeams,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleRepository privateFork) {
    public GitHubRepositoryAdvisory {
        requireNonNull(ghsaId, "ghsaId");
        requireNonNull(url, "url");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(summary, "summary");
        requireMaxLength(summary, 1024, "summary");
        requireMaxLength(description, 65_535, "description");
        requireNonNull(identifiers, "identifiers");
        requireNonNull(state, "state");
    }
}
