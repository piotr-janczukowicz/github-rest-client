package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageClusterStatusNodeServiceBuilder {

    private GitHubManageClusterStatusIndicator status;
    private String name;
    private String details;

    private GitHubManageClusterStatusNodeServiceBuilder() {}

    public static GitHubManageClusterStatusNodeServiceBuilder builder() {
        return new GitHubManageClusterStatusNodeServiceBuilder();
    }

    public static GitHubManageClusterStatusNodeServiceBuilder builder(final GitHubManageClusterStatusNodeService from) {
        return new GitHubManageClusterStatusNodeServiceBuilder()
                .status(from.status())
                .name(from.name())
                .details(from.details());
    }

    public GitHubManageClusterStatusNodeServiceBuilder status(final GitHubManageClusterStatusIndicator status) {
        this.status = status;
        return this;
    }

    public GitHubManageClusterStatusNodeServiceBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubManageClusterStatusNodeServiceBuilder details(final String details) {
        this.details = details;
        return this;
    }

    public GitHubManageClusterStatusNodeService build() {
        return new GitHubManageClusterStatusNodeService(status, name, details);
    }
}
