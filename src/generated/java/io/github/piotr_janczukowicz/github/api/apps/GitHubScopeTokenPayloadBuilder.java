package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubAppPermissions;
import java.util.List;

@Generated
public final class GitHubScopeTokenPayloadBuilder {

    private String accessToken;
    private String target;
    private Long targetId;
    private List<String> repositories;
    private List<Long> repositoryIds;
    private GitHubAppPermissions permissions;

    private GitHubScopeTokenPayloadBuilder() {}

    public static GitHubScopeTokenPayloadBuilder builder() {
        return new GitHubScopeTokenPayloadBuilder();
    }

    public static GitHubScopeTokenPayloadBuilder builder(final GitHubScopeTokenPayload from) {
        return new GitHubScopeTokenPayloadBuilder()
                .accessToken(from.accessToken())
                .target(from.target())
                .targetId(from.targetId())
                .repositories(from.repositories())
                .repositoryIds(from.repositoryIds())
                .permissions(from.permissions());
    }

    public GitHubScopeTokenPayloadBuilder accessToken(final String accessToken) {
        this.accessToken = accessToken;
        return this;
    }

    public GitHubScopeTokenPayloadBuilder target(final String target) {
        this.target = target;
        return this;
    }

    public GitHubScopeTokenPayloadBuilder targetId(final Long targetId) {
        this.targetId = targetId;
        return this;
    }

    public GitHubScopeTokenPayloadBuilder repositories(final List<String> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubScopeTokenPayloadBuilder repositoryIds(final List<Long> repositoryIds) {
        this.repositoryIds = repositoryIds;
        return this;
    }

    public GitHubScopeTokenPayloadBuilder permissions(final GitHubAppPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubScopeTokenPayload build() {
        return new GitHubScopeTokenPayload(accessToken, target, targetId, repositories, repositoryIds, permissions);
    }
}
