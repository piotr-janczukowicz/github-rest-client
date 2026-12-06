package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubEnterpriseTeamWithMemberCountBuilder {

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
    private int membersCount;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubEnterpriseTeamWithMemberCountNotificationSetting notificationSetting;

    private GitHubEnterpriseTeamWithMemberCountBuilder() {}

    public static GitHubEnterpriseTeamWithMemberCountBuilder builder() {
        return new GitHubEnterpriseTeamWithMemberCountBuilder();
    }

    public static GitHubEnterpriseTeamWithMemberCountBuilder builder(final GitHubEnterpriseTeamWithMemberCount from) {
        return new GitHubEnterpriseTeamWithMemberCountBuilder()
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
                .membersCount(from.membersCount())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .notificationSetting(from.notificationSetting());
    }

    public GitHubEnterpriseTeamWithMemberCountBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubEnterpriseTeamWithMemberCountBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubEnterpriseTeamWithMemberCountBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubEnterpriseTeamWithMemberCountBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubEnterpriseTeamWithMemberCountBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubEnterpriseTeamWithMemberCountBuilder syncToOrganizations(final String syncToOrganizations) {
        this.syncToOrganizations = syncToOrganizations;
        return this;
    }

    public GitHubEnterpriseTeamWithMemberCountBuilder organizationSelectionType(final String organizationSelectionType) {
        this.organizationSelectionType = organizationSelectionType;
        return this;
    }

    public GitHubEnterpriseTeamWithMemberCountBuilder groupId(final String groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitHubEnterpriseTeamWithMemberCountBuilder groupName(final String groupName) {
        this.groupName = groupName;
        return this;
    }

    public GitHubEnterpriseTeamWithMemberCountBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubEnterpriseTeamWithMemberCountBuilder membersUrl(final String membersUrl) {
        this.membersUrl = membersUrl;
        return this;
    }

    public GitHubEnterpriseTeamWithMemberCountBuilder membersCount(final int membersCount) {
        this.membersCount = membersCount;
        return this;
    }

    public GitHubEnterpriseTeamWithMemberCountBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubEnterpriseTeamWithMemberCountBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubEnterpriseTeamWithMemberCountBuilder notificationSetting(final GitHubEnterpriseTeamWithMemberCountNotificationSetting notificationSetting) {
        this.notificationSetting = notificationSetting;
        return this;
    }

    public GitHubEnterpriseTeamWithMemberCount build() {
        return new GitHubEnterpriseTeamWithMemberCount(id, name, description, slug, url, syncToOrganizations, organizationSelectionType, groupId, groupName, htmlUrl, membersUrl, membersCount, createdAt, updatedAt, notificationSetting);
    }
}
