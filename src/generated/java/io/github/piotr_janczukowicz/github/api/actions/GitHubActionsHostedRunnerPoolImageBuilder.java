package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsHostedRunnerPoolImageBuilder {

    private String id;
    private int sizeGb;
    private String displayName;
    private GitHubHostedRunnerImageSource source;
    private String version;

    private GitHubActionsHostedRunnerPoolImageBuilder() {}

    public static GitHubActionsHostedRunnerPoolImageBuilder builder() {
        return new GitHubActionsHostedRunnerPoolImageBuilder();
    }

    public static GitHubActionsHostedRunnerPoolImageBuilder builder(final GitHubActionsHostedRunnerPoolImage from) {
        return new GitHubActionsHostedRunnerPoolImageBuilder()
                .id(from.id())
                .sizeGb(from.sizeGb())
                .displayName(from.displayName())
                .source(from.source())
                .version(from.version());
    }

    public GitHubActionsHostedRunnerPoolImageBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubActionsHostedRunnerPoolImageBuilder sizeGb(final int sizeGb) {
        this.sizeGb = sizeGb;
        return this;
    }

    public GitHubActionsHostedRunnerPoolImageBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubActionsHostedRunnerPoolImageBuilder source(final GitHubHostedRunnerImageSource source) {
        this.source = source;
        return this;
    }

    public GitHubActionsHostedRunnerPoolImageBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubActionsHostedRunnerPoolImage build() {
        return new GitHubActionsHostedRunnerPoolImage(id, sizeGb, displayName, source, version);
    }
}
