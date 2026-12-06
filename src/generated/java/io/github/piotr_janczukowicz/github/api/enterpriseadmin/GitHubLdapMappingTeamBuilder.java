package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLdapMappingTeamBuilder {

    private String ldapDn;
    private Long id;
    private String nodeId;
    private String url;
    private String htmlUrl;
    private String name;
    private String slug;
    private String description;
    private String privacy;
    private String notificationSetting;
    private String permission;
    private String membersUrl;
    private String repositoriesUrl;
    private String type;
    private Long organizationId;
    private Long enterpriseId;

    private GitHubLdapMappingTeamBuilder() {}

    public static GitHubLdapMappingTeamBuilder builder() {
        return new GitHubLdapMappingTeamBuilder();
    }

    public static GitHubLdapMappingTeamBuilder builder(final GitHubLdapMappingTeam from) {
        return new GitHubLdapMappingTeamBuilder()
                .ldapDn(from.ldapDn())
                .id(from.id())
                .nodeId(from.nodeId())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .name(from.name())
                .slug(from.slug())
                .description(from.description())
                .privacy(from.privacy())
                .notificationSetting(from.notificationSetting())
                .permission(from.permission())
                .membersUrl(from.membersUrl())
                .repositoriesUrl(from.repositoriesUrl())
                .type(from.type())
                .organizationId(from.organizationId())
                .enterpriseId(from.enterpriseId());
    }

    public GitHubLdapMappingTeamBuilder ldapDn(final String ldapDn) {
        this.ldapDn = ldapDn;
        return this;
    }

    public GitHubLdapMappingTeamBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubLdapMappingTeamBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubLdapMappingTeamBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubLdapMappingTeamBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubLdapMappingTeamBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubLdapMappingTeamBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubLdapMappingTeamBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubLdapMappingTeamBuilder privacy(final String privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubLdapMappingTeamBuilder notificationSetting(final String notificationSetting) {
        this.notificationSetting = notificationSetting;
        return this;
    }

    public GitHubLdapMappingTeamBuilder permission(final String permission) {
        this.permission = permission;
        return this;
    }

    public GitHubLdapMappingTeamBuilder membersUrl(final String membersUrl) {
        this.membersUrl = membersUrl;
        return this;
    }

    public GitHubLdapMappingTeamBuilder repositoriesUrl(final String repositoriesUrl) {
        this.repositoriesUrl = repositoriesUrl;
        return this;
    }

    public GitHubLdapMappingTeamBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubLdapMappingTeamBuilder organizationId(final Long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubLdapMappingTeamBuilder enterpriseId(final Long enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubLdapMappingTeam build() {
        return new GitHubLdapMappingTeam(ldapDn, id, nodeId, url, htmlUrl, name, slug, description, privacy, notificationSetting, permission, membersUrl, repositoriesUrl, type, organizationId, enterpriseId);
    }
}
