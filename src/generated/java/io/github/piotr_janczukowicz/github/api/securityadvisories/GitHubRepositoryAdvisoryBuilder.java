package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubCvssSeverities;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubRepositoryAdvisoryBuilder {

    private String ghsaId;
    private String cveId;
    private String url;
    private String htmlUrl;
    private String summary;
    private String description;
    private GitHubRepositoryAdvisorySeverity severity;
    private GitHubSimpleUser author;
    private GitHubSimpleUser publisher;
    private List<GitHubAdvisoryIdentifier> identifiers;
    private GitHubRepositoryAdvisoryState state;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant publishedAt;
    private Instant closedAt;
    private Instant withdrawnAt;
    private GitHubRepositoryAdvisorySubmission submission;
    private List<GitHubRepositoryAdvisoryVulnerability> vulnerabilities;
    private GitHubCvssSeverities cvssSeverities;
    private List<GitHubAdvisoryCwe> cwes;
    private List<String> cweIds;
    private List<GitHubRepositoryAdvisoryCreditSummary> credits;
    private List<GitHubRepositoryAdvisoryCredit> creditsDetailed;
    private List<GitHubSimpleUser> collaboratingUsers;
    private List<GitHubTeam> collaboratingTeams;
    private GitHubSimpleRepository privateFork;

    private GitHubRepositoryAdvisoryBuilder() {}

    public static GitHubRepositoryAdvisoryBuilder builder() {
        return new GitHubRepositoryAdvisoryBuilder();
    }

    public static GitHubRepositoryAdvisoryBuilder builder(final GitHubRepositoryAdvisory from) {
        return new GitHubRepositoryAdvisoryBuilder()
                .ghsaId(from.ghsaId())
                .cveId(from.cveId())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .summary(from.summary())
                .description(from.description())
                .severity(from.severity())
                .author(from.author())
                .publisher(from.publisher())
                .identifiers(from.identifiers())
                .state(from.state())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .publishedAt(from.publishedAt())
                .closedAt(from.closedAt())
                .withdrawnAt(from.withdrawnAt())
                .submission(from.submission())
                .vulnerabilities(from.vulnerabilities())
                .cvssSeverities(from.cvssSeverities())
                .cwes(from.cwes())
                .cweIds(from.cweIds())
                .credits(from.credits())
                .creditsDetailed(from.creditsDetailed())
                .collaboratingUsers(from.collaboratingUsers())
                .collaboratingTeams(from.collaboratingTeams())
                .privateFork(from.privateFork());
    }

    public GitHubRepositoryAdvisoryBuilder ghsaId(final String ghsaId) {
        this.ghsaId = ghsaId;
        return this;
    }

    public GitHubRepositoryAdvisoryBuilder cveId(final String cveId) {
        this.cveId = cveId;
        return this;
    }

    public GitHubRepositoryAdvisoryBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubRepositoryAdvisoryBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubRepositoryAdvisoryBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitHubRepositoryAdvisoryBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubRepositoryAdvisoryBuilder severity(final GitHubRepositoryAdvisorySeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitHubRepositoryAdvisoryBuilder author(final GitHubSimpleUser author) {
        this.author = author;
        return this;
    }

    public GitHubRepositoryAdvisoryBuilder publisher(final GitHubSimpleUser publisher) {
        this.publisher = publisher;
        return this;
    }

    public GitHubRepositoryAdvisoryBuilder identifiers(final List<GitHubAdvisoryIdentifier> identifiers) {
        this.identifiers = identifiers;
        return this;
    }

    public GitHubRepositoryAdvisoryBuilder state(final GitHubRepositoryAdvisoryState state) {
        this.state = state;
        return this;
    }

    public GitHubRepositoryAdvisoryBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubRepositoryAdvisoryBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubRepositoryAdvisoryBuilder publishedAt(final Instant publishedAt) {
        this.publishedAt = publishedAt;
        return this;
    }

    public GitHubRepositoryAdvisoryBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubRepositoryAdvisoryBuilder withdrawnAt(final Instant withdrawnAt) {
        this.withdrawnAt = withdrawnAt;
        return this;
    }

    public GitHubRepositoryAdvisoryBuilder submission(final GitHubRepositoryAdvisorySubmission submission) {
        this.submission = submission;
        return this;
    }

    public GitHubRepositoryAdvisoryBuilder vulnerabilities(final List<GitHubRepositoryAdvisoryVulnerability> vulnerabilities) {
        this.vulnerabilities = vulnerabilities;
        return this;
    }

    public GitHubRepositoryAdvisoryBuilder cvssSeverities(final GitHubCvssSeverities cvssSeverities) {
        this.cvssSeverities = cvssSeverities;
        return this;
    }

    public GitHubRepositoryAdvisoryBuilder cwes(final List<GitHubAdvisoryCwe> cwes) {
        this.cwes = cwes;
        return this;
    }

    public GitHubRepositoryAdvisoryBuilder cweIds(final List<String> cweIds) {
        this.cweIds = cweIds;
        return this;
    }

    public GitHubRepositoryAdvisoryBuilder credits(final List<GitHubRepositoryAdvisoryCreditSummary> credits) {
        this.credits = credits;
        return this;
    }

    public GitHubRepositoryAdvisoryBuilder creditsDetailed(final List<GitHubRepositoryAdvisoryCredit> creditsDetailed) {
        this.creditsDetailed = creditsDetailed;
        return this;
    }

    public GitHubRepositoryAdvisoryBuilder collaboratingUsers(final List<GitHubSimpleUser> collaboratingUsers) {
        this.collaboratingUsers = collaboratingUsers;
        return this;
    }

    public GitHubRepositoryAdvisoryBuilder collaboratingTeams(final List<GitHubTeam> collaboratingTeams) {
        this.collaboratingTeams = collaboratingTeams;
        return this;
    }

    public GitHubRepositoryAdvisoryBuilder privateFork(final GitHubSimpleRepository privateFork) {
        this.privateFork = privateFork;
        return this;
    }

    public GitHubRepositoryAdvisory build() {
        return new GitHubRepositoryAdvisory(ghsaId, cveId, url, htmlUrl, summary, description, severity, author, publisher, identifiers, state, createdAt, updatedAt, publishedAt, closedAt, withdrawnAt, submission, vulnerabilities, cvssSeverities, cwes, cweIds, credits, creditsDetailed, collaboratingUsers, collaboratingTeams, privateFork);
    }
}
