package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRuleSuiteCheckAppBuilder {

    private Long id;
    private String slug;
    private String name;

    private GitHubRuleSuiteCheckAppBuilder() {}

    public static GitHubRuleSuiteCheckAppBuilder builder() {
        return new GitHubRuleSuiteCheckAppBuilder();
    }

    public static GitHubRuleSuiteCheckAppBuilder builder(final GitHubRuleSuiteCheckApp from) {
        return new GitHubRuleSuiteCheckAppBuilder()
                .id(from.id())
                .slug(from.slug())
                .name(from.name());
    }

    public GitHubRuleSuiteCheckAppBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubRuleSuiteCheckAppBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubRuleSuiteCheckAppBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubRuleSuiteCheckApp build() {
        return new GitHubRuleSuiteCheckApp(id, slug, name);
    }
}
