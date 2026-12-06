package io.github.piotr_janczukowicz.github.api.pages;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubPagesSiteBuilder {

    private String url;
    private GitHubPagesSiteStatus status;
    private String cname;
    private GitHubPagesProtectedDomainState protectedDomainState;
    private Instant pendingDomainUnverifiedAt;
    private boolean custom404;
    private String htmlUrl;
    private GitHubPagesBuildType buildType;
    private GitHubPagesSource source;
    private boolean isPublic;
    private GitHubPagesHttpsCertificate httpsCertificate;
    private Boolean httpsEnforced;

    private GitHubPagesSiteBuilder() {}

    public static GitHubPagesSiteBuilder builder() {
        return new GitHubPagesSiteBuilder();
    }

    public static GitHubPagesSiteBuilder builder(final GitHubPagesSite from) {
        return new GitHubPagesSiteBuilder()
                .url(from.url())
                .status(from.status())
                .cname(from.cname())
                .protectedDomainState(from.protectedDomainState())
                .pendingDomainUnverifiedAt(from.pendingDomainUnverifiedAt())
                .custom404(from.custom404())
                .htmlUrl(from.htmlUrl())
                .buildType(from.buildType())
                .source(from.source())
                .isPublic(from.isPublic())
                .httpsCertificate(from.httpsCertificate())
                .httpsEnforced(from.httpsEnforced());
    }

    public GitHubPagesSiteBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPagesSiteBuilder status(final GitHubPagesSiteStatus status) {
        this.status = status;
        return this;
    }

    public GitHubPagesSiteBuilder cname(final String cname) {
        this.cname = cname;
        return this;
    }

    public GitHubPagesSiteBuilder protectedDomainState(final GitHubPagesProtectedDomainState protectedDomainState) {
        this.protectedDomainState = protectedDomainState;
        return this;
    }

    public GitHubPagesSiteBuilder pendingDomainUnverifiedAt(final Instant pendingDomainUnverifiedAt) {
        this.pendingDomainUnverifiedAt = pendingDomainUnverifiedAt;
        return this;
    }

    public GitHubPagesSiteBuilder custom404(final boolean custom404) {
        this.custom404 = custom404;
        return this;
    }

    public GitHubPagesSiteBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubPagesSiteBuilder buildType(final GitHubPagesBuildType buildType) {
        this.buildType = buildType;
        return this;
    }

    public GitHubPagesSiteBuilder source(final GitHubPagesSource source) {
        this.source = source;
        return this;
    }

    public GitHubPagesSiteBuilder isPublic(final boolean isPublic) {
        this.isPublic = isPublic;
        return this;
    }

    public GitHubPagesSiteBuilder httpsCertificate(final GitHubPagesHttpsCertificate httpsCertificate) {
        this.httpsCertificate = httpsCertificate;
        return this;
    }

    public GitHubPagesSiteBuilder httpsEnforced(final Boolean httpsEnforced) {
        this.httpsEnforced = httpsEnforced;
        return this;
    }

    public GitHubPagesSite build() {
        return new GitHubPagesSite(url, status, cname, protectedDomainState, pendingDomainUnverifiedAt, custom404, htmlUrl, buildType, source, isPublic, httpsCertificate, httpsEnforced);
    }
}
