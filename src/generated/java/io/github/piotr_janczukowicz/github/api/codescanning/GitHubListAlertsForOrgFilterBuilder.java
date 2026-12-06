package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;

@Generated
public final class GitHubListAlertsForOrgFilterBuilder {

    private String toolName;
    private String toolGuid;
    private GitHubDirection direction;
    private GitHubCodeScanningAlertStateQuery state;
    private GitHubListAlertsForOrgSort sort;
    private GitHubCodeScanningAlertSeverity severity;
    private String assignees;

    private GitHubListAlertsForOrgFilterBuilder() {}

    public static GitHubListAlertsForOrgFilterBuilder builder() {
        return new GitHubListAlertsForOrgFilterBuilder();
    }

    public static GitHubListAlertsForOrgFilterBuilder builder(final GitHubListAlertsForOrgFilter from) {
        return new GitHubListAlertsForOrgFilterBuilder()
                .toolName(from.toolName())
                .toolGuid(from.toolGuid())
                .direction(from.direction())
                .state(from.state())
                .sort(from.sort())
                .severity(from.severity())
                .assignees(from.assignees());
    }

    public GitHubListAlertsForOrgFilterBuilder toolName(final String toolName) {
        this.toolName = toolName;
        return this;
    }

    public GitHubListAlertsForOrgFilterBuilder toolGuid(final String toolGuid) {
        this.toolGuid = toolGuid;
        return this;
    }

    public GitHubListAlertsForOrgFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListAlertsForOrgFilterBuilder state(final GitHubCodeScanningAlertStateQuery state) {
        this.state = state;
        return this;
    }

    public GitHubListAlertsForOrgFilterBuilder sort(final GitHubListAlertsForOrgSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListAlertsForOrgFilterBuilder severity(final GitHubCodeScanningAlertSeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitHubListAlertsForOrgFilterBuilder assignees(final String assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubListAlertsForOrgFilter build() {
        return new GitHubListAlertsForOrgFilter(toolName, toolGuid, direction, state, sort, severity, assignees);
    }
}
