package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubSecretScanningScanBuilder {

    private String type;
    private String status;
    private Instant completedAt;
    private Instant startedAt;

    private GitHubSecretScanningScanBuilder() {}

    public static GitHubSecretScanningScanBuilder builder() {
        return new GitHubSecretScanningScanBuilder();
    }

    public static GitHubSecretScanningScanBuilder builder(final GitHubSecretScanningScan from) {
        return new GitHubSecretScanningScanBuilder()
                .type(from.type())
                .status(from.status())
                .completedAt(from.completedAt())
                .startedAt(from.startedAt());
    }

    public GitHubSecretScanningScanBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubSecretScanningScanBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubSecretScanningScanBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubSecretScanningScanBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubSecretScanningScan build() {
        return new GitHubSecretScanningScan(type, status, completedAt, startedAt);
    }
}
