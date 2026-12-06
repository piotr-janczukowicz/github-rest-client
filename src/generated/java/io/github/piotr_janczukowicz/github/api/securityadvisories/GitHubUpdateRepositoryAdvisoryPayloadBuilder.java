package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubUpdateRepositoryAdvisoryPayloadBuilder {

    private String summary;
    private String description;
    private OptionalNull<String> cveId;
    private List<GitHubRepositoryAdvisoryVulnerabilityPayload> vulnerabilities;
    private OptionalNull<List<String>> cweIds;
    private OptionalNull<List<GitHubRepositoryAdvisoryCreditPayload>> credits;
    private OptionalNull<GitHubRepositoryAdvisorySeverity> severity;
    private OptionalNull<String> cvssVectorString;
    private GitHubRepositoryAdvisoryUpdateState state;
    private OptionalNull<List<String>> collaboratingUsers;
    private OptionalNull<List<String>> collaboratingTeams;

    private GitHubUpdateRepositoryAdvisoryPayloadBuilder() {}

    public static GitHubUpdateRepositoryAdvisoryPayloadBuilder builder() {
        return new GitHubUpdateRepositoryAdvisoryPayloadBuilder();
    }

    public static GitHubUpdateRepositoryAdvisoryPayloadBuilder builder(final GitHubUpdateRepositoryAdvisoryPayload from) {
        return new GitHubUpdateRepositoryAdvisoryPayloadBuilder()
                .summary(from.summary())
                .description(from.description())
                .cveId(from.cveId())
                .vulnerabilities(from.vulnerabilities())
                .cweIds(from.cweIds())
                .credits(from.credits())
                .severity(from.severity())
                .cvssVectorString(from.cvssVectorString())
                .state(from.state())
                .collaboratingUsers(from.collaboratingUsers())
                .collaboratingTeams(from.collaboratingTeams());
    }

    public GitHubUpdateRepositoryAdvisoryPayloadBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitHubUpdateRepositoryAdvisoryPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateRepositoryAdvisoryPayloadBuilder cveId(final OptionalNull<String> cveId) {
        this.cveId = cveId;
        return this;
    }

    public GitHubUpdateRepositoryAdvisoryPayloadBuilder vulnerabilities(final List<GitHubRepositoryAdvisoryVulnerabilityPayload> vulnerabilities) {
        this.vulnerabilities = vulnerabilities;
        return this;
    }

    public GitHubUpdateRepositoryAdvisoryPayloadBuilder cweIds(final OptionalNull<List<String>> cweIds) {
        this.cweIds = cweIds;
        return this;
    }

    public GitHubUpdateRepositoryAdvisoryPayloadBuilder credits(final OptionalNull<List<GitHubRepositoryAdvisoryCreditPayload>> credits) {
        this.credits = credits;
        return this;
    }

    public GitHubUpdateRepositoryAdvisoryPayloadBuilder severity(final OptionalNull<GitHubRepositoryAdvisorySeverity> severity) {
        this.severity = severity;
        return this;
    }

    public GitHubUpdateRepositoryAdvisoryPayloadBuilder cvssVectorString(final OptionalNull<String> cvssVectorString) {
        this.cvssVectorString = cvssVectorString;
        return this;
    }

    public GitHubUpdateRepositoryAdvisoryPayloadBuilder state(final GitHubRepositoryAdvisoryUpdateState state) {
        this.state = state;
        return this;
    }

    public GitHubUpdateRepositoryAdvisoryPayloadBuilder collaboratingUsers(final OptionalNull<List<String>> collaboratingUsers) {
        this.collaboratingUsers = collaboratingUsers;
        return this;
    }

    public GitHubUpdateRepositoryAdvisoryPayloadBuilder collaboratingTeams(final OptionalNull<List<String>> collaboratingTeams) {
        this.collaboratingTeams = collaboratingTeams;
        return this;
    }

    public GitHubUpdateRepositoryAdvisoryPayload build() {
        return new GitHubUpdateRepositoryAdvisoryPayload(summary, description, cveId, vulnerabilities, cweIds, credits, severity, cvssVectorString, state, collaboratingUsers, collaboratingTeams);
    }
}
