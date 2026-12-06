package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubEnterpriseTeamBuilder {

    private long id;
    private String name;
    private String description;
    private String slug;
    private String url;
    private String syncToOrganizations;
    private String organizationSelectionType;
    private String groupId;
    private String groupName;
    private String htmlUrl;
    private String membersUrl;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubEnterpriseTeamNotificationSetting notificationSetting;

    private GitHubEnterpriseTeamBuilder() {}

    public static GitHubEnterpriseTeamBuilder builder() {
        return new GitHubEnterpriseTeamBuilder();
    }

    public static GitHubEnterpriseTeamBuilder builder(final GitHubEnterpriseTeam from) {
        return new GitHubEnterpriseTeamBuilder()
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .slug(from.slug())
                .url(from.url())
                .syncToOrganizations(from.syncToOrganizations())
                .organizationSelectionType(from.organizationSelectionType())
                .groupId(from.groupId())
                .groupName(from.groupName())
                .htmlUrl(from.htmlUrl())
                .membersUrl(from.membersUrl())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .notificationSetting(from.notificationSetting());
    }

    public GitHubEnterpriseTeamBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubEnterpriseTeamBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubEnterpriseTeamBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubEnterpriseTeamBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubEnterpriseTeamBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubEnterpriseTeamBuilder syncToOrganizations(final String syncToOrganizations) {
        this.syncToOrganizations = syncToOrganizations;
        return this;
    }

    public GitHubEnterpriseTeamBuilder organizationSelectionType(final String organizationSelectionType) {
        this.organizationSelectionType = organizationSelectionType;
        return this;
    }

    public GitHubEnterpriseTeamBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitHubEnterpriseTeamBuilder groupName(final String groupName) {
        this.groupName = groupName;
        return this;
    }

    public GitHubEnterpriseTeamBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubEnterpriseTeamBuilder membersUrl(final String membersUrl) {
        this.membersUrl = membersUrl;
        return this;
    }

    public GitHubEnterpriseTeamBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubEnterpriseTeamBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubEnterpriseTeamBuilder notificationSetting(final GitHubEnterpriseTeamNotificationSetting notificationSetting) {
        this.notificationSetting = notificationSetting;
        return this;
    }

    public GitHubEnterpriseTeam build() {
        return new GitHubEnterpriseTeam(id, name, description, slug, url, syncToOrganizations, organizationSelectionType, groupId, groupName, htmlUrl, membersUrl, createdAt, updatedAt, notificationSetting);
    }
}
