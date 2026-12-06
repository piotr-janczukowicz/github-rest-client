package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubRunnerVersionDeprecationBuilder {

    private String runnerVersion;
    private Instant registrationDeprecatesAt;
    private Instant runtimeDeprecatesAt;

    private GitHubRunnerVersionDeprecationBuilder() {}

    public static GitHubRunnerVersionDeprecationBuilder builder() {
        return new GitHubRunnerVersionDeprecationBuilder();
    }

    public static GitHubRunnerVersionDeprecationBuilder builder(final GitHubRunnerVersionDeprecation from) {
        return new GitHubRunnerVersionDeprecationBuilder()
                .runnerVersion(from.runnerVersion())
                .registrationDeprecatesAt(from.registrationDeprecatesAt())
                .runtimeDeprecatesAt(from.runtimeDeprecatesAt());
    }

    public GitHubRunnerVersionDeprecationBuilder runnerVersion(final String runnerVersion) {
        this.runnerVersion = runnerVersion;
        return this;
    }

    public GitHubRunnerVersionDeprecationBuilder registrationDeprecatesAt(final Instant registrationDeprecatesAt) {
        this.registrationDeprecatesAt = registrationDeprecatesAt;
        return this;
    }

    public GitHubRunnerVersionDeprecationBuilder runtimeDeprecatesAt(final Instant runtimeDeprecatesAt) {
        this.runtimeDeprecatesAt = runtimeDeprecatesAt;
        return this;
    }

    public GitHubRunnerVersionDeprecation build() {
        return new GitHubRunnerVersionDeprecation(runnerVersion, registrationDeprecatesAt, runtimeDeprecatesAt);
    }
}
