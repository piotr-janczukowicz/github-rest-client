package io.github.piotr_janczukowicz.github.api.dependabot;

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
public record GitHubDependabotAlertSecurityAdvisory(
        String ghsaId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String cveId,
        String summary,
        String description,
        List<GitHubDependabotAlertSecurityVulnerability> vulnerabilities,
        GitHubDependabotAlertSeverity severity,
        @Nullable GitHubDependabotAlertClassification classification,
        @Nullable GitHubCvssSeverities cvssSeverities,
        @Nullable GitHubSecurityAdvisoryEpss epss,
        List<GitHubDependabotAlertSecurityAdvisoryCwe> cwes,
        List<GitHubDependabotAlertSecurityAdvisoryIdentifier> identifiers,
        List<GitHubDependabotAlertSecurityAdvisoryReference> references,
        Instant publishedAt,
        Instant updatedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant withdrawnAt) {
    public GitHubDependabotAlertSecurityAdvisory {
        requireNonNull(ghsaId, "ghsaId");
        requireNonNull(summary, "summary");
        requireMaxLength(summary, 1024, "summary");
        requireNonNull(description, "description");
        requireNonNull(vulnerabilities, "vulnerabilities");
        requireNonNull(severity, "severity");
        requireNonNull(cwes, "cwes");
        requireNonNull(identifiers, "identifiers");
        requireNonNull(references, "references");
        requireNonNull(publishedAt, "publishedAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
