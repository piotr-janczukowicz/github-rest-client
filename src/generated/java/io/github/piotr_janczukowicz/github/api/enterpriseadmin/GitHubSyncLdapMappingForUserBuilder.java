package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSyncLdapMappingForUserBuilder {

    private String status;

    private GitHubSyncLdapMappingForUserBuilder() {}

    public static GitHubSyncLdapMappingForUserBuilder builder() {
        return new GitHubSyncLdapMappingForUserBuilder();
    }

    public static GitHubSyncLdapMappingForUserBuilder builder(final GitHubSyncLdapMappingForUser from) {
        return new GitHubSyncLdapMappingForUserBuilder()
                .status(from.status());
    }

    public GitHubSyncLdapMappingForUserBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubSyncLdapMappingForUser build() {
        return new GitHubSyncLdapMappingForUser(status);
    }
}
