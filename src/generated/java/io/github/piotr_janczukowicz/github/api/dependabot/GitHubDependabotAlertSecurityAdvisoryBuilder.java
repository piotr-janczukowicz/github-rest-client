package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubCvssSeverities;
import io.github.piotr_janczukowicz.github.api.common.GitHubSecurityAdvisoryEpss;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubDependabotAlertSecurityAdvisoryBuilder {

    private String ghsaId;
    private String cveId;
    private String summary;
    private String description;
    private List<GitHubDependabotAlertSecurityVulnerability> vulnerabilities;
    private GitHubDependabotAlertSeverity severity;
    private GitHubDependabotAlertClassification classification;
    private GitHubCvssSeverities cvssSeverities;
    private GitHubSecurityAdvisoryEpss epss;
    private List<GitHubDependabotAlertSecurityAdvisoryCwe> cwes;
    private List<GitHubDependabotAlertSecurityAdvisoryIdentifier> identifiers;
    private List<GitHubDependabotAlertSecurityAdvisoryReference> references;
    private Instant publishedAt;
    private Instant updatedAt;
    private Instant withdrawnAt;

    private GitHubDependabotAlertSecurityAdvisoryBuilder() {}

    public static GitHubDependabotAlertSecurityAdvisoryBuilder builder() {
        return new GitHubDependabotAlertSecurityAdvisoryBuilder();
    }

    public static GitHubDependabotAlertSecurityAdvisoryBuilder builder(final GitHubDependabotAlertSecurityAdvisory from) {
        return new GitHubDependabotAlertSecurityAdvisoryBuilder()
                .ghsaId(from.ghsaId())
                .cveId(from.cveId())
                .summary(from.summary())
                .description(from.description())
                .vulnerabilities(from.vulnerabilities())
                .severity(from.severity())
                .classification(from.classification())
                .cvssSeverities(from.cvssSeverities())
                .epss(from.epss())
                .cwes(from.cwes())
                .identifiers(from.identifiers())
                .references(from.references())
                .publishedAt(from.publishedAt())
                .updatedAt(from.updatedAt())
                .withdrawnAt(from.withdrawnAt());
    }

    public GitHubDependabotAlertSecurityAdvisoryBuilder ghsaId(final String ghsaId) {
        this.ghsaId = ghsaId;
        return this;
    }

    public GitHubDependabotAlertSecurityAdvisoryBuilder cveId(final String cveId) {
        this.cveId = cveId;
        return this;
    }

    public GitHubDependabotAlertSecurityAdvisoryBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitHubDependabotAlertSecurityAdvisoryBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubDependabotAlertSecurityAdvisoryBuilder vulnerabilities(final List<GitHubDependabotAlertSecurityVulnerability> vulnerabilities) {
        this.vulnerabilities = vulnerabilities;
        return this;
    }

    public GitHubDependabotAlertSecurityAdvisoryBuilder severity(final GitHubDependabotAlertSeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitHubDependabotAlertSecurityAdvisoryBuilder classification(final GitHubDependabotAlertClassification classification) {
        this.classification = classification;
        return this;
    }

    public GitHubDependabotAlertSecurityAdvisoryBuilder cvssSeverities(final GitHubCvssSeverities cvssSeverities) {
        this.cvssSeverities = cvssSeverities;
        return this;
    }

    public GitHubDependabotAlertSecurityAdvisoryBuilder epss(final GitHubSecurityAdvisoryEpss epss) {
        this.epss = epss;
        return this;
    }

    public GitHubDependabotAlertSecurityAdvisoryBuilder cwes(final List<GitHubDependabotAlertSecurityAdvisoryCwe> cwes) {
        this.cwes = cwes;
        return this;
    }

    public GitHubDependabotAlertSecurityAdvisoryBuilder identifiers(final List<GitHubDependabotAlertSecurityAdvisoryIdentifier> identifiers) {
        this.identifiers = identifiers;
        return this;
    }

    public GitHubDependabotAlertSecurityAdvisoryBuilder references(final List<GitHubDependabotAlertSecurityAdvisoryReference> references) {
        this.references = references;
        return this;
    }

    public GitHubDependabotAlertSecurityAdvisoryBuilder publishedAt(final Instant publishedAt) {
        this.publishedAt = publishedAt;
        return this;
    }

    public GitHubDependabotAlertSecurityAdvisoryBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubDependabotAlertSecurityAdvisoryBuilder withdrawnAt(final Instant withdrawnAt) {
        this.withdrawnAt = withdrawnAt;
        return this;
    }

    public GitHubDependabotAlertSecurityAdvisory build() {
        return new GitHubDependabotAlertSecurityAdvisory(ghsaId, cveId, summary, description, vulnerabilities, severity, classification, cvssSeverities, epss, cwes, identifiers, references, publishedAt, updatedAt, withdrawnAt);
    }
}
