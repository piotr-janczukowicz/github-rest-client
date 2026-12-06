package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubLiveMigrationDetailsCombinedStateTerminalFailureBuilder {

    private String code;
    private String summary;
    private Instant occurredAt;

    private GitHubLiveMigrationDetailsCombinedStateTerminalFailureBuilder() {}

    public static GitHubLiveMigrationDetailsCombinedStateTerminalFailureBuilder builder() {
        return new GitHubLiveMigrationDetailsCombinedStateTerminalFailureBuilder();
    }

    public static GitHubLiveMigrationDetailsCombinedStateTerminalFailureBuilder builder(final GitHubLiveMigrationDetailsCombinedStateTerminalFailure from) {
        return new GitHubLiveMigrationDetailsCombinedStateTerminalFailureBuilder()
                .code(from.code())
                .summary(from.summary())
                .occurredAt(from.occurredAt());
    }

    public GitHubLiveMigrationDetailsCombinedStateTerminalFailureBuilder code(final String code) {
        this.code = code;
        return this;
    }

    public GitHubLiveMigrationDetailsCombinedStateTerminalFailureBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitHubLiveMigrationDetailsCombinedStateTerminalFailureBuilder occurredAt(final Instant occurredAt) {
        this.occurredAt = occurredAt;
        return this;
    }

    public GitHubLiveMigrationDetailsCombinedStateTerminalFailure build() {
        return new GitHubLiveMigrationDetailsCombinedStateTerminalFailure(code, summary, occurredAt);
    }
}
