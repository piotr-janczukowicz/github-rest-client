package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubLiveMigrationDetailsTargetStateTerminalFailureBuilder {

    private String code;
    private String summary;
    private Instant occurredAt;

    private GitHubLiveMigrationDetailsTargetStateTerminalFailureBuilder() {}

    public static GitHubLiveMigrationDetailsTargetStateTerminalFailureBuilder builder() {
        return new GitHubLiveMigrationDetailsTargetStateTerminalFailureBuilder();
    }

    public static GitHubLiveMigrationDetailsTargetStateTerminalFailureBuilder builder(final GitHubLiveMigrationDetailsTargetStateTerminalFailure from) {
        return new GitHubLiveMigrationDetailsTargetStateTerminalFailureBuilder()
                .code(from.code())
                .summary(from.summary())
                .occurredAt(from.occurredAt());
    }

    public GitHubLiveMigrationDetailsTargetStateTerminalFailureBuilder code(final String code) {
        this.code = code;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateTerminalFailureBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateTerminalFailureBuilder occurredAt(final Instant occurredAt) {
        this.occurredAt = occurredAt;
        return this;
    }

    public GitHubLiveMigrationDetailsTargetStateTerminalFailure build() {
        return new GitHubLiveMigrationDetailsTargetStateTerminalFailure(code, summary, occurredAt);
    }
}
