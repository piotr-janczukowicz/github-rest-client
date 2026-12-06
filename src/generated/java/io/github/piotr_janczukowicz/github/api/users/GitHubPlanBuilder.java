package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPlanBuilder {

    private int collaborators;
    private String name;
    private int space;
    private int privateRepos;

    private GitHubPlanBuilder() {}

    public static GitHubPlanBuilder builder() {
        return new GitHubPlanBuilder();
    }

    public static GitHubPlanBuilder builder(final GitHubPlan from) {
        return new GitHubPlanBuilder()
                .collaborators(from.collaborators())
                .name(from.name())
                .space(from.space())
                .privateRepos(from.privateRepos());
    }

    public GitHubPlanBuilder collaborators(final int collaborators) {
        this.collaborators = collaborators;
        return this;
    }

    public GitHubPlanBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubPlanBuilder space(final int space) {
        this.space = space;
        return this;
    }

    public GitHubPlanBuilder privateRepos(final int privateRepos) {
        this.privateRepos = privateRepos;
        return this;
    }

    public GitHubPlan build() {
        return new GitHubPlan(collaborators, name, space, privateRepos);
    }
}
