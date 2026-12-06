package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubRunnerVersionDeprecationForEnterpriseBuilder {

    private String runnerVersion;
    private Instant registrationDeprecatesAt;
    private Instant runtimeDeprecatesAt;

    private GitHubRunnerVersionDeprecationForEnterpriseBuilder() {}

    public static GitHubRunnerVersionDeprecationForEnterpriseBuilder builder() {
        return new GitHubRunnerVersionDeprecationForEnterpriseBuilder();
    }

    public static GitHubRunnerVersionDeprecationForEnterpriseBuilder builder(final GitHubRunnerVersionDeprecationForEnterprise from) {
        return new GitHubRunnerVersionDeprecationForEnterpriseBuilder()
                .runnerVersion(from.runnerVersion())
                .registrationDeprecatesAt(from.registrationDeprecatesAt())
                .runtimeDeprecatesAt(from.runtimeDeprecatesAt());
    }

    public GitHubRunnerVersionDeprecationForEnterpriseBuilder runnerVersion(final String runnerVersion) {
        this.runnerVersion = runnerVersion;
        return this;
    }

    public GitHubRunnerVersionDeprecationForEnterpriseBuilder registrationDeprecatesAt(final Instant registrationDeprecatesAt) {
        this.registrationDeprecatesAt = registrationDeprecatesAt;
        return this;
    }

    public GitHubRunnerVersionDeprecationForEnterpriseBuilder runtimeDeprecatesAt(final Instant runtimeDeprecatesAt) {
        this.runtimeDeprecatesAt = runtimeDeprecatesAt;
        return this;
    }

    public GitHubRunnerVersionDeprecationForEnterprise build() {
        return new GitHubRunnerVersionDeprecationForEnterprise(runnerVersion, registrationDeprecatesAt, runtimeDeprecatesAt);
    }
}
