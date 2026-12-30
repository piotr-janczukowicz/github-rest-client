package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAutomationConfigurationBuilder {

    private boolean automationsEnabled;
    private boolean canManageAutomations;
    private boolean allowReadAccessTriggers;
    private boolean requireTriggerScopedWrites;

    private GitHubAutomationConfigurationBuilder() {}

    public static GitHubAutomationConfigurationBuilder builder() {
        return new GitHubAutomationConfigurationBuilder();
    }

    public static GitHubAutomationConfigurationBuilder builder(final GitHubAutomationConfiguration from) {
        return new GitHubAutomationConfigurationBuilder()
                .automationsEnabled(from.automationsEnabled())
                .canManageAutomations(from.canManageAutomations())
                .allowReadAccessTriggers(from.allowReadAccessTriggers())
                .requireTriggerScopedWrites(from.requireTriggerScopedWrites());
    }

    public GitHubAutomationConfigurationBuilder automationsEnabled(final boolean automationsEnabled) {
        this.automationsEnabled = automationsEnabled;
        return this;
    }

    public GitHubAutomationConfigurationBuilder canManageAutomations(final boolean canManageAutomations) {
        this.canManageAutomations = canManageAutomations;
        return this;
    }

    public GitHubAutomationConfigurationBuilder allowReadAccessTriggers(final boolean allowReadAccessTriggers) {
        this.allowReadAccessTriggers = allowReadAccessTriggers;
        return this;
    }

    public GitHubAutomationConfigurationBuilder requireTriggerScopedWrites(final boolean requireTriggerScopedWrites) {
        this.requireTriggerScopedWrites = requireTriggerScopedWrites;
        return this;
    }

    public GitHubAutomationConfiguration build() {
        return new GitHubAutomationConfiguration(automationsEnabled, canManageAutomations, allowReadAccessTriggers, requireTriggerScopedWrites);
    }
}
