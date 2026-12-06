package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCopilotSpaceTeamCollaboratorBuilder {

    private GitHubCopilotSpaceTeamCollaboratorActorType actorType;
    private GitHubCopilotSpaceCollaboratorRole role;
    private long id;
    private String nodeId;
    private String name;
    private String slug;
    private GitHubCopilotSpaceTeamCollaboratorType type;
    private String description;
    private String privacy;
    private String notificationSetting;
    private String url;
    private String htmlUrl;
    private String membersUrl;
    private String repositoriesUrl;
    private Long organizationId;

    private GitHubCopilotSpaceTeamCollaboratorBuilder() {}

    public static GitHubCopilotSpaceTeamCollaboratorBuilder builder() {
        return new GitHubCopilotSpaceTeamCollaboratorBuilder();
    }

    public static GitHubCopilotSpaceTeamCollaboratorBuilder builder(final GitHubCopilotSpaceTeamCollaborator from) {
        return new GitHubCopilotSpaceTeamCollaboratorBuilder()
                .actorType(from.actorType())
                .role(from.role())
                .id(from.id())
                .nodeId(from.nodeId())
                .name(from.name())
                .slug(from.slug())
                .type(from.type())
                .description(from.description())
                .privacy(from.privacy())
                .notificationSetting(from.notificationSetting())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .membersUrl(from.membersUrl())
                .repositoriesUrl(from.repositoriesUrl())
                .organizationId(from.organizationId());
    }

    public GitHubCopilotSpaceTeamCollaboratorBuilder actorType(final GitHubCopilotSpaceTeamCollaboratorActorType actorType) {
        this.actorType = actorType;
        return this;
    }

    public GitHubCopilotSpaceTeamCollaboratorBuilder role(final GitHubCopilotSpaceCollaboratorRole role) {
        this.role = role;
        return this;
    }

    public GitHubCopilotSpaceTeamCollaboratorBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubCopilotSpaceTeamCollaboratorBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubCopilotSpaceTeamCollaboratorBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCopilotSpaceTeamCollaboratorBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubCopilotSpaceTeamCollaboratorBuilder type(final GitHubCopilotSpaceTeamCollaboratorType type) {
        this.type = type;
        return this;
    }

    public GitHubCopilotSpaceTeamCollaboratorBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCopilotSpaceTeamCollaboratorBuilder privacy(final String privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubCopilotSpaceTeamCollaboratorBuilder notificationSetting(final String notificationSetting) {
        this.notificationSetting = notificationSetting;
        return this;
    }

    public GitHubCopilotSpaceTeamCollaboratorBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCopilotSpaceTeamCollaboratorBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCopilotSpaceTeamCollaboratorBuilder membersUrl(final String membersUrl) {
        this.membersUrl = membersUrl;
        return this;
    }

    public GitHubCopilotSpaceTeamCollaboratorBuilder repositoriesUrl(final String repositoriesUrl) {
        this.repositoriesUrl = repositoriesUrl;
        return this;
    }

    public GitHubCopilotSpaceTeamCollaboratorBuilder organizationId(final Long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubCopilotSpaceTeamCollaborator build() {
        return new GitHubCopilotSpaceTeamCollaborator(actorType, role, id, nodeId, name, slug, type, description, privacy, notificationSetting, url, htmlUrl, membersUrl, repositoriesUrl, organizationId);
    }
}
