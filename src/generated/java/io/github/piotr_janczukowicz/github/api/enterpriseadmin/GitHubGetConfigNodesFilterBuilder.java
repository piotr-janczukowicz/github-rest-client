package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetConfigNodesFilterBuilder {

    private String uuid;
    private String clusterRoles;

    private GitHubGetConfigNodesFilterBuilder() {}

    public static GitHubGetConfigNodesFilterBuilder builder() {
        return new GitHubGetConfigNodesFilterBuilder();
    }

    public static GitHubGetConfigNodesFilterBuilder builder(final GitHubGetConfigNodesFilter from) {
        return new GitHubGetConfigNodesFilterBuilder()
                .uuid(from.uuid())
                .clusterRoles(from.clusterRoles());
    }

    public GitHubGetConfigNodesFilterBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitHubGetConfigNodesFilterBuilder clusterRoles(final String clusterRoles) {
        this.clusterRoles = clusterRoles;
        return this;
    }

    public GitHubGetConfigNodesFilter build() {
        return new GitHubGetConfigNodesFilter(uuid, clusterRoles);
    }
}
