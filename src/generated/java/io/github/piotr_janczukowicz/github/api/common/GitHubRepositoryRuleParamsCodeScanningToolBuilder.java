package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleParamsCodeScanningToolBuilder {

    private GitHubRepositoryRuleCodeScanningAlertsThreshold alertsThreshold;
    private GitHubRepositoryRuleCodeScanningSecurityAlertsThreshold securityAlertsThreshold;
    private String tool;

    private GitHubRepositoryRuleParamsCodeScanningToolBuilder() {}

    public static GitHubRepositoryRuleParamsCodeScanningToolBuilder builder() {
        return new GitHubRepositoryRuleParamsCodeScanningToolBuilder();
    }

    public static GitHubRepositoryRuleParamsCodeScanningToolBuilder builder(final GitHubRepositoryRuleParamsCodeScanningTool from) {
        return new GitHubRepositoryRuleParamsCodeScanningToolBuilder()
                .alertsThreshold(from.alertsThreshold())
                .securityAlertsThreshold(from.securityAlertsThreshold())
                .tool(from.tool());
    }

    public GitHubRepositoryRuleParamsCodeScanningToolBuilder alertsThreshold(final GitHubRepositoryRuleCodeScanningAlertsThreshold alertsThreshold) {
        this.alertsThreshold = alertsThreshold;
        return this;
    }

    public GitHubRepositoryRuleParamsCodeScanningToolBuilder securityAlertsThreshold(final GitHubRepositoryRuleCodeScanningSecurityAlertsThreshold securityAlertsThreshold) {
        this.securityAlertsThreshold = securityAlertsThreshold;
        return this;
    }

    public GitHubRepositoryRuleParamsCodeScanningToolBuilder tool(final String tool) {
        this.tool = tool;
        return this;
    }

    public GitHubRepositoryRuleParamsCodeScanningTool build() {
        return new GitHubRepositoryRuleParamsCodeScanningTool(alertsThreshold, securityAlertsThreshold, tool);
    }
}
