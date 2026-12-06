package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryPermissions;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeamOwnershipType;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeamSimple;

@Generated
public final class GitHubTeamRoleAssignmentBuilder {

    private GitHubOrganizationRoleAssignment assignment;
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
    private GitHubTeamSimple parent;
    private GitHubTeamOwnershipType type;
    private Long organizationId;
    private Long enterpriseId;

    private GitHubTeamRoleAssignmentBuilder() {}

    public static GitHubTeamRoleAssignmentBuilder builder() {
        return new GitHubTeamRoleAssignmentBuilder();
    }

    public static GitHubTeamRoleAssignmentBuilder builder(final GitHubTeamRoleAssignment from) {
        return new GitHubTeamRoleAssignmentBuilder()
                .assignment(from.assignment())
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
                .parent(from.parent())
                .type(from.type())
                .organizationId(from.organizationId())
                .enterpriseId(from.enterpriseId());
    }

    public GitHubTeamRoleAssignmentBuilder assignment(final GitHubOrganizationRoleAssignment assignment) {
        this.assignment = assignment;
        return this;
    }

    public GitHubTeamRoleAssignmentBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubTeamRoleAssignmentBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubTeamRoleAssignmentBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubTeamRoleAssignmentBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubTeamRoleAssignmentBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubTeamRoleAssignmentBuilder privacy(final String privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubTeamRoleAssignmentBuilder notificationSetting(final String notificationSetting) {
        this.notificationSetting = notificationSetting;
        return this;
    }

    public GitHubTeamRoleAssignmentBuilder permission(final String permission) {
        this.permission = permission;
        return this;
    }

    public GitHubTeamRoleAssignmentBuilder permissions(final GitHubRepositoryPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubTeamRoleAssignmentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubTeamRoleAssignmentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubTeamRoleAssignmentBuilder membersUrl(final String membersUrl) {
        this.membersUrl = membersUrl;
        return this;
    }

    public GitHubTeamRoleAssignmentBuilder repositoriesUrl(final String repositoriesUrl) {
        this.repositoriesUrl = repositoriesUrl;
        return this;
    }

    public GitHubTeamRoleAssignmentBuilder parent(final GitHubTeamSimple parent) {
        this.parent = parent;
        return this;
    }

    public GitHubTeamRoleAssignmentBuilder type(final GitHubTeamOwnershipType type) {
        this.type = type;
        return this;
    }

    public GitHubTeamRoleAssignmentBuilder organizationId(final Long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubTeamRoleAssignmentBuilder enterpriseId(final Long enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubTeamRoleAssignment build() {
        return new GitHubTeamRoleAssignment(assignment, id, nodeId, name, slug, description, privacy, notificationSetting, permission, permissions, url, htmlUrl, membersUrl, repositoriesUrl, parent, type, organizationId, enterpriseId);
    }
}
