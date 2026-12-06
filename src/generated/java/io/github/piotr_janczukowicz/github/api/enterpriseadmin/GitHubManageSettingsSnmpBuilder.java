package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageSettingsSnmpBuilder {

    private Boolean enabled;
    private String community;

    private GitHubManageSettingsSnmpBuilder() {}

    public static GitHubManageSettingsSnmpBuilder builder() {
        return new GitHubManageSettingsSnmpBuilder();
    }

    public static GitHubManageSettingsSnmpBuilder builder(final GitHubManageSettingsSnmp from) {
        return new GitHubManageSettingsSnmpBuilder()
                .enabled(from.enabled())
                .community(from.community());
    }

    public GitHubManageSettingsSnmpBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubManageSettingsSnmpBuilder community(final String community) {
        this.community = community;
        return this;
    }

    public GitHubManageSettingsSnmp build() {
        return new GitHubManageSettingsSnmp(enabled, community);
    }
}
