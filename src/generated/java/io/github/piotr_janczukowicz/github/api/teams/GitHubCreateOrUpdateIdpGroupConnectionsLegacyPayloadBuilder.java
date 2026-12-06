package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubCreateOrUpdateIdpGroupConnectionsLegacyPayloadBuilder {

    private List<GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroup> groups;
    private Instant syncedAt;

    private GitHubCreateOrUpdateIdpGroupConnectionsLegacyPayloadBuilder() {}

    public static GitHubCreateOrUpdateIdpGroupConnectionsLegacyPayloadBuilder builder() {
        return new GitHubCreateOrUpdateIdpGroupConnectionsLegacyPayloadBuilder();
    }

    public static GitHubCreateOrUpdateIdpGroupConnectionsLegacyPayloadBuilder builder(final GitHubCreateOrUpdateIdpGroupConnectionsLegacyPayload from) {
        return new GitHubCreateOrUpdateIdpGroupConnectionsLegacyPayloadBuilder()
                .groups(from.groups())
                .syncedAt(from.syncedAt());
    }

    public GitHubCreateOrUpdateIdpGroupConnectionsLegacyPayloadBuilder groups(final List<GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroup> groups) {
        this.groups = groups;
        return this;
    }

    public GitHubCreateOrUpdateIdpGroupConnectionsLegacyPayloadBuilder syncedAt(final Instant syncedAt) {
        this.syncedAt = syncedAt;
        return this;
    }

    public GitHubCreateOrUpdateIdpGroupConnectionsLegacyPayload build() {
        return new GitHubCreateOrUpdateIdpGroupConnectionsLegacyPayload(groups, syncedAt);
    }
}
