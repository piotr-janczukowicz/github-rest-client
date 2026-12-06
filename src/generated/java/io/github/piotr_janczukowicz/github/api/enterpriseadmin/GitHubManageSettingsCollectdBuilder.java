package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageSettingsCollectdBuilder {

    private Boolean enabled;
    private String server;
    private Integer port;
    private String encryption;
    private String username;
    private String password;

    private GitHubManageSettingsCollectdBuilder() {}

    public static GitHubManageSettingsCollectdBuilder builder() {
        return new GitHubManageSettingsCollectdBuilder();
    }

    public static GitHubManageSettingsCollectdBuilder builder(final GitHubManageSettingsCollectd from) {
        return new GitHubManageSettingsCollectdBuilder()
                .enabled(from.enabled())
                .server(from.server())
                .port(from.port())
                .encryption(from.encryption())
                .username(from.username())
                .password(from.password());
    }

    public GitHubManageSettingsCollectdBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubManageSettingsCollectdBuilder server(final String server) {
        this.server = server;
        return this;
    }

    public GitHubManageSettingsCollectdBuilder port(final Integer port) {
        this.port = port;
        return this;
    }

    public GitHubManageSettingsCollectdBuilder encryption(final String encryption) {
        this.encryption = encryption;
        return this;
    }

    public GitHubManageSettingsCollectdBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitHubManageSettingsCollectdBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitHubManageSettingsCollectd build() {
        return new GitHubManageSettingsCollectd(enabled, server, port, encryption, username, password);
    }
}
