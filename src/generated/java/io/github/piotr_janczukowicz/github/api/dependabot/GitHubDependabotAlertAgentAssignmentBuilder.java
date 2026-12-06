package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDependabotAlertAgentAssignmentBuilder {

    private String customInstructions;
    private String customAgent;
    private String model;

    private GitHubDependabotAlertAgentAssignmentBuilder() {}

    public static GitHubDependabotAlertAgentAssignmentBuilder builder() {
        return new GitHubDependabotAlertAgentAssignmentBuilder();
    }

    public static GitHubDependabotAlertAgentAssignmentBuilder builder(final GitHubDependabotAlertAgentAssignment from) {
        return new GitHubDependabotAlertAgentAssignmentBuilder()
                .customInstructions(from.customInstructions())
                .customAgent(from.customAgent())
                .model(from.model());
    }

    public GitHubDependabotAlertAgentAssignmentBuilder customInstructions(final String customInstructions) {
        this.customInstructions = customInstructions;
        return this;
    }

    public GitHubDependabotAlertAgentAssignmentBuilder customAgent(final String customAgent) {
        this.customAgent = customAgent;
        return this;
    }

    public GitHubDependabotAlertAgentAssignmentBuilder model(final String model) {
        this.model = model;
        return this;
    }

    public GitHubDependabotAlertAgentAssignment build() {
        return new GitHubDependabotAlertAgentAssignment(customInstructions, customAgent, model);
    }
}
