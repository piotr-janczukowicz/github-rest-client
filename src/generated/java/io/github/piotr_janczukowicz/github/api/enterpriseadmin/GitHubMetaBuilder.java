package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubMetaBuilder {

    private GitHubMetaResourceType resourceType;
    private Instant created;
    private Instant lastModified;
    private String location;

    private GitHubMetaBuilder() {}

    public static GitHubMetaBuilder builder() {
        return new GitHubMetaBuilder();
    }

    public static GitHubMetaBuilder builder(final GitHubMeta from) {
        return new GitHubMetaBuilder()
                .resourceType(from.resourceType())
                .created(from.created())
                .lastModified(from.lastModified())
                .location(from.location());
    }

    public GitHubMetaBuilder resourceType(final GitHubMetaResourceType resourceType) {
        this.resourceType = resourceType;
        return this;
    }

    public GitHubMetaBuilder created(final Instant created) {
        this.created = created;
        return this;
    }

    public GitHubMetaBuilder lastModified(final Instant lastModified) {
        this.lastModified = lastModified;
        return this;
    }

    public GitHubMetaBuilder location(final String location) {
        this.location = location;
        return this;
    }

    public GitHubMeta build() {
        return new GitHubMeta(resourceType, created, lastModified, location);
    }
}
