package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageSettingsBuilder {

    private Boolean privateMode;
    private Boolean publicPages;
    private Boolean subdomainIsolation;
    private Boolean signupEnabled;
    private String githubHostname;
    private String identiconsHost;
    private String httpProxy;
    private String authMode;
    private Boolean expireSessions;
    private String adminPassword;
    private Long configurationId;
    private Integer configurationRunCount;
    private GitHubManageSettingsAvatar avatar;
    private GitHubManageSettingsCustomer customer;
    private GitHubManageSettingsLicense license;
    private GitHubManageSettingsGithubSsl githubSsl;
    private GitHubManageSettingsLdap ldap;
    private GitHubManageSettingsCas cas;
    private GitHubManageSettingsSaml saml;
    private GitHubManageSettingsGithubOauth githubOauth;
    private GitHubManageSettingsSmtp smtp;
    private GitHubManageSettingsNtp ntp;
    private String timezone;
    private GitHubManageSettingsSnmp snmp;
    private GitHubManageSettingsSyslog syslog;
    private String assets;
    private GitHubManageSettingsPages pages;
    private GitHubManageSettingsCollectd collectd;
    private GitHubManageSettingsMapping mapping;
    private String loadBalancer;
    private GitHubManageSettingsPrometheus prometheus;

    private GitHubManageSettingsBuilder() {}

    public static GitHubManageSettingsBuilder builder() {
        return new GitHubManageSettingsBuilder();
    }

    public static GitHubManageSettingsBuilder builder(final GitHubManageSettings from) {
        return new GitHubManageSettingsBuilder()
                .privateMode(from.privateMode())
                .publicPages(from.publicPages())
                .subdomainIsolation(from.subdomainIsolation())
                .signupEnabled(from.signupEnabled())
                .githubHostname(from.githubHostname())
                .identiconsHost(from.identiconsHost())
                .httpProxy(from.httpProxy())
                .authMode(from.authMode())
                .expireSessions(from.expireSessions())
                .adminPassword(from.adminPassword())
                .configurationId(from.configurationId())
                .configurationRunCount(from.configurationRunCount())
                .avatar(from.avatar())
                .customer(from.customer())
                .license(from.license())
                .githubSsl(from.githubSsl())
                .ldap(from.ldap())
                .cas(from.cas())
                .saml(from.saml())
                .githubOauth(from.githubOauth())
                .smtp(from.smtp())
                .ntp(from.ntp())
                .timezone(from.timezone())
                .snmp(from.snmp())
                .syslog(from.syslog())
                .assets(from.assets())
                .pages(from.pages())
                .collectd(from.collectd())
                .mapping(from.mapping())
                .loadBalancer(from.loadBalancer())
                .prometheus(from.prometheus());
    }

    public GitHubManageSettingsBuilder privateMode(final Boolean privateMode) {
        this.privateMode = privateMode;
        return this;
    }

    public GitHubManageSettingsBuilder publicPages(final Boolean publicPages) {
        this.publicPages = publicPages;
        return this;
    }

    public GitHubManageSettingsBuilder subdomainIsolation(final Boolean subdomainIsolation) {
        this.subdomainIsolation = subdomainIsolation;
        return this;
    }

    public GitHubManageSettingsBuilder signupEnabled(final Boolean signupEnabled) {
        this.signupEnabled = signupEnabled;
        return this;
    }

    public GitHubManageSettingsBuilder githubHostname(final String githubHostname) {
        this.githubHostname = githubHostname;
        return this;
    }

    public GitHubManageSettingsBuilder identiconsHost(final String identiconsHost) {
        this.identiconsHost = identiconsHost;
        return this;
    }

    public GitHubManageSettingsBuilder httpProxy(final String httpProxy) {
        this.httpProxy = httpProxy;
        return this;
    }

    public GitHubManageSettingsBuilder authMode(final String authMode) {
        this.authMode = authMode;
        return this;
    }

    public GitHubManageSettingsBuilder expireSessions(final Boolean expireSessions) {
        this.expireSessions = expireSessions;
        return this;
    }

    public GitHubManageSettingsBuilder adminPassword(final String adminPassword) {
        this.adminPassword = adminPassword;
        return this;
    }

    public GitHubManageSettingsBuilder configurationId(final Long configurationId) {
        this.configurationId = configurationId;
        return this;
    }

    public GitHubManageSettingsBuilder configurationRunCount(final Integer configurationRunCount) {
        this.configurationRunCount = configurationRunCount;
        return this;
    }

    public GitHubManageSettingsBuilder avatar(final GitHubManageSettingsAvatar avatar) {
        this.avatar = avatar;
        return this;
    }

    public GitHubManageSettingsBuilder customer(final GitHubManageSettingsCustomer customer) {
        this.customer = customer;
        return this;
    }

    public GitHubManageSettingsBuilder license(final GitHubManageSettingsLicense license) {
        this.license = license;
        return this;
    }

    public GitHubManageSettingsBuilder githubSsl(final GitHubManageSettingsGithubSsl githubSsl) {
        this.githubSsl = githubSsl;
        return this;
    }

    public GitHubManageSettingsBuilder ldap(final GitHubManageSettingsLdap ldap) {
        this.ldap = ldap;
        return this;
    }

    public GitHubManageSettingsBuilder cas(final GitHubManageSettingsCas cas) {
        this.cas = cas;
        return this;
    }

    public GitHubManageSettingsBuilder saml(final GitHubManageSettingsSaml saml) {
        this.saml = saml;
        return this;
    }

    public GitHubManageSettingsBuilder githubOauth(final GitHubManageSettingsGithubOauth githubOauth) {
        this.githubOauth = githubOauth;
        return this;
    }

    public GitHubManageSettingsBuilder smtp(final GitHubManageSettingsSmtp smtp) {
        this.smtp = smtp;
        return this;
    }

    public GitHubManageSettingsBuilder ntp(final GitHubManageSettingsNtp ntp) {
        this.ntp = ntp;
        return this;
    }

    public GitHubManageSettingsBuilder timezone(final String timezone) {
        this.timezone = timezone;
        return this;
    }

    public GitHubManageSettingsBuilder snmp(final GitHubManageSettingsSnmp snmp) {
        this.snmp = snmp;
        return this;
    }

    public GitHubManageSettingsBuilder syslog(final GitHubManageSettingsSyslog syslog) {
        this.syslog = syslog;
        return this;
    }

    public GitHubManageSettingsBuilder assets(final String assets) {
        this.assets = assets;
        return this;
    }

    public GitHubManageSettingsBuilder pages(final GitHubManageSettingsPages pages) {
        this.pages = pages;
        return this;
    }

    public GitHubManageSettingsBuilder collectd(final GitHubManageSettingsCollectd collectd) {
        this.collectd = collectd;
        return this;
    }

    public GitHubManageSettingsBuilder mapping(final GitHubManageSettingsMapping mapping) {
        this.mapping = mapping;
        return this;
    }

    public GitHubManageSettingsBuilder loadBalancer(final String loadBalancer) {
        this.loadBalancer = loadBalancer;
        return this;
    }

    public GitHubManageSettingsBuilder prometheus(final GitHubManageSettingsPrometheus prometheus) {
        this.prometheus = prometheus;
        return this;
    }

    public GitHubManageSettings build() {
        return new GitHubManageSettings(privateMode, publicPages, subdomainIsolation, signupEnabled, githubHostname, identiconsHost, httpProxy, authMode, expireSessions, adminPassword, configurationId, configurationRunCount, avatar, customer, license, githubSsl, ldap, cas, saml, githubOauth, smtp, ntp, timezone, snmp, syslog, assets, pages, collectd, mapping, loadBalancer, prometheus);
    }
}
