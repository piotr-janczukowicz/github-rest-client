package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepository;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubAuthenticationTokenBuilder {

    private String token;
    private Instant expiresAt;
    private Map<String, Object> permissions;
    private List<GitHubRepository> repositories;
    private String singleFile;
    private GitHubAuthenticationTokenRepositorySelection repositorySelection;

    private GitHubAuthenticationTokenBuilder() {}

    public static GitHubAuthenticationTokenBuilder builder() {
        return new GitHubAuthenticationTokenBuilder();
    }

    public static GitHubAuthenticationTokenBuilder builder(final GitHubAuthenticationToken from) {
        return new GitHubAuthenticationTokenBuilder()
                .token(from.token())
                .expiresAt(from.expiresAt())
                .permissions(from.permissions())
                .repositories(from.repositories())
                .singleFile(from.singleFile())
                .repositorySelection(from.repositorySelection());
    }

    public GitHubAuthenticationTokenBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitHubAuthenticationTokenBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubAuthenticationTokenBuilder permissions(final Map<String, Object> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubAuthenticationTokenBuilder repositories(final List<GitHubRepository> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubAuthenticationTokenBuilder singleFile(final String singleFile) {
        this.singleFile = singleFile;
        return this;
    }

    public GitHubAuthenticationTokenBuilder repositorySelection(final GitHubAuthenticationTokenRepositorySelection repositorySelection) {
        this.repositorySelection = repositorySelection;
        return this;
    }

    public GitHubAuthenticationToken build() {
        return new GitHubAuthenticationToken(token, expiresAt, permissions, repositories, singleFile, repositorySelection);
    }
}
