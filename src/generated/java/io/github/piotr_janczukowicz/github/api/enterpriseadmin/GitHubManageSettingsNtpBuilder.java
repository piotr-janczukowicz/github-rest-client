package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageSettingsNtpBuilder {

    private String primaryServer;
    private String secondaryServer;

    private GitHubManageSettingsNtpBuilder() {}

    public static GitHubManageSettingsNtpBuilder builder() {
        return new GitHubManageSettingsNtpBuilder();
    }

    public static GitHubManageSettingsNtpBuilder builder(final GitHubManageSettingsNtp from) {
        return new GitHubManageSettingsNtpBuilder()
                .primaryServer(from.primaryServer())
                .secondaryServer(from.secondaryServer());
    }

    public GitHubManageSettingsNtpBuilder primaryServer(final String primaryServer) {
        this.primaryServer = primaryServer;
        return this;
    }

    public GitHubManageSettingsNtpBuilder secondaryServer(final String secondaryServer) {
        this.secondaryServer = secondaryServer;
        return this;
    }

    public GitHubManageSettingsNtp build() {
        return new GitHubManageSettingsNtp(primaryServer, secondaryServer);
    }
}
