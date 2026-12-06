package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubJobStepBuilder {

    private GitHubJobStepStatus status;
    private String conclusion;
    private String name;
    private int number;
    private Instant startedAt;
    private Instant completedAt;

    private GitHubJobStepBuilder() {}

    public static GitHubJobStepBuilder builder() {
        return new GitHubJobStepBuilder();
    }

    public static GitHubJobStepBuilder builder(final GitHubJobStep from) {
        return new GitHubJobStepBuilder()
                .status(from.status())
                .conclusion(from.conclusion())
                .name(from.name())
                .number(from.number())
                .startedAt(from.startedAt())
                .completedAt(from.completedAt());
    }

    public GitHubJobStepBuilder status(final GitHubJobStepStatus status) {
        this.status = status;
        return this;
    }

    public GitHubJobStepBuilder conclusion(final String conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubJobStepBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubJobStepBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubJobStepBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubJobStepBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubJobStep build() {
        return new GitHubJobStep(status, conclusion, name, number, startedAt, completedAt);
    }
}
