package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLdapMappingUserPlanBuilder {

    private int collaborators;
    private String name;
    private int space;
    private int privateRepos;

    private GitHubLdapMappingUserPlanBuilder() {}

    public static GitHubLdapMappingUserPlanBuilder builder() {
        return new GitHubLdapMappingUserPlanBuilder();
    }

    public static GitHubLdapMappingUserPlanBuilder builder(final GitHubLdapMappingUserPlan from) {
        return new GitHubLdapMappingUserPlanBuilder()
                .collaborators(from.collaborators())
                .name(from.name())
                .space(from.space())
                .privateRepos(from.privateRepos());
    }

    public GitHubLdapMappingUserPlanBuilder collaborators(final int collaborators) {
        this.collaborators = collaborators;
        return this;
    }

    public GitHubLdapMappingUserPlanBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubLdapMappingUserPlanBuilder space(final int space) {
        this.space = space;
        return this;
    }

    public GitHubLdapMappingUserPlanBuilder privateRepos(final int privateRepos) {
        this.privateRepos = privateRepos;
        return this;
    }

    public GitHubLdapMappingUserPlan build() {
        return new GitHubLdapMappingUserPlan(collaborators, name, space, privateRepos);
    }
}
