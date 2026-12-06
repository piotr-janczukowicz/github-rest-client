package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPushRuleBypassRequestRepositoryBuilder {

    private Long id;
    private String name;
    private String fullName;

    private GitHubPushRuleBypassRequestRepositoryBuilder() {}

    public static GitHubPushRuleBypassRequestRepositoryBuilder builder() {
        return new GitHubPushRuleBypassRequestRepositoryBuilder();
    }

    public static GitHubPushRuleBypassRequestRepositoryBuilder builder(final GitHubPushRuleBypassRequestRepository from) {
        return new GitHubPushRuleBypassRequestRepositoryBuilder()
                .id(from.id())
                .name(from.name())
                .fullName(from.fullName());
    }

    public GitHubPushRuleBypassRequestRepositoryBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubPushRuleBypassRequestRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubPushRuleBypassRequestRepositoryBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubPushRuleBypassRequestRepository build() {
        return new GitHubPushRuleBypassRequestRepository(id, name, fullName);
    }
}
