package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import java.util.List;

@Generated
public final class GitHubListAlertsForOrgFilterBuilder {

    private String classification;
    private String state;
    private String severity;
    private String ecosystem;
    private String packageValue;
    private String epssPercentage;
    private String artifactRegistryUrl;
    private String artifactRegistry;
    private List<String> has;
    private String assignee;
    private String runtimeRisk;
    private GitHubDependabotAlertScope scope;
    private String relationship;
    private GitHubDependabotAlertSort sort;
    private GitHubDirection direction;

    private GitHubListAlertsForOrgFilterBuilder() {}

    public static GitHubListAlertsForOrgFilterBuilder builder() {
        return new GitHubListAlertsForOrgFilterBuilder();
    }

    public static GitHubListAlertsForOrgFilterBuilder builder(final GitHubListAlertsForOrgFilter from) {
        return new GitHubListAlertsForOrgFilterBuilder()
                .classification(from.classification())
                .state(from.state())
                .severity(from.severity())
                .ecosystem(from.ecosystem())
                .packageValue(from.packageValue())
                .epssPercentage(from.epssPercentage())
                .artifactRegistryUrl(from.artifactRegistryUrl())
                .artifactRegistry(from.artifactRegistry())
                .has(from.has())
                .assignee(from.assignee())
                .runtimeRisk(from.runtimeRisk())
                .scope(from.scope())
                .relationship(from.relationship())
                .sort(from.sort())
                .direction(from.direction());
    }

    public GitHubListAlertsForOrgFilterBuilder classification(final String classification) {
        this.classification = classification;
        return this;
    }

    public GitHubListAlertsForOrgFilterBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubListAlertsForOrgFilterBuilder severity(final String severity) {
        this.severity = severity;
        return this;
    }

    public GitHubListAlertsForOrgFilterBuilder ecosystem(final String ecosystem) {
        this.ecosystem = ecosystem;
        return this;
    }

    public GitHubListAlertsForOrgFilterBuilder packageValue(final String packageValue) {
        this.packageValue = packageValue;
        return this;
    }

    public GitHubListAlertsForOrgFilterBuilder epssPercentage(final String epssPercentage) {
        this.epssPercentage = epssPercentage;
        return this;
    }

    public GitHubListAlertsForOrgFilterBuilder artifactRegistryUrl(final String artifactRegistryUrl) {
        this.artifactRegistryUrl = artifactRegistryUrl;
        return this;
    }

    public GitHubListAlertsForOrgFilterBuilder artifactRegistry(final String artifactRegistry) {
        this.artifactRegistry = artifactRegistry;
        return this;
    }

    public GitHubListAlertsForOrgFilterBuilder has(final List<String> has) {
        this.has = has;
        return this;
    }

    public GitHubListAlertsForOrgFilterBuilder assignee(final String assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubListAlertsForOrgFilterBuilder runtimeRisk(final String runtimeRisk) {
        this.runtimeRisk = runtimeRisk;
        return this;
    }

    public GitHubListAlertsForOrgFilterBuilder scope(final GitHubDependabotAlertScope scope) {
        this.scope = scope;
        return this;
    }

    public GitHubListAlertsForOrgFilterBuilder relationship(final String relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitHubListAlertsForOrgFilterBuilder sort(final GitHubDependabotAlertSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListAlertsForOrgFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListAlertsForOrgFilter build() {
        return new GitHubListAlertsForOrgFilter(classification, state, severity, ecosystem, packageValue, epssPercentage, artifactRegistryUrl, artifactRegistry, has, assignee, runtimeRisk, scope, relationship, sort, direction);
    }
}
