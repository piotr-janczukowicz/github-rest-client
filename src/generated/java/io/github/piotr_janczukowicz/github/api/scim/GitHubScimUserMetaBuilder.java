package io.github.piotr_janczukowicz.github.api.scim;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubScimUserMetaBuilder {

    private String resourceType;
    private Instant created;
    private Instant lastModified;
    private String location;

    private GitHubScimUserMetaBuilder() {}

    public static GitHubScimUserMetaBuilder builder() {
        return new GitHubScimUserMetaBuilder();
    }

    public static GitHubScimUserMetaBuilder builder(final GitHubScimUserMeta from) {
        return new GitHubScimUserMetaBuilder()
                .resourceType(from.resourceType())
                .created(from.created())
                .lastModified(from.lastModified())
                .location(from.location());
    }

    public GitHubScimUserMetaBuilder resourceType(final String resourceType) {
        this.resourceType = resourceType;
        return this;
    }

    public GitHubScimUserMetaBuilder created(final Instant created) {
        this.created = created;
        return this;
    }

    public GitHubScimUserMetaBuilder lastModified(final Instant lastModified) {
        this.lastModified = lastModified;
        return this;
    }

    public GitHubScimUserMetaBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitHubScimUserMeta build() {
        return new GitHubScimUserMeta(resourceType, created, lastModified, location);
    }
}
