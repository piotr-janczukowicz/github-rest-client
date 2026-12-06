package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;

@Generated
public final class GitHubListAlertsForRepoFilterBuilder {

    private String toolName;
    private String toolGuid;
    private String ref;
    private Integer pr;
    private GitHubDirection direction;
    private GitHubListAlertsForRepoSort sort;
    private GitHubCodeScanningAlertStateQuery state;
    private GitHubCodeScanningAlertSeverity severity;
    private String assignees;

    private GitHubListAlertsForRepoFilterBuilder() {}

    public static GitHubListAlertsForRepoFilterBuilder builder() {
        return new GitHubListAlertsForRepoFilterBuilder();
    }

    public static GitHubListAlertsForRepoFilterBuilder builder(final GitHubListAlertsForRepoFilter from) {
        return new GitHubListAlertsForRepoFilterBuilder()
                .toolName(from.toolName())
                .toolGuid(from.toolGuid())
                .ref(from.ref())
                .pr(from.pr())
                .direction(from.direction())
                .sort(from.sort())
                .state(from.state())
                .severity(from.severity())
                .assignees(from.assignees());
    }

    public GitHubListAlertsForRepoFilterBuilder toolName(final String toolName) {
        this.toolName = toolName;
        return this;
    }

    public GitHubListAlertsForRepoFilterBuilder toolGuid(final String toolGuid) {
        this.toolGuid = toolGuid;
        return this;
    }

    public GitHubListAlertsForRepoFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubListAlertsForRepoFilterBuilder pr(final Integer pr) {
        this.pr = pr;
        return this;
    }

    public GitHubListAlertsForRepoFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListAlertsForRepoFilterBuilder sort(final GitHubListAlertsForRepoSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListAlertsForRepoFilterBuilder state(final GitHubCodeScanningAlertStateQuery state) {
        this.state = state;
        return this;
    }

    public GitHubListAlertsForRepoFilterBuilder severity(final GitHubCodeScanningAlertSeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitHubListAlertsForRepoFilterBuilder assignees(final String assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubListAlertsForRepoFilter build() {
        return new GitHubListAlertsForRepoFilter(toolName, toolGuid, ref, pr, direction, sort, state, severity, assignees);
    }
}
