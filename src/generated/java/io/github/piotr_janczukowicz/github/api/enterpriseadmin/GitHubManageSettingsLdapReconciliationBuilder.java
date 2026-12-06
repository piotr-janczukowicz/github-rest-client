package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageSettingsLdapReconciliationBuilder {

    private String user;
    private String org;

    private GitHubManageSettingsLdapReconciliationBuilder() {}

    public static GitHubManageSettingsLdapReconciliationBuilder builder() {
        return new GitHubManageSettingsLdapReconciliationBuilder();
    }

    public static GitHubManageSettingsLdapReconciliationBuilder builder(final GitHubManageSettingsLdapReconciliation from) {
        return new GitHubManageSettingsLdapReconciliationBuilder()
                .user(from.user())
                .org(from.org());
    }

    public GitHubManageSettingsLdapReconciliationBuilder user(final String user) {
        this.user = user;
        return this;
    }

    public GitHubManageSettingsLdapReconciliationBuilder org(final String org) {
        this.org = org;
        return this;
    }

    public GitHubManageSettingsLdapReconciliation build() {
        return new GitHubManageSettingsLdapReconciliation(user, org);
    }
}
