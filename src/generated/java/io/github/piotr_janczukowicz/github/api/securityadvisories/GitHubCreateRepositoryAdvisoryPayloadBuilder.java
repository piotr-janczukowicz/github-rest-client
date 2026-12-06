package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubCreateRepositoryAdvisoryPayloadBuilder {

    private String summary;
    private String description;
    private OptionalNull<String> cveId;
    private List<GitHubRepositoryAdvisoryVulnerabilityPayload> vulnerabilities;
    private OptionalNull<List<String>> cweIds;
    private OptionalNull<List<GitHubRepositoryAdvisoryCreditPayload>> credits;
    private OptionalNull<GitHubRepositoryAdvisorySeverity> severity;
    private OptionalNull<String> cvssVectorString;
    private Boolean startPrivateFork;

    private GitHubCreateRepositoryAdvisoryPayloadBuilder() {}

    public static GitHubCreateRepositoryAdvisoryPayloadBuilder builder() {
        return new GitHubCreateRepositoryAdvisoryPayloadBuilder();
    }

    public static GitHubCreateRepositoryAdvisoryPayloadBuilder builder(final GitHubCreateRepositoryAdvisoryPayload from) {
        return new GitHubCreateRepositoryAdvisoryPayloadBuilder()
                .summary(from.summary())
                .description(from.description())
                .cveId(from.cveId())
                .vulnerabilities(from.vulnerabilities())
                .cweIds(from.cweIds())
                .credits(from.credits())
                .severity(from.severity())
                .cvssVectorString(from.cvssVectorString())
                .startPrivateFork(from.startPrivateFork());
    }

    public GitHubCreateRepositoryAdvisoryPayloadBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitHubCreateRepositoryAdvisoryPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateRepositoryAdvisoryPayloadBuilder cveId(final OptionalNull<String> cveId) {
        this.cveId = cveId;
        return this;
    }

    public GitHubCreateRepositoryAdvisoryPayloadBuilder vulnerabilities(final List<GitHubRepositoryAdvisoryVulnerabilityPayload> vulnerabilities) {
        this.vulnerabilities = vulnerabilities;
        return this;
    }

    public GitHubCreateRepositoryAdvisoryPayloadBuilder cweIds(final OptionalNull<List<String>> cweIds) {
        this.cweIds = cweIds;
        return this;
    }

    public GitHubCreateRepositoryAdvisoryPayloadBuilder credits(final OptionalNull<List<GitHubRepositoryAdvisoryCreditPayload>> credits) {
        this.credits = credits;
        return this;
    }

    public GitHubCreateRepositoryAdvisoryPayloadBuilder severity(final OptionalNull<GitHubRepositoryAdvisorySeverity> severity) {
        this.severity = severity;
        return this;
    }

    public GitHubCreateRepositoryAdvisoryPayloadBuilder cvssVectorString(final OptionalNull<String> cvssVectorString) {
        this.cvssVectorString = cvssVectorString;
        return this;
    }

    public GitHubCreateRepositoryAdvisoryPayloadBuilder startPrivateFork(final Boolean startPrivateFork) {
        this.startPrivateFork = startPrivateFork;
        return this;
    }

    public GitHubCreateRepositoryAdvisoryPayload build() {
        return new GitHubCreateRepositoryAdvisoryPayload(summary, description, cveId, vulnerabilities, cweIds, credits, severity, cvssVectorString, startPrivateFork);
    }
}
