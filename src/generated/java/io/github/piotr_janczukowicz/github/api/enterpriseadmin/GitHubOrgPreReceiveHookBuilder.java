package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrgPreReceiveHookBuilder {

    private Long id;
    private String name;
    private String enforcement;
    private String configurationUrl;
    private Boolean allowDownstreamConfiguration;

    private GitHubOrgPreReceiveHookBuilder() {}

    public static GitHubOrgPreReceiveHookBuilder builder() {
        return new GitHubOrgPreReceiveHookBuilder();
    }

    public static GitHubOrgPreReceiveHookBuilder builder(final GitHubOrgPreReceiveHook from) {
        return new GitHubOrgPreReceiveHookBuilder()
                .id(from.id())
                .name(from.name())
                .enforcement(from.enforcement())
                .configurationUrl(from.configurationUrl())
                .allowDownstreamConfiguration(from.allowDownstreamConfiguration());
    }

    public GitHubOrgPreReceiveHookBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubOrgPreReceiveHookBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubOrgPreReceiveHookBuilder enforcement(final String enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubOrgPreReceiveHookBuilder configurationUrl(final String configurationUrl) {
        this.configurationUrl = configurationUrl;
        return this;
    }

    public GitHubOrgPreReceiveHookBuilder allowDownstreamConfiguration(final Boolean allowDownstreamConfiguration) {
        this.allowDownstreamConfiguration = allowDownstreamConfiguration;
        return this;
    }

    public GitHubOrgPreReceiveHook build() {
        return new GitHubOrgPreReceiveHook(id, name, enforcement, configurationUrl, allowDownstreamConfiguration);
    }
}
