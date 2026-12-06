package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetReplicationStatusFilterBuilder {

    private String uuid;
    private String clusterRoles;

    private GitHubGetReplicationStatusFilterBuilder() {}

    public static GitHubGetReplicationStatusFilterBuilder builder() {
        return new GitHubGetReplicationStatusFilterBuilder();
    }

    public static GitHubGetReplicationStatusFilterBuilder builder(final GitHubGetReplicationStatusFilter from) {
        return new GitHubGetReplicationStatusFilterBuilder()
                .uuid(from.uuid())
                .clusterRoles(from.clusterRoles());
    }

    public GitHubGetReplicationStatusFilterBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitHubGetReplicationStatusFilterBuilder clusterRoles(final String clusterRoles) {
        this.clusterRoles = clusterRoles;
        return this;
    }

    public GitHubGetReplicationStatusFilter build() {
        return new GitHubGetReplicationStatusFilter(uuid, clusterRoles);
    }
}
