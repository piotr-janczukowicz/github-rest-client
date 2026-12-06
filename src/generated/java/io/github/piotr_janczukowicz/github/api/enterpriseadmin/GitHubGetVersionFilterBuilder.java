package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetVersionFilterBuilder {

    private String uuid;
    private String clusterRoles;

    private GitHubGetVersionFilterBuilder() {}

    public static GitHubGetVersionFilterBuilder builder() {
        return new GitHubGetVersionFilterBuilder();
    }

    public static GitHubGetVersionFilterBuilder builder(final GitHubGetVersionFilter from) {
        return new GitHubGetVersionFilterBuilder()
                .uuid(from.uuid())
                .clusterRoles(from.clusterRoles());
    }

    public GitHubGetVersionFilterBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitHubGetVersionFilterBuilder clusterRoles(final String clusterRoles) {
        this.clusterRoles = clusterRoles;
        return this;
    }

    public GitHubGetVersionFilter build() {
        return new GitHubGetVersionFilter(uuid, clusterRoles);
    }
}
