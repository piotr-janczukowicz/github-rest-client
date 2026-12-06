package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAutomatedSecurityFixesStatusBuilder {

    private boolean enabled;
    private boolean paused;

    private GitHubAutomatedSecurityFixesStatusBuilder() {}

    public static GitHubAutomatedSecurityFixesStatusBuilder builder() {
        return new GitHubAutomatedSecurityFixesStatusBuilder();
    }

    public static GitHubAutomatedSecurityFixesStatusBuilder builder(final GitHubAutomatedSecurityFixesStatus from) {
        return new GitHubAutomatedSecurityFixesStatusBuilder()
                .enabled(from.enabled())
                .paused(from.paused());
    }

    public GitHubAutomatedSecurityFixesStatusBuilder enabled(final boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubAutomatedSecurityFixesStatusBuilder paused(final boolean paused) {
        this.paused = paused;
        return this;
    }

    public GitHubAutomatedSecurityFixesStatus build() {
        return new GitHubAutomatedSecurityFixesStatus(enabled, paused);
    }
}
