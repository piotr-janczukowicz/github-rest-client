package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubTeamBuilder {

    private long id;
    private String nodeId;
    private String name;
    private String slug;
    private String description;
    private String privacy;
    private String notificationSetting;
    private String permission;
    private GitHubRepositoryPermissions permissions;
    private String url;
    private String htmlUrl;
    private String membersUrl;
    private String repositoriesUrl;
    private GitHubTeamOwnershipType type;
    private GitHubTeamAccessSource accessSource;
    private Long organizationId;
    private Long enterpriseId;
    private GitHubTeamSimple parent;

    private GitHubTeamBuilder() {}

    public static GitHubTeamBuilder builder() {
        return new GitHubTeamBuilder();
    }

    public static GitHubTeamBuilder builder(final GitHubTeam from) {
        return new GitHubTeamBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .name(from.name())
                .slug(from.slug())
                .description(from.description())
                .privacy(from.privacy())
                .notificationSetting(from.notificationSetting())
                .permission(from.permission())
                .permissions(from.permissions())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .membersUrl(from.membersUrl())
                .repositoriesUrl(from.repositoriesUrl())
                .type(from.type())
                .accessSource(from.accessSource())
                .organizationId(from.organizationId())
                .enterpriseId(from.enterpriseId())
                .parent(from.parent());
    }

    public GitHubTeamBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubTeamBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubTeamBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubTeamBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubTeamBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubTeamBuilder privacy(final String privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubTeamBuilder notificationSetting(final String notificationSetting) {
        this.notificationSetting = notificationSetting;
        return this;
    }

    public GitHubTeamBuilder permission(final String permission) {
        this.permission = permission;
        return this;
    }

    public GitHubTeamBuilder permissions(final GitHubRepositoryPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubTeamBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubTeamBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubTeamBuilder membersUrl(final String membersUrl) {
        this.membersUrl = membersUrl;
        return this;
    }

    public GitHubTeamBuilder repositoriesUrl(final String repositoriesUrl) {
        this.repositoriesUrl = repositoriesUrl;
        return this;
    }

    public GitHubTeamBuilder type(final GitHubTeamOwnershipType type) {
        this.type = type;
        return this;
    }

    public GitHubTeamBuilder accessSource(final GitHubTeamAccessSource accessSource) {
        this.accessSource = accessSource;
        return this;
    }

    public GitHubTeamBuilder organizationId(final Long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubTeamBuilder enterpriseId(final Long enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubTeamBuilder parent(final GitHubTeamSimple parent) {
        this.parent = parent;
        return this;
    }

    public GitHubTeam build() {
        return new GitHubTeam(id, nodeId, name, slug, description, privacy, notificationSetting, permission, permissions, url, htmlUrl, membersUrl, repositoriesUrl, type, accessSource, organizationId, enterpriseId, parent);
    }
}
