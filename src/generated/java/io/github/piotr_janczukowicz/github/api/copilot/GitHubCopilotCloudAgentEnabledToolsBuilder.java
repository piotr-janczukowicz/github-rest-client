package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCopilotCloudAgentEnabledToolsBuilder {

    private boolean codeql;
    private boolean copilotCodeReview;
    private boolean secretScanning;
    private boolean dependencyVulnerabilityChecks;

    private GitHubCopilotCloudAgentEnabledToolsBuilder() {}

    public static GitHubCopilotCloudAgentEnabledToolsBuilder builder() {
        return new GitHubCopilotCloudAgentEnabledToolsBuilder();
    }

    public static GitHubCopilotCloudAgentEnabledToolsBuilder builder(final GitHubCopilotCloudAgentEnabledTools from) {
        return new GitHubCopilotCloudAgentEnabledToolsBuilder()
                .codeql(from.codeql())
                .copilotCodeReview(from.copilotCodeReview())
                .secretScanning(from.secretScanning())
                .dependencyVulnerabilityChecks(from.dependencyVulnerabilityChecks());
    }

    public GitHubCopilotCloudAgentEnabledToolsBuilder codeql(final boolean codeql) {
        this.codeql = codeql;
        return this;
    }

    public GitHubCopilotCloudAgentEnabledToolsBuilder copilotCodeReview(final boolean copilotCodeReview) {
        this.copilotCodeReview = copilotCodeReview;
        return this;
    }

    public GitHubCopilotCloudAgentEnabledToolsBuilder secretScanning(final boolean secretScanning) {
        this.secretScanning = secretScanning;
        return this;
    }

    public GitHubCopilotCloudAgentEnabledToolsBuilder dependencyVulnerabilityChecks(final boolean dependencyVulnerabilityChecks) {
        this.dependencyVulnerabilityChecks = dependencyVulnerabilityChecks;
        return this;
    }

    public GitHubCopilotCloudAgentEnabledTools build() {
        return new GitHubCopilotCloudAgentEnabledTools(codeql, copilotCodeReview, secretScanning, dependencyVulnerabilityChecks);
    }
}
