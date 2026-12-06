package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubManageUpgradeStatusStepBuilder {

    private String phase;
    private String step;
    private String status;
    private Instant startedAt;
    private Instant endedAt;
    private String error;

    private GitHubManageUpgradeStatusStepBuilder() {}

    public static GitHubManageUpgradeStatusStepBuilder builder() {
        return new GitHubManageUpgradeStatusStepBuilder();
    }

    public static GitHubManageUpgradeStatusStepBuilder builder(final GitHubManageUpgradeStatusStep from) {
        return new GitHubManageUpgradeStatusStepBuilder()
                .phase(from.phase())
                .step(from.step())
                .status(from.status())
                .startedAt(from.startedAt())
                .endedAt(from.endedAt())
                .error(from.error());
    }

    public GitHubManageUpgradeStatusStepBuilder phase(final String phase) {
        this.phase = phase;
        return this;
    }

    public GitHubManageUpgradeStatusStepBuilder step(final String step) {
        this.step = step;
        return this;
    }

    public GitHubManageUpgradeStatusStepBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubManageUpgradeStatusStepBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubManageUpgradeStatusStepBuilder endedAt(final Instant endedAt) {
        this.endedAt = endedAt;
        return this;
    }

    public GitHubManageUpgradeStatusStepBuilder error(final String error) {
        this.error = error;
        return this;
    }

    public GitHubManageUpgradeStatusStep build() {
        return new GitHubManageUpgradeStatusStep(phase, step, status, startedAt, endedAt, error);
    }
}
