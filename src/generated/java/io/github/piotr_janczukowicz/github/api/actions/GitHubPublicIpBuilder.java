package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPublicIpBuilder {

    private Boolean enabled;
    private String prefix;
    private Integer length;

    private GitHubPublicIpBuilder() {}

    public static GitHubPublicIpBuilder builder() {
        return new GitHubPublicIpBuilder();
    }

    public static GitHubPublicIpBuilder builder(final GitHubPublicIp from) {
        return new GitHubPublicIpBuilder()
                .enabled(from.enabled())
                .prefix(from.prefix())
                .length(from.length());
    }

    public GitHubPublicIpBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubPublicIpBuilder prefix(final String prefix) {
        this.prefix = prefix;
        return this;
    }

    public GitHubPublicIpBuilder length(final Integer length) {
        this.length = length;
        return this;
    }

    public GitHubPublicIp build() {
        return new GitHubPublicIp(enabled, prefix, length);
    }
}
