package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsHostedRunnerCuratedImageBuilder {

    private String id;
    private String platform;
    private int sizeGb;
    private String displayName;
    private GitHubHostedRunnerImageSource source;

    private GitHubActionsHostedRunnerCuratedImageBuilder() {}

    public static GitHubActionsHostedRunnerCuratedImageBuilder builder() {
        return new GitHubActionsHostedRunnerCuratedImageBuilder();
    }

    public static GitHubActionsHostedRunnerCuratedImageBuilder builder(final GitHubActionsHostedRunnerCuratedImage from) {
        return new GitHubActionsHostedRunnerCuratedImageBuilder()
                .id(from.id())
                .platform(from.platform())
                .sizeGb(from.sizeGb())
                .displayName(from.displayName())
                .source(from.source());
    }

    public GitHubActionsHostedRunnerCuratedImageBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubActionsHostedRunnerCuratedImageBuilder platform(final String platform) {
        this.platform = platform;
        return this;
    }

    public GitHubActionsHostedRunnerCuratedImageBuilder sizeGb(final int sizeGb) {
        this.sizeGb = sizeGb;
        return this;
    }

    public GitHubActionsHostedRunnerCuratedImageBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubActionsHostedRunnerCuratedImageBuilder source(final GitHubHostedRunnerImageSource source) {
        this.source = source;
        return this;
    }

    public GitHubActionsHostedRunnerCuratedImage build() {
        return new GitHubActionsHostedRunnerCuratedImage(id, platform, sizeGb, displayName, source);
    }
}
