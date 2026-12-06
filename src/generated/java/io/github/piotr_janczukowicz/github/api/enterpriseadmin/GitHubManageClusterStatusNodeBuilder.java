package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubManageClusterStatusNodeBuilder {

    private String hostname;
    private GitHubManageClusterStatusIndicator status;
    private List<GitHubManageClusterStatusNodeService> services;

    private GitHubManageClusterStatusNodeBuilder() {}

    public static GitHubManageClusterStatusNodeBuilder builder() {
        return new GitHubManageClusterStatusNodeBuilder();
    }

    public static GitHubManageClusterStatusNodeBuilder builder(final GitHubManageClusterStatusNode from) {
        return new GitHubManageClusterStatusNodeBuilder()
                .hostname(from.hostname())
                .status(from.status())
                .services(from.services());
    }

    public GitHubManageClusterStatusNodeBuilder hostname(final String hostname) {
        this.hostname = hostname;
        return this;
    }

    public GitHubManageClusterStatusNodeBuilder status(final GitHubManageClusterStatusIndicator status) {
        this.status = status;
        return this;
    }

    public GitHubManageClusterStatusNodeBuilder services(final List<GitHubManageClusterStatusNodeService> services) {
        this.services = services;
        return this;
    }

    public GitHubManageClusterStatusNode build() {
        return new GitHubManageClusterStatusNode(hostname, status, services);
    }
}
