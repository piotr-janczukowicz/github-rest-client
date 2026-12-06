package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRulesetVersionActorBuilder {

    private Long id;
    private String type;

    private GitHubRulesetVersionActorBuilder() {}

    public static GitHubRulesetVersionActorBuilder builder() {
        return new GitHubRulesetVersionActorBuilder();
    }

    public static GitHubRulesetVersionActorBuilder builder(final GitHubRulesetVersionActor from) {
        return new GitHubRulesetVersionActorBuilder()
                .id(from.id())
                .type(from.type());
    }

    public GitHubRulesetVersionActorBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubRulesetVersionActorBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubRulesetVersionActor build() {
        return new GitHubRulesetVersionActor(id, type);
    }
}
