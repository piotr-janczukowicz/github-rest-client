package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubCreateHostedRunnerEnterpriseImageBuilder {

    private String id;
    private GitHubCreateHostedRunnerEnterpriseImageSource source;
    private OptionalNull<String> version;

    private GitHubCreateHostedRunnerEnterpriseImageBuilder() {}

    public static GitHubCreateHostedRunnerEnterpriseImageBuilder builder() {
        return new GitHubCreateHostedRunnerEnterpriseImageBuilder();
    }

    public static GitHubCreateHostedRunnerEnterpriseImageBuilder builder(final GitHubCreateHostedRunnerEnterpriseImage from) {
        return new GitHubCreateHostedRunnerEnterpriseImageBuilder()
                .id(from.id())
                .source(from.source())
                .version(from.version());
    }

    public GitHubCreateHostedRunnerEnterpriseImageBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubCreateHostedRunnerEnterpriseImageBuilder source(final GitHubCreateHostedRunnerEnterpriseImageSource source) {
        this.source = source;
        return this;
    }

    public GitHubCreateHostedRunnerEnterpriseImageBuilder version(final OptionalNull<String> version) {
        this.version = version;
        return this;
    }

    public GitHubCreateHostedRunnerEnterpriseImage build() {
        return new GitHubCreateHostedRunnerEnterpriseImage(id, source, version);
    }
}
