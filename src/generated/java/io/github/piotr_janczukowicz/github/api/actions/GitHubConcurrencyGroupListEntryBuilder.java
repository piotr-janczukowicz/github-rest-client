package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubConcurrencyGroupListEntryBuilder {

    private String groupName;
    private String groupUrl;
    private Instant lastAcquiredAt;

    private GitHubConcurrencyGroupListEntryBuilder() {}

    public static GitHubConcurrencyGroupListEntryBuilder builder() {
        return new GitHubConcurrencyGroupListEntryBuilder();
    }

    public static GitHubConcurrencyGroupListEntryBuilder builder(final GitHubConcurrencyGroupListEntry from) {
        return new GitHubConcurrencyGroupListEntryBuilder()
                .groupName(from.groupName())
                .groupUrl(from.groupUrl())
                .lastAcquiredAt(from.lastAcquiredAt());
    }

    public GitHubConcurrencyGroupListEntryBuilder groupName(final String groupName) {
        this.groupName = groupName;
        return this;
    }

    public GitHubConcurrencyGroupListEntryBuilder groupUrl(final String groupUrl) {
        this.groupUrl = groupUrl;
        return this;
    }

    public GitHubConcurrencyGroupListEntryBuilder lastAcquiredAt(final Instant lastAcquiredAt) {
        this.lastAcquiredAt = lastAcquiredAt;
        return this;
    }

    public GitHubConcurrencyGroupListEntry build() {
        return new GitHubConcurrencyGroupListEntry(groupName, groupUrl, lastAcquiredAt);
    }
}
