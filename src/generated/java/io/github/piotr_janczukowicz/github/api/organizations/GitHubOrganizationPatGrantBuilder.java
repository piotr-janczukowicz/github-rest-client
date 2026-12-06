package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubOrganizationPatGrantBuilder {

    private long id;
    private GitHubSimpleUser owner;
    private GitHubOrganizationPatRepositorySelection repositorySelection;
    private String repositoriesUrl;
    private GitHubOrganizationPatPermissions permissions;
    private Instant accessGrantedAt;
    private long tokenId;
    private String tokenName;
    private boolean tokenExpired;
    private Instant tokenExpiresAt;
    private Instant tokenLastUsedAt;

    private GitHubOrganizationPatGrantBuilder() {}

    public static GitHubOrganizationPatGrantBuilder builder() {
        return new GitHubOrganizationPatGrantBuilder();
    }

    public static GitHubOrganizationPatGrantBuilder builder(final GitHubOrganizationPatGrant from) {
        return new GitHubOrganizationPatGrantBuilder()
                .id(from.id())
                .owner(from.owner())
                .repositorySelection(from.repositorySelection())
                .repositoriesUrl(from.repositoriesUrl())
                .permissions(from.permissions())
                .accessGrantedAt(from.accessGrantedAt())
                .tokenId(from.tokenId())
                .tokenName(from.tokenName())
                .tokenExpired(from.tokenExpired())
                .tokenExpiresAt(from.tokenExpiresAt())
                .tokenLastUsedAt(from.tokenLastUsedAt());
    }

    public GitHubOrganizationPatGrantBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubOrganizationPatGrantBuilder owner(final GitHubSimpleUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubOrganizationPatGrantBuilder repositorySelection(final GitHubOrganizationPatRepositorySelection repositorySelection) {
        this.repositorySelection = repositorySelection;
        return this;
    }

    public GitHubOrganizationPatGrantBuilder repositoriesUrl(final String repositoriesUrl) {
        this.repositoriesUrl = repositoriesUrl;
        return this;
    }

    public GitHubOrganizationPatGrantBuilder permissions(final GitHubOrganizationPatPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubOrganizationPatGrantBuilder accessGrantedAt(final Instant accessGrantedAt) {
        this.accessGrantedAt = accessGrantedAt;
        return this;
    }

    public GitHubOrganizationPatGrantBuilder tokenId(final long tokenId) {
        this.tokenId = tokenId;
        return this;
    }

    public GitHubOrganizationPatGrantBuilder tokenName(final String tokenName) {
        this.tokenName = tokenName;
        return this;
    }

    public GitHubOrganizationPatGrantBuilder tokenExpired(final boolean tokenExpired) {
        this.tokenExpired = tokenExpired;
        return this;
    }

    public GitHubOrganizationPatGrantBuilder tokenExpiresAt(final Instant tokenExpiresAt) {
        this.tokenExpiresAt = tokenExpiresAt;
        return this;
    }

    public GitHubOrganizationPatGrantBuilder tokenLastUsedAt(final Instant tokenLastUsedAt) {
        this.tokenLastUsedAt = tokenLastUsedAt;
        return this;
    }

    public GitHubOrganizationPatGrant build() {
        return new GitHubOrganizationPatGrant(id, owner, repositorySelection, repositoriesUrl, permissions, accessGrantedAt, tokenId, tokenName, tokenExpired, tokenExpiresAt, tokenLastUsedAt);
    }
}
