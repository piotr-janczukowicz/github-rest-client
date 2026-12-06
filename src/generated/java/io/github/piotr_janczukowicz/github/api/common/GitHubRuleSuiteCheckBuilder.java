package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRuleSuiteCheckBuilder {

    private Long id;
    private String context;
    private String state;
    private String type;
    private GitHubRuleSuiteCheckApp app;

    private GitHubRuleSuiteCheckBuilder() {}

    public static GitHubRuleSuiteCheckBuilder builder() {
        return new GitHubRuleSuiteCheckBuilder();
    }

    public static GitHubRuleSuiteCheckBuilder builder(final GitHubRuleSuiteCheck from) {
        return new GitHubRuleSuiteCheckBuilder()
                .id(from.id())
                .context(from.context())
                .state(from.state())
                .type(from.type())
                .app(from.app());
    }

    public GitHubRuleSuiteCheckBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubRuleSuiteCheckBuilder context(final String context) {
        this.context = context;
        return this;
    }

    public GitHubRuleSuiteCheckBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubRuleSuiteCheckBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubRuleSuiteCheckBuilder app(final GitHubRuleSuiteCheckApp app) {
        this.app = app;
        return this;
    }

    public GitHubRuleSuiteCheck build() {
        return new GitHubRuleSuiteCheck(id, context, state, type, app);
    }
}
