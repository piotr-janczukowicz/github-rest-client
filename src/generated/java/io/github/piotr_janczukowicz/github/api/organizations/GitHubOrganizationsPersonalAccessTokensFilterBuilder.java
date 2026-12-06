package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubOrganizationsPersonalAccessTokensFilterBuilder {

    private GitHubOrganizationPersonalAccessTokenSort sort;
    private GitHubDirection direction;
    private List<String> owner;
    private String repository;
    private String permission;
    private Instant lastUsedBefore;
    private Instant lastUsedAfter;
    private List<String> tokenId;

    private GitHubOrganizationsPersonalAccessTokensFilterBuilder() {}

    public static GitHubOrganizationsPersonalAccessTokensFilterBuilder builder() {
        return new GitHubOrganizationsPersonalAccessTokensFilterBuilder();
    }

    public static GitHubOrganizationsPersonalAccessTokensFilterBuilder builder(final GitHubOrganizationsPersonalAccessTokensFilter from) {
        return new GitHubOrganizationsPersonalAccessTokensFilterBuilder()
                .sort(from.sort())
                .direction(from.direction())
                .owner(from.owner())
                .repository(from.repository())
                .permission(from.permission())
                .lastUsedBefore(from.lastUsedBefore())
                .lastUsedAfter(from.lastUsedAfter())
                .tokenId(from.tokenId());
    }

    public GitHubOrganizationsPersonalAccessTokensFilterBuilder sort(final GitHubOrganizationPersonalAccessTokenSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubOrganizationsPersonalAccessTokensFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubOrganizationsPersonalAccessTokensFilterBuilder owner(final List<String> owner) {
        this.owner = owner;
        return this;
    }

    public GitHubOrganizationsPersonalAccessTokensFilterBuilder repository(final String repository) {
        this.repository = repository;
        return this;
    }

    public GitHubOrganizationsPersonalAccessTokensFilterBuilder permission(final String permission) {
        this.permission = permission;
        return this;
    }

    public GitHubOrganizationsPersonalAccessTokensFilterBuilder lastUsedBefore(final Instant lastUsedBefore) {
        this.lastUsedBefore = lastUsedBefore;
        return this;
    }

    public GitHubOrganizationsPersonalAccessTokensFilterBuilder lastUsedAfter(final Instant lastUsedAfter) {
        this.lastUsedAfter = lastUsedAfter;
        return this;
    }

    public GitHubOrganizationsPersonalAccessTokensFilterBuilder tokenId(final List<String> tokenId) {
        this.tokenId = tokenId;
        return this;
    }

    public GitHubOrganizationsPersonalAccessTokensFilter build() {
        return new GitHubOrganizationsPersonalAccessTokensFilter(sort, direction, owner, repository, permission, lastUsedBefore, lastUsedAfter, tokenId);
    }
}
