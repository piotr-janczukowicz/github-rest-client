package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPushRuleBypassRequestOrganizationBuilder {

    private Long id;
    private String name;

    private GitHubPushRuleBypassRequestOrganizationBuilder() {}

    public static GitHubPushRuleBypassRequestOrganizationBuilder builder() {
        return new GitHubPushRuleBypassRequestOrganizationBuilder();
    }

    public static GitHubPushRuleBypassRequestOrganizationBuilder builder(final GitHubPushRuleBypassRequestOrganization from) {
        return new GitHubPushRuleBypassRequestOrganizationBuilder()
                .id(from.id())
                .name(from.name());
    }

    public GitHubPushRuleBypassRequestOrganizationBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubPushRuleBypassRequestOrganizationBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubPushRuleBypassRequestOrganization build() {
        return new GitHubPushRuleBypassRequestOrganization(id, name);
    }
}
