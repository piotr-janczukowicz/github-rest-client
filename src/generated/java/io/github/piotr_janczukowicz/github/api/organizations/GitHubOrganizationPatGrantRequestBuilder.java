package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubOrganizationPatGrantRequestBuilder {

    private long id;
    private String reason;
    private GitHubSimpleUser owner;
    private GitHubOrganizationPatRepositorySelection repositorySelection;
    private String repositoriesUrl;
    private GitHubOrganizationPatPermissions permissions;
    private Instant createdAt;
    private long tokenId;
    private String tokenName;
    private boolean tokenExpired;
    private Instant tokenExpiresAt;
    private Instant tokenLastUsedAt;

    private GitHubOrganizationPatGrantRequestBuilder() {}

    public static GitHubOrganizationPatGrantRequestBuilder builder() {
        return new GitHubOrganizationPatGrantRequestBuilder();
    }

    public static GitHubOrganizationPatGrantRequestBuilder builder(final GitHubOrganizationPatGrantRequest from) {
        return new GitHubOrganizationPatGrantRequestBuilder()
                .id(from.id())
                .reason(from.reason())
                .owner(from.owner())
                .repositorySelection(from.repositorySelection())
                .repositoriesUrl(from.repositoriesUrl())
                .permissions(from.permissions())
                .createdAt(from.createdAt())
                .tokenId(from.tokenId())
                .tokenName(from.tokenName())
                .tokenExpired(from.tokenExpired())
                .tokenExpiresAt(from.tokenExpiresAt())
                .tokenLastUsedAt(from.tokenLastUsedAt());
    }

    public GitHubOrganizationPatGrantRequestBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubOrganizationPatGrantRequestBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitHubOrganizationPatGrantRequestBuilder owner(final GitHubSimpleUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubOrganizationPatGrantRequestBuilder repositorySelection(final GitHubOrganizationPatRepositorySelection repositorySelection) {
        this.repositorySelection = repositorySelection;
        return this;
    }

    public GitHubOrganizationPatGrantRequestBuilder repositoriesUrl(final String repositoriesUrl) {
        this.repositoriesUrl = repositoriesUrl;
        return this;
    }

    public GitHubOrganizationPatGrantRequestBuilder permissions(final GitHubOrganizationPatPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubOrganizationPatGrantRequestBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubOrganizationPatGrantRequestBuilder tokenId(final long tokenId) {
        this.tokenId = tokenId;
        return this;
    }

    public GitHubOrganizationPatGrantRequestBuilder tokenName(final String tokenName) {
        this.tokenName = tokenName;
        return this;
    }

    public GitHubOrganizationPatGrantRequestBuilder tokenExpired(final boolean tokenExpired) {
        this.tokenExpired = tokenExpired;
        return this;
    }

    public GitHubOrganizationPatGrantRequestBuilder tokenExpiresAt(final Instant tokenExpiresAt) {
        this.tokenExpiresAt = tokenExpiresAt;
        return this;
    }

    public GitHubOrganizationPatGrantRequestBuilder tokenLastUsedAt(final Instant tokenLastUsedAt) {
        this.tokenLastUsedAt = tokenLastUsedAt;
        return this;
    }

    public GitHubOrganizationPatGrantRequest build() {
        return new GitHubOrganizationPatGrantRequest(id, reason, owner, repositorySelection, repositoriesUrl, permissions, createdAt, tokenId, tokenName, tokenExpired, tokenExpiresAt, tokenLastUsedAt);
    }
}
