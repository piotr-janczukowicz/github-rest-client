package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPlanningStatusBuilder {

    private long id;
    private String name;
    private String category;

    private GitHubPlanningStatusBuilder() {}

    public static GitHubPlanningStatusBuilder builder() {
        return new GitHubPlanningStatusBuilder();
    }

    public static GitHubPlanningStatusBuilder builder(final GitHubPlanningStatus from) {
        return new GitHubPlanningStatusBuilder()
                .id(from.id())
                .name(from.name())
                .category(from.category());
    }

    public GitHubPlanningStatusBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubPlanningStatusBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubPlanningStatusBuilder category(final String category) {
        this.category = category;
        return this;
    }

    public GitHubPlanningStatus build() {
        return new GitHubPlanningStatus(id, name, category);
    }
}
