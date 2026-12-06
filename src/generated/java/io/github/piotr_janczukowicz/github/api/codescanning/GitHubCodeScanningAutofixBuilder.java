package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubCodeScanningAutofixBuilder {

    private GitHubCodeScanningAutofixStatus status;
    private String description;
    private Instant startedAt;

    private GitHubCodeScanningAutofixBuilder() {}

    public static GitHubCodeScanningAutofixBuilder builder() {
        return new GitHubCodeScanningAutofixBuilder();
    }

    public static GitHubCodeScanningAutofixBuilder builder(final GitHubCodeScanningAutofix from) {
        return new GitHubCodeScanningAutofixBuilder()
                .status(from.status())
                .description(from.description())
                .startedAt(from.startedAt());
    }

    public GitHubCodeScanningAutofixBuilder status(final GitHubCodeScanningAutofixStatus status) {
        this.status = status;
        return this;
    }

    public GitHubCodeScanningAutofixBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCodeScanningAutofixBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubCodeScanningAutofix build() {
        return new GitHubCodeScanningAutofix(status, description, startedAt);
    }
}
