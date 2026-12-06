package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;

@Generated
public final class GitHubListAlertsForEnterpriseFilterBuilder {

    private String toolName;
    private String toolGuid;
    private GitHubDirection direction;
    private GitHubCodeScanningAlertStateQuery state;
    private GitHubListAlertsForEnterpriseSort sort;
    private String assignees;

    private GitHubListAlertsForEnterpriseFilterBuilder() {}

    public static GitHubListAlertsForEnterpriseFilterBuilder builder() {
        return new GitHubListAlertsForEnterpriseFilterBuilder();
    }

    public static GitHubListAlertsForEnterpriseFilterBuilder builder(final GitHubListAlertsForEnterpriseFilter from) {
        return new GitHubListAlertsForEnterpriseFilterBuilder()
                .toolName(from.toolName())
                .toolGuid(from.toolGuid())
                .direction(from.direction())
                .state(from.state())
                .sort(from.sort())
                .assignees(from.assignees());
    }

    public GitHubListAlertsForEnterpriseFilterBuilder toolName(final String toolName) {
        this.toolName = toolName;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder toolGuid(final String toolGuid) {
        this.toolGuid = toolGuid;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder state(final GitHubCodeScanningAlertStateQuery state) {
        this.state = state;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder sort(final GitHubListAlertsForEnterpriseSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder assignees(final String assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilter build() {
        return new GitHubListAlertsForEnterpriseFilter(toolName, toolGuid, direction, state, sort, assignees);
    }
}
