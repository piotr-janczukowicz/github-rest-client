package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubLiveMigrationCreateResponseBuilder {

    private String migrationId;
    private Instant expiresAt;

    private GitHubLiveMigrationCreateResponseBuilder() {}

    public static GitHubLiveMigrationCreateResponseBuilder builder() {
        return new GitHubLiveMigrationCreateResponseBuilder();
    }

    public static GitHubLiveMigrationCreateResponseBuilder builder(final GitHubLiveMigrationCreateResponse from) {
        return new GitHubLiveMigrationCreateResponseBuilder()
                .migrationId(from.migrationId())
                .expiresAt(from.expiresAt());
    }

    public GitHubLiveMigrationCreateResponseBuilder migrationId(final String migrationId) {
        this.migrationId = migrationId;
        return this;
    }

    public GitHubLiveMigrationCreateResponseBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubLiveMigrationCreateResponse build() {
        return new GitHubLiveMigrationCreateResponse(migrationId, expiresAt);
    }
}
