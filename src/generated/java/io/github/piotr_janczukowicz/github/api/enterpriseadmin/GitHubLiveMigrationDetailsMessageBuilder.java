package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubLiveMigrationDetailsMessageBuilder {

    private String messageType;
    private String message;
    private Instant createdAt;

    private GitHubLiveMigrationDetailsMessageBuilder() {}

    public static GitHubLiveMigrationDetailsMessageBuilder builder() {
        return new GitHubLiveMigrationDetailsMessageBuilder();
    }

    public static GitHubLiveMigrationDetailsMessageBuilder builder(final GitHubLiveMigrationDetailsMessage from) {
        return new GitHubLiveMigrationDetailsMessageBuilder()
                .messageType(from.messageType())
                .message(from.message())
                .createdAt(from.createdAt());
    }

    public GitHubLiveMigrationDetailsMessageBuilder messageType(final String messageType) {
        this.messageType = messageType;
        return this;
    }

    public GitHubLiveMigrationDetailsMessageBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubLiveMigrationDetailsMessageBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubLiveMigrationDetailsMessage build() {
        return new GitHubLiveMigrationDetailsMessage(messageType, message, createdAt);
    }
}
