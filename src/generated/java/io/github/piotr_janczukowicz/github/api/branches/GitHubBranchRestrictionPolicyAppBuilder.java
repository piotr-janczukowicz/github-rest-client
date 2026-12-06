package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubBranchRestrictionPolicyAppBuilder {

    private Long id;
    private String slug;
    private String nodeId;
    private GitHubBranchRestrictionPolicyAppOwner owner;
    private String name;
    private String clientId;
    private String description;
    private String externalUrl;
    private String htmlUrl;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubBranchRestrictionPolicyAppPermissions permissions;
    private List<String> events;

    private GitHubBranchRestrictionPolicyAppBuilder() {}

    public static GitHubBranchRestrictionPolicyAppBuilder builder() {
        return new GitHubBranchRestrictionPolicyAppBuilder();
    }

    public static GitHubBranchRestrictionPolicyAppBuilder builder(final GitHubBranchRestrictionPolicyApp from) {
        return new GitHubBranchRestrictionPolicyAppBuilder()
                .id(from.id())
                .slug(from.slug())
                .nodeId(from.nodeId())
                .owner(from.owner())
                .name(from.name())
                .clientId(from.clientId())
                .description(from.description())
                .externalUrl(from.externalUrl())
                .htmlUrl(from.htmlUrl())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .permissions(from.permissions())
                .events(from.events());
    }

    public GitHubBranchRestrictionPolicyAppBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppBuilder owner(final GitHubBranchRestrictionPolicyAppOwner owner) {
        this.owner = owner;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppBuilder permissions(final GitHubBranchRestrictionPolicyAppPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubBranchRestrictionPolicyAppBuilder events(final List<String> events) {
        this.events = events;
        return this;
    }

    public GitHubBranchRestrictionPolicyApp build() {
        return new GitHubBranchRestrictionPolicyApp(id, slug, nodeId, owner, name, clientId, description, externalUrl, htmlUrl, createdAt, updatedAt, permissions, events);
    }
}
