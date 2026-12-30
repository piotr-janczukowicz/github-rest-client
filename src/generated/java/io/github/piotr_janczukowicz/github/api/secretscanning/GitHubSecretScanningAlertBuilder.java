package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubSecretScanningAlertBuilder {

    private Integer number;
    private Instant createdAt;
    private Instant updatedAt;
    private String url;
    private String htmlUrl;
    private String locationsUrl;
    private GitHubSecretScanningAlertState state;
    private GitHubSecretScanningAlertResolutionResponse resolution;
    private Instant resolvedAt;
    private GitHubSimpleUser resolvedBy;
    private String resolutionComment;
    private String secretType;
    private String secretTypeDisplayName;
    private String provider;
    private String providerSlug;
    private String secret;
    private Boolean pushProtectionBypassed;
    private GitHubSimpleUser pushProtectionBypassedBy;
    private Instant pushProtectionBypassedAt;
    private GitHubSimpleUser pushProtectionBypassRequestReviewer;
    private String pushProtectionBypassRequestReviewerComment;
    private String pushProtectionBypassRequestComment;
    private String pushProtectionBypassRequestHtmlUrl;
    private GitHubSecretScanningAlertValidity validity;
    private Boolean publiclyLeaked;
    private Boolean multiRepo;
    private Boolean isBase64Encoded;
    private GitHubSecretScanningFirstDetectedLocation firstLocationDetected;
    private Boolean hasMoreLocations;
    private GitHubSimpleUser assignedTo;
    private String closureRequestComment;
    private String closureRequestReviewerComment;
    private GitHubSimpleUser closureRequestReviewer;

    private GitHubSecretScanningAlertBuilder() {}

    public static GitHubSecretScanningAlertBuilder builder() {
        return new GitHubSecretScanningAlertBuilder();
    }

    public static GitHubSecretScanningAlertBuilder builder(final GitHubSecretScanningAlert from) {
        return new GitHubSecretScanningAlertBuilder()
                .number(from.number())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .locationsUrl(from.locationsUrl())
                .state(from.state())
                .resolution(from.resolution())
                .resolvedAt(from.resolvedAt())
                .resolvedBy(from.resolvedBy())
                .resolutionComment(from.resolutionComment())
                .secretType(from.secretType())
                .secretTypeDisplayName(from.secretTypeDisplayName())
                .provider(from.provider())
                .providerSlug(from.providerSlug())
                .secret(from.secret())
                .pushProtectionBypassed(from.pushProtectionBypassed())
                .pushProtectionBypassedBy(from.pushProtectionBypassedBy())
                .pushProtectionBypassedAt(from.pushProtectionBypassedAt())
                .pushProtectionBypassRequestReviewer(from.pushProtectionBypassRequestReviewer())
                .pushProtectionBypassRequestReviewerComment(from.pushProtectionBypassRequestReviewerComment())
                .pushProtectionBypassRequestComment(from.pushProtectionBypassRequestComment())
                .pushProtectionBypassRequestHtmlUrl(from.pushProtectionBypassRequestHtmlUrl())
                .validity(from.validity())
                .publiclyLeaked(from.publiclyLeaked())
                .multiRepo(from.multiRepo())
                .isBase64Encoded(from.isBase64Encoded())
                .firstLocationDetected(from.firstLocationDetected())
                .hasMoreLocations(from.hasMoreLocations())
                .assignedTo(from.assignedTo())
                .closureRequestComment(from.closureRequestComment())
                .closureRequestReviewerComment(from.closureRequestReviewerComment())
                .closureRequestReviewer(from.closureRequestReviewer());
    }

    public GitHubSecretScanningAlertBuilder number(final Integer number) {
        this.number = number;
        return this;
    }

    public GitHubSecretScanningAlertBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubSecretScanningAlertBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubSecretScanningAlertBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubSecretScanningAlertBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubSecretScanningAlertBuilder locationsUrl(final String locationsUrl) {
        this.locationsUrl = locationsUrl;
        return this;
    }

    public GitHubSecretScanningAlertBuilder state(final GitHubSecretScanningAlertState state) {
        this.state = state;
        return this;
    }

    public GitHubSecretScanningAlertBuilder resolution(final GitHubSecretScanningAlertResolutionResponse resolution) {
        this.resolution = resolution;
        return this;
    }

    public GitHubSecretScanningAlertBuilder resolvedAt(final Instant resolvedAt) {
        this.resolvedAt = resolvedAt;
        return this;
    }

    public GitHubSecretScanningAlertBuilder resolvedBy(final GitHubSimpleUser resolvedBy) {
        this.resolvedBy = resolvedBy;
        return this;
    }

    public GitHubSecretScanningAlertBuilder resolutionComment(final String resolutionComment) {
        this.resolutionComment = resolutionComment;
        return this;
    }

    public GitHubSecretScanningAlertBuilder secretType(final String secretType) {
        this.secretType = secretType;
        return this;
    }

    public GitHubSecretScanningAlertBuilder secretTypeDisplayName(final String secretTypeDisplayName) {
        this.secretTypeDisplayName = secretTypeDisplayName;
        return this;
    }

    public GitHubSecretScanningAlertBuilder provider(final String provider) {
        this.provider = provider;
        return this;
    }

    public GitHubSecretScanningAlertBuilder providerSlug(final String providerSlug) {
        this.providerSlug = providerSlug;
        return this;
    }

    public GitHubSecretScanningAlertBuilder secret(final String secret) {
        this.secret = secret;
        return this;
    }

    public GitHubSecretScanningAlertBuilder pushProtectionBypassed(final Boolean pushProtectionBypassed) {
        this.pushProtectionBypassed = pushProtectionBypassed;
        return this;
    }

    public GitHubSecretScanningAlertBuilder pushProtectionBypassedBy(final GitHubSimpleUser pushProtectionBypassedBy) {
        this.pushProtectionBypassedBy = pushProtectionBypassedBy;
        return this;
    }

    public GitHubSecretScanningAlertBuilder pushProtectionBypassedAt(final Instant pushProtectionBypassedAt) {
        this.pushProtectionBypassedAt = pushProtectionBypassedAt;
        return this;
    }

    public GitHubSecretScanningAlertBuilder pushProtectionBypassRequestReviewer(final GitHubSimpleUser pushProtectionBypassRequestReviewer) {
        this.pushProtectionBypassRequestReviewer = pushProtectionBypassRequestReviewer;
        return this;
    }

    public GitHubSecretScanningAlertBuilder pushProtectionBypassRequestReviewerComment(final String pushProtectionBypassRequestReviewerComment) {
        this.pushProtectionBypassRequestReviewerComment = pushProtectionBypassRequestReviewerComment;
        return this;
    }

    public GitHubSecretScanningAlertBuilder pushProtectionBypassRequestComment(final String pushProtectionBypassRequestComment) {
        this.pushProtectionBypassRequestComment = pushProtectionBypassRequestComment;
        return this;
    }

    public GitHubSecretScanningAlertBuilder pushProtectionBypassRequestHtmlUrl(final String pushProtectionBypassRequestHtmlUrl) {
        this.pushProtectionBypassRequestHtmlUrl = pushProtectionBypassRequestHtmlUrl;
        return this;
    }

    public GitHubSecretScanningAlertBuilder validity(final GitHubSecretScanningAlertValidity validity) {
        this.validity = validity;
        return this;
    }

    public GitHubSecretScanningAlertBuilder publiclyLeaked(final Boolean publiclyLeaked) {
        this.publiclyLeaked = publiclyLeaked;
        return this;
    }

    public GitHubSecretScanningAlertBuilder multiRepo(final Boolean multiRepo) {
        this.multiRepo = multiRepo;
        return this;
    }

    public GitHubSecretScanningAlertBuilder isBase64Encoded(final Boolean isBase64Encoded) {
        this.isBase64Encoded = isBase64Encoded;
        return this;
    }

    public GitHubSecretScanningAlertBuilder firstLocationDetected(final GitHubSecretScanningFirstDetectedLocation firstLocationDetected) {
        this.firstLocationDetected = firstLocationDetected;
        return this;
    }

    public GitHubSecretScanningAlertBuilder hasMoreLocations(final Boolean hasMoreLocations) {
        this.hasMoreLocations = hasMoreLocations;
        return this;
    }

    public GitHubSecretScanningAlertBuilder assignedTo(final GitHubSimpleUser assignedTo) {
        this.assignedTo = assignedTo;
        return this;
    }

    public GitHubSecretScanningAlertBuilder closureRequestComment(final String closureRequestComment) {
        this.closureRequestComment = closureRequestComment;
        return this;
    }

    public GitHubSecretScanningAlertBuilder closureRequestReviewerComment(final String closureRequestReviewerComment) {
        this.closureRequestReviewerComment = closureRequestReviewerComment;
        return this;
    }

    public GitHubSecretScanningAlertBuilder closureRequestReviewer(final GitHubSimpleUser closureRequestReviewer) {
        this.closureRequestReviewer = closureRequestReviewer;
        return this;
    }

    public GitHubSecretScanningAlert build() {
        return new GitHubSecretScanningAlert(number, createdAt, updatedAt, url, htmlUrl, locationsUrl, state, resolution, resolvedAt, resolvedBy, resolutionComment, secretType, secretTypeDisplayName, provider, providerSlug, secret, pushProtectionBypassed, pushProtectionBypassedBy, pushProtectionBypassedAt, pushProtectionBypassRequestReviewer, pushProtectionBypassRequestReviewerComment, pushProtectionBypassRequestComment, pushProtectionBypassRequestHtmlUrl, validity, publiclyLeaked, multiRepo, isBase64Encoded, firstLocationDetected, hasMoreLocations, assignedTo, closureRequestComment, closureRequestReviewerComment, closureRequestReviewer);
    }
}
