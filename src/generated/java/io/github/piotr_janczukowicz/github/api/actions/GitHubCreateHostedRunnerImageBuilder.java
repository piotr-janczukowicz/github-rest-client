package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubCreateHostedRunnerImageBuilder {

    private String id;
    private GitHubHostedRunnerImageSource source;
    private OptionalNull<String> version;

    private GitHubCreateHostedRunnerImageBuilder() {}

    public static GitHubCreateHostedRunnerImageBuilder builder() {
        return new GitHubCreateHostedRunnerImageBuilder();
    }

    public static GitHubCreateHostedRunnerImageBuilder builder(final GitHubCreateHostedRunnerImage from) {
        return new GitHubCreateHostedRunnerImageBuilder()
                .id(from.id())
                .source(from.source())
                .version(from.version());
    }

    public GitHubCreateHostedRunnerImageBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubCreateHostedRunnerImageBuilder source(final GitHubHostedRunnerImageSource source) {
        this.source = source;
        return this;
    }

    public GitHubCreateHostedRunnerImageBuilder version(final OptionalNull<String> version) {
        this.version = version;
        return this;
    }

    public GitHubCreateHostedRunnerImage build() {
        return new GitHubCreateHostedRunnerImage(id, source, version);
    }
}
