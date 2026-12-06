package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubAppPermissions;
import java.util.List;

@Generated
public final class GitHubCreateInstallationAccessTokenPayloadBuilder {

    private List<String> repositories;
    private List<Long> repositoryIds;
    private GitHubAppPermissions permissions;

    private GitHubCreateInstallationAccessTokenPayloadBuilder() {}

    public static GitHubCreateInstallationAccessTokenPayloadBuilder builder() {
        return new GitHubCreateInstallationAccessTokenPayloadBuilder();
    }

    public static GitHubCreateInstallationAccessTokenPayloadBuilder builder(final GitHubCreateInstallationAccessTokenPayload from) {
        return new GitHubCreateInstallationAccessTokenPayloadBuilder()
                .repositories(from.repositories())
                .repositoryIds(from.repositoryIds())
                .permissions(from.permissions());
    }

    public GitHubCreateInstallationAccessTokenPayloadBuilder repositories(final List<String> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubCreateInstallationAccessTokenPayloadBuilder repositoryIds(final List<Long> repositoryIds) {
        this.repositoryIds = repositoryIds;
        return this;
    }

    public GitHubCreateInstallationAccessTokenPayloadBuilder permissions(final GitHubAppPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubCreateInstallationAccessTokenPayload build() {
        return new GitHubCreateInstallationAccessTokenPayload(repositories, repositoryIds, permissions);
    }
}
