package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubCvssSeverities;
import io.github.piotr_janczukowicz.github.api.common.GitHubSecurityAdvisoryEpss;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubGlobalAdvisoryBuilder {

    private String ghsaId;
    private String cveId;
    private String url;
    private String htmlUrl;
    private String repositoryAdvisoryUrl;
    private String summary;
    private String description;
    private GitHubGlobalAdvisoryType type;
    private GitHubSecurityAdvisorySeverity severity;
    private String sourceCodeLocation;
    private List<GitHubAdvisoryIdentifier> identifiers;
    private List<String> references;
    private Instant publishedAt;
    private Instant updatedAt;
    private Instant githubReviewedAt;
    private Instant nvdPublishedAt;
    private Instant withdrawnAt;
    private List<GitHubVulnerability> vulnerabilities;
    private GitHubCvssSeverities cvssSeverities;
    private GitHubSecurityAdvisoryEpss epss;
    private List<GitHubAdvisoryCwe> cwes;
    private List<GitHubGlobalAdvisoryCredit> credits;

    private GitHubGlobalAdvisoryBuilder() {}

    public static GitHubGlobalAdvisoryBuilder builder() {
        return new GitHubGlobalAdvisoryBuilder();
    }

    public static GitHubGlobalAdvisoryBuilder builder(final GitHubGlobalAdvisory from) {
        return new GitHubGlobalAdvisoryBuilder()
                .ghsaId(from.ghsaId())
                .cveId(from.cveId())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .repositoryAdvisoryUrl(from.repositoryAdvisoryUrl())
                .summary(from.summary())
                .description(from.description())
                .type(from.type())
                .severity(from.severity())
                .sourceCodeLocation(from.sourceCodeLocation())
                .identifiers(from.identifiers())
                .references(from.references())
                .publishedAt(from.publishedAt())
                .updatedAt(from.updatedAt())
                .githubReviewedAt(from.githubReviewedAt())
                .nvdPublishedAt(from.nvdPublishedAt())
                .withdrawnAt(from.withdrawnAt())
                .vulnerabilities(from.vulnerabilities())
                .cvssSeverities(from.cvssSeverities())
                .epss(from.epss())
                .cwes(from.cwes())
                .credits(from.credits());
    }

    public GitHubGlobalAdvisoryBuilder ghsaId(final String ghsaId) {
        this.ghsaId = ghsaId;
        return this;
    }

    public GitHubGlobalAdvisoryBuilder cveId(final String cveId) {
        this.cveId = cveId;
        return this;
    }

    public GitHubGlobalAdvisoryBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubGlobalAdvisoryBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubGlobalAdvisoryBuilder repositoryAdvisoryUrl(final String repositoryAdvisoryUrl) {
        this.repositoryAdvisoryUrl = repositoryAdvisoryUrl;
        return this;
    }

    public GitHubGlobalAdvisoryBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitHubGlobalAdvisoryBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubGlobalAdvisoryBuilder type(final GitHubGlobalAdvisoryType type) {
        this.type = type;
        return this;
    }

    public GitHubGlobalAdvisoryBuilder severity(final GitHubSecurityAdvisorySeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitHubGlobalAdvisoryBuilder sourceCodeLocation(final String sourceCodeLocation) {
        this.sourceCodeLocation = sourceCodeLocation;
        return this;
    }

    public GitHubGlobalAdvisoryBuilder identifiers(final List<GitHubAdvisoryIdentifier> identifiers) {
        this.identifiers = identifiers;
        return this;
    }

    public GitHubGlobalAdvisoryBuilder references(final List<String> references) {
        this.references = references;
        return this;
    }

    public GitHubGlobalAdvisoryBuilder publishedAt(final Instant publishedAt) {
        this.publishedAt = publishedAt;
        return this;
    }

    public GitHubGlobalAdvisoryBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubGlobalAdvisoryBuilder githubReviewedAt(final Instant githubReviewedAt) {
        this.githubReviewedAt = githubReviewedAt;
        return this;
    }

    public GitHubGlobalAdvisoryBuilder nvdPublishedAt(final Instant nvdPublishedAt) {
        this.nvdPublishedAt = nvdPublishedAt;
        return this;
    }

    public GitHubGlobalAdvisoryBuilder withdrawnAt(final Instant withdrawnAt) {
        this.withdrawnAt = withdrawnAt;
        return this;
    }

    public GitHubGlobalAdvisoryBuilder vulnerabilities(final List<GitHubVulnerability> vulnerabilities) {
        this.vulnerabilities = vulnerabilities;
        return this;
    }

    public GitHubGlobalAdvisoryBuilder cvssSeverities(final GitHubCvssSeverities cvssSeverities) {
        this.cvssSeverities = cvssSeverities;
        return this;
    }

    public GitHubGlobalAdvisoryBuilder epss(final GitHubSecurityAdvisoryEpss epss) {
        this.epss = epss;
        return this;
    }

    public GitHubGlobalAdvisoryBuilder cwes(final List<GitHubAdvisoryCwe> cwes) {
        this.cwes = cwes;
        return this;
    }

    public GitHubGlobalAdvisoryBuilder credits(final List<GitHubGlobalAdvisoryCredit> credits) {
        this.credits = credits;
        return this;
    }

    public GitHubGlobalAdvisory build() {
        return new GitHubGlobalAdvisory(ghsaId, cveId, url, htmlUrl, repositoryAdvisoryUrl, summary, description, type, severity, sourceCodeLocation, identifiers, references, publishedAt, updatedAt, githubReviewedAt, nvdPublishedAt, withdrawnAt, vulnerabilities, cvssSeverities, epss, cwes, credits);
    }
}
