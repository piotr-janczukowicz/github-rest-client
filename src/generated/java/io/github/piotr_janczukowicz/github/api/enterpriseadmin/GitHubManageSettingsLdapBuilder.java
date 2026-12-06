package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubManageSettingsLdapBuilder {

    private String host;
    private Integer port;
    private List<String> base;
    private String uid;
    private String bindDn;
    private String password;
    private String method;
    private String searchStrategy;
    private List<String> userGroups;
    private String adminGroup;
    private Boolean virtualAttributeEnabled;
    private Boolean recursiveGroupSearch;
    private Boolean posixSupport;
    private Boolean userSyncEmails;
    private Boolean userSyncKeys;
    private Integer userSyncInterval;
    private Integer teamSyncInterval;
    private Boolean syncEnabled;
    private GitHubManageSettingsLdapReconciliation reconciliation;
    private GitHubManageSettingsLdapProfile profile;

    private GitHubManageSettingsLdapBuilder() {}

    public static GitHubManageSettingsLdapBuilder builder() {
        return new GitHubManageSettingsLdapBuilder();
    }

    public static GitHubManageSettingsLdapBuilder builder(final GitHubManageSettingsLdap from) {
        return new GitHubManageSettingsLdapBuilder()
                .host(from.host())
                .port(from.port())
                .base(from.base())
                .uid(from.uid())
                .bindDn(from.bindDn())
                .password(from.password())
                .method(from.method())
                .searchStrategy(from.searchStrategy())
                .userGroups(from.userGroups())
                .adminGroup(from.adminGroup())
                .virtualAttributeEnabled(from.virtualAttributeEnabled())
                .recursiveGroupSearch(from.recursiveGroupSearch())
                .posixSupport(from.posixSupport())
                .userSyncEmails(from.userSyncEmails())
                .userSyncKeys(from.userSyncKeys())
                .userSyncInterval(from.userSyncInterval())
                .teamSyncInterval(from.teamSyncInterval())
                .syncEnabled(from.syncEnabled())
                .reconciliation(from.reconciliation())
                .profile(from.profile());
    }

    public GitHubManageSettingsLdapBuilder host(final String host) {
        this.host = host;
        return this;
    }

    public GitHubManageSettingsLdapBuilder port(final Integer port) {
        this.port = port;
        return this;
    }

    public GitHubManageSettingsLdapBuilder base(final List<String> base) {
        this.base = base;
        return this;
    }

    public GitHubManageSettingsLdapBuilder uid(final String uid) {
        this.uid = uid;
        return this;
    }

    public GitHubManageSettingsLdapBuilder bindDn(final String bindDn) {
        this.bindDn = bindDn;
        return this;
    }

    public GitHubManageSettingsLdapBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitHubManageSettingsLdapBuilder method(final String method) {
        this.method = method;
        return this;
    }

    public GitHubManageSettingsLdapBuilder searchStrategy(final String searchStrategy) {
        this.searchStrategy = searchStrategy;
        return this;
    }

    public GitHubManageSettingsLdapBuilder userGroups(final List<String> userGroups) {
        this.userGroups = userGroups;
        return this;
    }

    public GitHubManageSettingsLdapBuilder adminGroup(final String adminGroup) {
        this.adminGroup = adminGroup;
        return this;
    }

    public GitHubManageSettingsLdapBuilder virtualAttributeEnabled(final Boolean virtualAttributeEnabled) {
        this.virtualAttributeEnabled = virtualAttributeEnabled;
        return this;
    }

    public GitHubManageSettingsLdapBuilder recursiveGroupSearch(final Boolean recursiveGroupSearch) {
        this.recursiveGroupSearch = recursiveGroupSearch;
        return this;
    }

    public GitHubManageSettingsLdapBuilder posixSupport(final Boolean posixSupport) {
        this.posixSupport = posixSupport;
        return this;
    }

    public GitHubManageSettingsLdapBuilder userSyncEmails(final Boolean userSyncEmails) {
        this.userSyncEmails = userSyncEmails;
        return this;
    }

    public GitHubManageSettingsLdapBuilder userSyncKeys(final Boolean userSyncKeys) {
        this.userSyncKeys = userSyncKeys;
        return this;
    }

    public GitHubManageSettingsLdapBuilder userSyncInterval(final Integer userSyncInterval) {
        this.userSyncInterval = userSyncInterval;
        return this;
    }

    public GitHubManageSettingsLdapBuilder teamSyncInterval(final Integer teamSyncInterval) {
        this.teamSyncInterval = teamSyncInterval;
        return this;
    }

    public GitHubManageSettingsLdapBuilder syncEnabled(final Boolean syncEnabled) {
        this.syncEnabled = syncEnabled;
        return this;
    }

    public GitHubManageSettingsLdapBuilder reconciliation(final GitHubManageSettingsLdapReconciliation reconciliation) {
        this.reconciliation = reconciliation;
        return this;
    }

    public GitHubManageSettingsLdapBuilder profile(final GitHubManageSettingsLdapProfile profile) {
        this.profile = profile;
        return this;
    }

    public GitHubManageSettingsLdap build() {
        return new GitHubManageSettingsLdap(host, port, base, uid, bindDn, password, method, searchStrategy, userGroups, adminGroup, virtualAttributeEnabled, recursiveGroupSearch, posixSupport, userSyncEmails, userSyncKeys, userSyncInterval, teamSyncInterval, syncEnabled, reconciliation, profile);
    }
}
