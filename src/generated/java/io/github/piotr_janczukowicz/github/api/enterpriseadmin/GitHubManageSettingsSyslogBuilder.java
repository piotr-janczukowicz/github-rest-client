package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageSettingsSyslogBuilder {

    private Boolean enabled;
    private String server;
    private String protocolName;

    private GitHubManageSettingsSyslogBuilder() {}

    public static GitHubManageSettingsSyslogBuilder builder() {
        return new GitHubManageSettingsSyslogBuilder();
    }

    public static GitHubManageSettingsSyslogBuilder builder(final GitHubManageSettingsSyslog from) {
        return new GitHubManageSettingsSyslogBuilder()
                .enabled(from.enabled())
                .server(from.server())
                .protocolName(from.protocolName());
    }

    public GitHubManageSettingsSyslogBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubManageSettingsSyslogBuilder server(final String server) {
        this.server = server;
        return this;
    }

    public GitHubManageSettingsSyslogBuilder protocolName(final String protocolName) {
        this.protocolName = protocolName;
        return this;
    }

    public GitHubManageSettingsSyslog build() {
        return new GitHubManageSettingsSyslog(enabled, server, protocolName);
    }
}
