package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeamOwnershipType;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeamSimple;
import java.time.Instant;

@Generated
public final class GitHubTeamFullBuilder {

    private long id;
    private String nodeId;
    private String url;
    private String htmlUrl;
    private String name;
    private String slug;
    private String description;
    private GitHubTeamPrivacy privacy;
    private GitHubTeamNotificationSetting notificationSetting;
    private String permission;
    private String membersUrl;
    private String repositoriesUrl;
    private GitHubTeamSimple parent;
    private int membersCount;
    private int reposCount;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubTeamOrganization organization;
    private String ldapDn;
    private GitHubTeamOwnershipType type;
    private Long organizationId;
    private Long enterpriseId;

    private GitHubTeamFullBuilder() {}

    public static GitHubTeamFullBuilder builder() {
        return new GitHubTeamFullBuilder();
    }

    public static GitHubTeamFullBuilder builder(final GitHubTeamFull from) {
        return new GitHubTeamFullBuilder()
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
                .parent(from.parent())
                .membersCount(from.membersCount())
                .reposCount(from.reposCount())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .organization(from.organization())
                .ldapDn(from.ldapDn())
                .type(from.type())
                .organizationId(from.organizationId())
                .enterpriseId(from.enterpriseId());
    }

    public GitHubTeamFullBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubTeamFullBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubTeamFullBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubTeamFullBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubTeamFullBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubTeamFullBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubTeamFullBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubTeamFullBuilder privacy(final GitHubTeamPrivacy privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubTeamFullBuilder notificationSetting(final GitHubTeamNotificationSetting notificationSetting) {
        this.notificationSetting = notificationSetting;
        return this;
    }

    public GitHubTeamFullBuilder permission(final String permission) {
        this.permission = permission;
        return this;
    }

    public GitHubTeamFullBuilder membersUrl(final String membersUrl) {
        this.membersUrl = membersUrl;
        return this;
    }

    public GitHubTeamFullBuilder repositoriesUrl(final String repositoriesUrl) {
        this.repositoriesUrl = repositoriesUrl;
        return this;
    }

    public GitHubTeamFullBuilder parent(final GitHubTeamSimple parent) {
        this.parent = parent;
        return this;
    }

    public GitHubTeamFullBuilder membersCount(final int membersCount) {
        this.membersCount = membersCount;
        return this;
    }

    public GitHubTeamFullBuilder reposCount(final int reposCount) {
        this.reposCount = reposCount;
        return this;
    }

    public GitHubTeamFullBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubTeamFullBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubTeamFullBuilder organization(final GitHubTeamOrganization organization) {
        this.organization = organization;
        return this;
    }

    public GitHubTeamFullBuilder ldapDn(final String ldapDn) {
        this.ldapDn = ldapDn;
        return this;
    }

    public GitHubTeamFullBuilder type(final GitHubTeamOwnershipType type) {
        this.type = type;
        return this;
    }

    public GitHubTeamFullBuilder organizationId(final Long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubTeamFullBuilder enterpriseId(final Long enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubTeamFull build() {
        return new GitHubTeamFull(id, nodeId, url, htmlUrl, name, slug, description, privacy, notificationSetting, permission, membersUrl, repositoriesUrl, parent, membersCount, reposCount, createdAt, updatedAt, organization, ldapDn, type, organizationId, enterpriseId);
    }
}
