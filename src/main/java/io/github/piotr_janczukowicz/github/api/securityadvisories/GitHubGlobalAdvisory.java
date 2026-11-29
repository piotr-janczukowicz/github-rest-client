package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubCvssSeverities;
import io.github.piotr_janczukowicz.github.api.common.GitHubSecurityAdvisoryEpss;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubGlobalAdvisory(
        String ghsaId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String cveId,
        String url,
        String htmlUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String repositoryAdvisoryUrl,
        String summary,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        GitHubGlobalAdvisoryType type,
        GitHubSecurityAdvisorySeverity severity,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String sourceCodeLocation,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable List<GitHubAdvisoryIdentifier> identifiers,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable List<String> references,
        Instant publishedAt,
        Instant updatedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant githubReviewedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant nvdPublishedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant withdrawnAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable List<GitHubVulnerability> vulnerabilities,
        @Nullable GitHubCvssSeverities cvssSeverities,
        @Nullable GitHubSecurityAdvisoryEpss epss,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable List<GitHubAdvisoryCwe> cwes,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable List<GitHubGlobalAdvisoryCredit> credits) {
    public GitHubGlobalAdvisory {
        requireNonNull(ghsaId, "ghsaId");
        requireNonNull(url, "url");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(summary, "summary");
        requireMaxLength(summary, 1024, "summary");
        requireMaxLength(description, 65_535, "description");
        requireNonNull(type, "type");
        requireNonNull(severity, "severity");
        requireNonNull(publishedAt, "publishedAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
