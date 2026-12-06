package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubTeamSimpleBuilder {

    private long id;
    private String nodeId;
    private String url;
    private String membersUrl;
    private String name;
    private String description;
    private String permission;
    private String privacy;
    private String notificationSetting;
    private String htmlUrl;
    private String repositoriesUrl;
    private String slug;
    private String ldapDn;
    private GitHubTeamOwnershipType type;
    private Long organizationId;
    private Long enterpriseId;

    private GitHubTeamSimpleBuilder() {}

    public static GitHubTeamSimpleBuilder builder() {
        return new GitHubTeamSimpleBuilder();
    }

    public static GitHubTeamSimpleBuilder builder(final GitHubTeamSimple from) {
        return new GitHubTeamSimpleBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .url(from.url())
                .membersUrl(from.membersUrl())
                .name(from.name())
                .description(from.description())
                .permission(from.permission())
                .privacy(from.privacy())
                .notificationSetting(from.notificationSetting())
                .htmlUrl(from.htmlUrl())
                .repositoriesUrl(from.repositoriesUrl())
                .slug(from.slug())
                .ldapDn(from.ldapDn())
                .type(from.type())
                .organizationId(from.organizationId())
                .enterpriseId(from.enterpriseId());
    }

    public GitHubTeamSimpleBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubTeamSimpleBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubTeamSimpleBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubTeamSimpleBuilder membersUrl(final String membersUrl) {
        this.membersUrl = membersUrl;
        return this;
    }

    public GitHubTeamSimpleBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubTeamSimpleBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubTeamSimpleBuilder permission(final String permission) {
        this.permission = permission;
        return this;
    }

    public GitHubTeamSimpleBuilder privacy(final String privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubTeamSimpleBuilder notificationSetting(final String notificationSetting) {
        this.notificationSetting = notificationSetting;
        return this;
    }

    public GitHubTeamSimpleBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubTeamSimpleBuilder repositoriesUrl(final String repositoriesUrl) {
        this.repositoriesUrl = repositoriesUrl;
        return this;
    }

    public GitHubTeamSimpleBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubTeamSimpleBuilder ldapDn(final String ldapDn) {
        this.ldapDn = ldapDn;
        return this;
    }

    public GitHubTeamSimpleBuilder type(final GitHubTeamOwnershipType type) {
        this.type = type;
        return this;
    }

    public GitHubTeamSimpleBuilder organizationId(final Long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubTeamSimpleBuilder enterpriseId(final Long enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubTeamSimple build() {
        return new GitHubTeamSimple(id, nodeId, url, membersUrl, name, description, permission, privacy, notificationSetting, htmlUrl, repositoriesUrl, slug, ldapDn, type, organizationId, enterpriseId);
    }
}
