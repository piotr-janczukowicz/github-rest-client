package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRuleSuiteRuleSourceBuilder {

    private String type;
    private Long id;
    private String name;

    private GitHubRuleSuiteRuleSourceBuilder() {}

    public static GitHubRuleSuiteRuleSourceBuilder builder() {
        return new GitHubRuleSuiteRuleSourceBuilder();
    }

    public static GitHubRuleSuiteRuleSourceBuilder builder(final GitHubRuleSuiteRuleSource from) {
        return new GitHubRuleSuiteRuleSourceBuilder()
                .type(from.type())
                .id(from.id())
                .name(from.name());
    }

    public GitHubRuleSuiteRuleSourceBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubRuleSuiteRuleSourceBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubRuleSuiteRuleSourceBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubRuleSuiteRuleSource build() {
        return new GitHubRuleSuiteRuleSource(type, id, name);
    }
}
