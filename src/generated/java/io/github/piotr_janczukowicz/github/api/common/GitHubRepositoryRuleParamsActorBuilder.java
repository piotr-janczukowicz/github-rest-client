package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleParamsActorBuilder {

    private long id;
    private GitHubRepositoryRuleParamsActorType type;

    private GitHubRepositoryRuleParamsActorBuilder() {}

    public static GitHubRepositoryRuleParamsActorBuilder builder() {
        return new GitHubRepositoryRuleParamsActorBuilder();
    }

    public static GitHubRepositoryRuleParamsActorBuilder builder(final GitHubRepositoryRuleParamsActor from) {
        return new GitHubRepositoryRuleParamsActorBuilder()
                .id(from.id())
                .type(from.type());
    }

    public GitHubRepositoryRuleParamsActorBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubRepositoryRuleParamsActorBuilder type(final GitHubRepositoryRuleParamsActorType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleParamsActor build() {
        return new GitHubRepositoryRuleParamsActor(id, type);
    }
}
