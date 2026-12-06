package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageSettingsPrometheusBuilder {

    private Boolean enabled;
    private String trustedIps;

    private GitHubManageSettingsPrometheusBuilder() {}

    public static GitHubManageSettingsPrometheusBuilder builder() {
        return new GitHubManageSettingsPrometheusBuilder();
    }

    public static GitHubManageSettingsPrometheusBuilder builder(final GitHubManageSettingsPrometheus from) {
        return new GitHubManageSettingsPrometheusBuilder()
                .enabled(from.enabled())
                .trustedIps(from.trustedIps());
    }

    public GitHubManageSettingsPrometheusBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubManageSettingsPrometheusBuilder trustedIps(final String trustedIps) {
        this.trustedIps = trustedIps;
        return this;
    }

    public GitHubManageSettingsPrometheus build() {
        return new GitHubManageSettingsPrometheus(enabled, trustedIps);
    }
}
