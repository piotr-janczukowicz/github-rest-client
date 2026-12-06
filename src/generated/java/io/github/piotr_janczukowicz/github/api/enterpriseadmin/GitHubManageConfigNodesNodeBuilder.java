package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubManageConfigNodesNodeBuilder {

    private String hostname;
    private String uuid;
    private Boolean replica;
    private List<GitHubManageClusterRole> clusterRoles;

    private GitHubManageConfigNodesNodeBuilder() {}

    public static GitHubManageConfigNodesNodeBuilder builder() {
        return new GitHubManageConfigNodesNodeBuilder();
    }

    public static GitHubManageConfigNodesNodeBuilder builder(final GitHubManageConfigNodesNode from) {
        return new GitHubManageConfigNodesNodeBuilder()
                .hostname(from.hostname())
                .uuid(from.uuid())
                .replica(from.replica())
                .clusterRoles(from.clusterRoles());
    }

    public GitHubManageConfigNodesNodeBuilder hostname(final String hostname) {
        this.hostname = hostname;
        return this;
    }

    public GitHubManageConfigNodesNodeBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitHubManageConfigNodesNodeBuilder replica(final Boolean replica) {
        this.replica = replica;
        return this;
    }

    public GitHubManageConfigNodesNodeBuilder clusterRoles(final List<GitHubManageClusterRole> clusterRoles) {
        this.clusterRoles = clusterRoles;
        return this;
    }

    public GitHubManageConfigNodesNode build() {
        return new GitHubManageConfigNodesNode(hostname, uuid, replica, clusterRoles);
    }
}
