package io.github.piotr_janczukowicz.github.api.pages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPagesHealthCheckDomainBuilder {

    private String host;
    private String uri;
    private String nameservers;
    private Boolean dnsResolves;
    private Boolean isProxied;
    private Boolean isCloudflareIp;
    private Boolean isFastlyIp;
    private Boolean isOldIpAddress;
    private Boolean isARecord;
    private Boolean hasCnameRecord;
    private Boolean hasMxRecordsPresent;
    private Boolean isValidDomain;
    private Boolean isApexDomain;
    private Boolean shouldBeARecord;
    private Boolean isCnameToGithubUserDomain;
    private Boolean isCnameToPagesDotGithubDotCom;
    private Boolean isCnameToFastly;
    private Boolean isPointedToGithubPagesIp;
    private Boolean isNonGithubPagesIpPresent;
    private Boolean isPagesDomain;
    private Boolean isServedByPages;
    private Boolean isValid;
    private String reason;
    private Boolean respondsToHttps;
    private Boolean enforcesHttps;
    private String httpsError;
    private Boolean isHttpsEligible;
    private String caaError;

    private GitHubPagesHealthCheckDomainBuilder() {}

    public static GitHubPagesHealthCheckDomainBuilder builder() {
        return new GitHubPagesHealthCheckDomainBuilder();
    }

    public static GitHubPagesHealthCheckDomainBuilder builder(final GitHubPagesHealthCheckDomain from) {
        return new GitHubPagesHealthCheckDomainBuilder()
                .host(from.host())
                .uri(from.uri())
                .nameservers(from.nameservers())
                .dnsResolves(from.dnsResolves())
                .isProxied(from.isProxied())
                .isCloudflareIp(from.isCloudflareIp())
                .isFastlyIp(from.isFastlyIp())
                .isOldIpAddress(from.isOldIpAddress())
                .isARecord(from.isARecord())
                .hasCnameRecord(from.hasCnameRecord())
                .hasMxRecordsPresent(from.hasMxRecordsPresent())
                .isValidDomain(from.isValidDomain())
                .isApexDomain(from.isApexDomain())
                .shouldBeARecord(from.shouldBeARecord())
                .isCnameToGithubUserDomain(from.isCnameToGithubUserDomain())
                .isCnameToPagesDotGithubDotCom(from.isCnameToPagesDotGithubDotCom())
                .isCnameToFastly(from.isCnameToFastly())
                .isPointedToGithubPagesIp(from.isPointedToGithubPagesIp())
                .isNonGithubPagesIpPresent(from.isNonGithubPagesIpPresent())
                .isPagesDomain(from.isPagesDomain())
                .isServedByPages(from.isServedByPages())
                .isValid(from.isValid())
                .reason(from.reason())
                .respondsToHttps(from.respondsToHttps())
                .enforcesHttps(from.enforcesHttps())
                .httpsError(from.httpsError())
                .isHttpsEligible(from.isHttpsEligible())
                .caaError(from.caaError());
    }

    public GitHubPagesHealthCheckDomainBuilder host(final String host) {
        this.host = host;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder uri(final String uri) {
        this.uri = uri;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder nameservers(final String nameservers) {
        this.nameservers = nameservers;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder dnsResolves(final Boolean dnsResolves) {
        this.dnsResolves = dnsResolves;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder isProxied(final Boolean isProxied) {
        this.isProxied = isProxied;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder isCloudflareIp(final Boolean isCloudflareIp) {
        this.isCloudflareIp = isCloudflareIp;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder isFastlyIp(final Boolean isFastlyIp) {
        this.isFastlyIp = isFastlyIp;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder isOldIpAddress(final Boolean isOldIpAddress) {
        this.isOldIpAddress = isOldIpAddress;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder isARecord(final Boolean isARecord) {
        this.isARecord = isARecord;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder hasCnameRecord(final Boolean hasCnameRecord) {
        this.hasCnameRecord = hasCnameRecord;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder hasMxRecordsPresent(final Boolean hasMxRecordsPresent) {
        this.hasMxRecordsPresent = hasMxRecordsPresent;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder isValidDomain(final Boolean isValidDomain) {
        this.isValidDomain = isValidDomain;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder isApexDomain(final Boolean isApexDomain) {
        this.isApexDomain = isApexDomain;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder shouldBeARecord(final Boolean shouldBeARecord) {
        this.shouldBeARecord = shouldBeARecord;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder isCnameToGithubUserDomain(final Boolean isCnameToGithubUserDomain) {
        this.isCnameToGithubUserDomain = isCnameToGithubUserDomain;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder isCnameToPagesDotGithubDotCom(final Boolean isCnameToPagesDotGithubDotCom) {
        this.isCnameToPagesDotGithubDotCom = isCnameToPagesDotGithubDotCom;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder isCnameToFastly(final Boolean isCnameToFastly) {
        this.isCnameToFastly = isCnameToFastly;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder isPointedToGithubPagesIp(final Boolean isPointedToGithubPagesIp) {
        this.isPointedToGithubPagesIp = isPointedToGithubPagesIp;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder isNonGithubPagesIpPresent(final Boolean isNonGithubPagesIpPresent) {
        this.isNonGithubPagesIpPresent = isNonGithubPagesIpPresent;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder isPagesDomain(final Boolean isPagesDomain) {
        this.isPagesDomain = isPagesDomain;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder isServedByPages(final Boolean isServedByPages) {
        this.isServedByPages = isServedByPages;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder isValid(final Boolean isValid) {
        this.isValid = isValid;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder respondsToHttps(final Boolean respondsToHttps) {
        this.respondsToHttps = respondsToHttps;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder enforcesHttps(final Boolean enforcesHttps) {
        this.enforcesHttps = enforcesHttps;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder httpsError(final String httpsError) {
        this.httpsError = httpsError;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder isHttpsEligible(final Boolean isHttpsEligible) {
        this.isHttpsEligible = isHttpsEligible;
        return this;
    }

    public GitHubPagesHealthCheckDomainBuilder caaError(final String caaError) {
        this.caaError = caaError;
        return this;
    }

    public GitHubPagesHealthCheckDomain build() {
        return new GitHubPagesHealthCheckDomain(host, uri, nameservers, dnsResolves, isProxied, isCloudflareIp, isFastlyIp, isOldIpAddress, isARecord, hasCnameRecord, hasMxRecordsPresent, isValidDomain, isApexDomain, shouldBeARecord, isCnameToGithubUserDomain, isCnameToPagesDotGithubDotCom, isCnameToFastly, isPointedToGithubPagesIp, isNonGithubPagesIpPresent, isPagesDomain, isServedByPages, isValid, reason, respondsToHttps, enforcesHttps, httpsError, isHttpsEligible, caaError);
    }
}
