package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegrationOwner;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegrationPermissions;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitHubCreateFromManifestResponseBuilder {

    private long id;
    private String slug;
    private String nodeId;
    private String clientId;
    private GitHubIntegrationOwner owner;
    private String name;
    private String description;
    private String externalUrl;
    private String htmlUrl;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubIntegrationPermissions permissions;
    private List<String> events;
    private Integer installationsCount;
    private String clientSecret;
    private String webhookSecret;
    private String pem;
    private Map<String, Object> additionalProperties;

    private GitHubCreateFromManifestResponseBuilder() {}

    public static GitHubCreateFromManifestResponseBuilder builder() {
        return new GitHubCreateFromManifestResponseBuilder();
    }

    public static GitHubCreateFromManifestResponseBuilder builder(final GitHubCreateFromManifestResponse from) {
        return new GitHubCreateFromManifestResponseBuilder()
                .id(from.id())
                .slug(from.slug())
                .nodeId(from.nodeId())
                .clientId(from.clientId())
                .owner(from.owner())
                .name(from.name())
                .description(from.description())
                .externalUrl(from.externalUrl())
                .htmlUrl(from.htmlUrl())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .permissions(from.permissions())
                .events(from.events())
                .installationsCount(from.installationsCount())
                .clientSecret(from.clientSecret())
                .webhookSecret(from.webhookSecret())
                .pem(from.pem())
                .additionalProperties(from.additionalProperties());
    }

    public GitHubCreateFromManifestResponseBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubCreateFromManifestResponseBuilder slug(final String slug) {
        this.slug = slug;
        return this;
    }

    public GitHubCreateFromManifestResponseBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubCreateFromManifestResponseBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitHubCreateFromManifestResponseBuilder owner(final GitHubIntegrationOwner owner) {
        this.owner = owner;
        return this;
    }

    public GitHubCreateFromManifestResponseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateFromManifestResponseBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateFromManifestResponseBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitHubCreateFromManifestResponseBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCreateFromManifestResponseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCreateFromManifestResponseBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCreateFromManifestResponseBuilder permissions(final GitHubIntegrationPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubCreateFromManifestResponseBuilder events(final List<String> events) {
        this.events = events;
        return this;
    }

    public GitHubCreateFromManifestResponseBuilder installationsCount(final Integer installationsCount) {
        this.installationsCount = installationsCount;
        return this;
    }

    public GitHubCreateFromManifestResponseBuilder clientSecret(final String clientSecret) {
        this.clientSecret = clientSecret;
        return this;
    }

    public GitHubCreateFromManifestResponseBuilder webhookSecret(final String webhookSecret) {
        this.webhookSecret = webhookSecret;
        return this;
    }

    public GitHubCreateFromManifestResponseBuilder pem(final String pem) {
        this.pem = pem;
        return this;
    }

    public GitHubCreateFromManifestResponseBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public GitHubCreateFromManifestResponse build() {
        return new GitHubCreateFromManifestResponse(id, slug, nodeId, clientId, owner, name, description, externalUrl, htmlUrl, createdAt, updatedAt, permissions, events, installationsCount, clientSecret, webhookSecret, pem, additionalProperties);
    }
}
