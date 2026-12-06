package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import java.util.List;

@Generated
public final class GitHubListAlertsForEnterpriseFilterBuilder {

    private String classification;
    private String state;
    private String severity;
    private String ecosystem;
    private String packageValue;
    private String epssPercentage;
    private List<String> has;
    private String assignee;
    private GitHubDependabotAlertScope scope;
    private String relationship;
    private GitHubDependabotAlertSort sort;
    private GitHubDirection direction;

    private GitHubListAlertsForEnterpriseFilterBuilder() {}

    public static GitHubListAlertsForEnterpriseFilterBuilder builder() {
        return new GitHubListAlertsForEnterpriseFilterBuilder();
    }

    public static GitHubListAlertsForEnterpriseFilterBuilder builder(final GitHubListAlertsForEnterpriseFilter from) {
        return new GitHubListAlertsForEnterpriseFilterBuilder()
                .classification(from.classification())
                .state(from.state())
                .severity(from.severity())
                .ecosystem(from.ecosystem())
                .packageValue(from.packageValue())
                .epssPercentage(from.epssPercentage())
                .has(from.has())
                .assignee(from.assignee())
                .scope(from.scope())
                .relationship(from.relationship())
                .sort(from.sort())
                .direction(from.direction());
    }

    public GitHubListAlertsForEnterpriseFilterBuilder classification(final String classification) {
        this.classification = classification;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder severity(final String severity) {
        this.severity = severity;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder ecosystem(final String ecosystem) {
        this.ecosystem = ecosystem;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder packageValue(final String packageValue) {
        this.packageValue = packageValue;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder epssPercentage(final String epssPercentage) {
        this.epssPercentage = epssPercentage;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder has(final List<String> has) {
        this.has = has;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder assignee(final String assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder scope(final GitHubDependabotAlertScope scope) {
        this.scope = scope;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder relationship(final String relationship) {
        this.relationship = relationship;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder sort(final GitHubDependabotAlertSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilter build() {
        return new GitHubListAlertsForEnterpriseFilter(classification, state, severity, ecosystem, packageValue, epssPercentage, has, assignee, scope, relationship, sort, direction);
    }
}
