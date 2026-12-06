package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import java.util.List;

@Generated
public final class GitHubListDependabotAlertsForRepoFilterBuilder {

    private String classification;
    private String state;
    private String severity;
    private String ecosystem;
    private String packageValue;
    private String manifest;
    private String epssPercentage;
    private List<String> has;
    private String assignee;
    private GitHubDependabotAlertScope scope;
    private String relationship;
    private GitHubDependabotAlertSort sort;
    private GitHubDirection direction;

    private GitHubListDependabotAlertsForRepoFilterBuilder() {}

    public static GitHubListDependabotAlertsForRepoFilterBuilder builder() {
        return new GitHubListDependabotAlertsForRepoFilterBuilder();
    }

    public static GitHubListDependabotAlertsForRepoFilterBuilder builder(final GitHubListDependabotAlertsForRepoFilter from) {
        return new GitHubListDependabotAlertsForRepoFilterBuilder()
                .classification(from.classification())
                .state(from.state())
                .severity(from.severity())
                .ecosystem(from.ecosystem())
                .packageValue(from.packageValue())
                .manifest(from.manifest())
                .epssPercentage(from.epssPercentage())
                .has(from.has())
                .assignee(from.assignee())
                .scope(from.scope())
                .relationship(from.relationship())
                .sort(from.sort())
                .direction(from.direction());
    }

    public GitHubListDependabotAlertsForRepoFilterBuilder classification(final String classification) {
        this.classification = classification;
        return this;
    }

    public GitHubListDependabotAlertsForRepoFilterBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubListDependabotAlertsForRepoFilterBuilder severity(final String severity) {
        this.severity = severity;
        return this;
    }

    public GitHubListDependabotAlertsForRepoFilterBuilder ecosystem(final String ecosystem) {
        this.ecosystem = ecosystem;
        return this;
    }

    public GitHubListDependabotAlertsForRepoFilterBuilder packageValue(final String packageValue) {
        this.packageValue = packageValue;
        return this;
    }

    public GitHubListDependabotAlertsForRepoFilterBuilder manifest(final String manifest) {
        this.manifest = manifest;
        return this;
    }

    public GitHubListDependabotAlertsForRepoFilterBuilder epssPercentage(final String epssPercentage) {
        this.epssPercentage = epssPercentage;
        return this;
    }

    public GitHubListDependabotAlertsForRepoFilterBuilder has(final List<String> has) {
        this.has = has;
        return this;
    }

    public GitHubListDependabotAlertsForRepoFilterBuilder assignee(final String assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubListDependabotAlertsForRepoFilterBuilder scope(final GitHubDependabotAlertScope scope) {
        this.scope = scope;
        return this;
    }

    public GitHubListDependabotAlertsForRepoFilterBuilder relationship(final String relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitHubListDependabotAlertsForRepoFilterBuilder sort(final GitHubDependabotAlertSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListDependabotAlertsForRepoFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListDependabotAlertsForRepoFilter build() {
        return new GitHubListDependabotAlertsForRepoFilter(classification, state, severity, ecosystem, packageValue, manifest, epssPercentage, has, assignee, scope, relationship, sort, direction);
    }
}
