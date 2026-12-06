package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageSettingsLdapProfileBuilder {

    private String uid;
    private String name;
    private String mail;
    private String key;

    private GitHubManageSettingsLdapProfileBuilder() {}

    public static GitHubManageSettingsLdapProfileBuilder builder() {
        return new GitHubManageSettingsLdapProfileBuilder();
    }

    public static GitHubManageSettingsLdapProfileBuilder builder(final GitHubManageSettingsLdapProfile from) {
        return new GitHubManageSettingsLdapProfileBuilder()
                .uid(from.uid())
                .name(from.name())
                .mail(from.mail())
                .key(from.key());
    }

    public GitHubManageSettingsLdapProfileBuilder uid(final String uid) {
        this.uid = uid;
        return this;
    }

    public GitHubManageSettingsLdapProfileBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubManageSettingsLdapProfileBuilder mail(final String mail) {
        this.mail = mail;
        return this;
    }

    public GitHubManageSettingsLdapProfileBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubManageSettingsLdapProfile build() {
        return new GitHubManageSettingsLdapProfile(uid, name, mail, key);
    }
}
