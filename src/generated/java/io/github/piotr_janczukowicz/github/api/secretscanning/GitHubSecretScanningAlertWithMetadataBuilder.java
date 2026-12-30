package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubSecretScanningAlertWithMetadataBuilder {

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
    private List<GitHubSecretScanningAlertMetadata> metadata;

    private GitHubSecretScanningAlertWithMetadataBuilder() {}

    public static GitHubSecretScanningAlertWithMetadataBuilder builder() {
        return new GitHubSecretScanningAlertWithMetadataBuilder();
    }

    public static GitHubSecretScanningAlertWithMetadataBuilder builder(final GitHubSecretScanningAlertWithMetadata from) {
        return new GitHubSecretScanningAlertWithMetadataBuilder()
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
                .closureRequestReviewer(from.closureRequestReviewer())
                .metadata(from.metadata());
    }

    public GitHubSecretScanningAlertWithMetadataBuilder number(final Integer number) {
        this.number = number;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder locationsUrl(final String locationsUrl) {
        this.locationsUrl = locationsUrl;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder state(final GitHubSecretScanningAlertState state) {
        this.state = state;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder resolution(final GitHubSecretScanningAlertResolutionResponse resolution) {
        this.resolution = resolution;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder resolvedAt(final Instant resolvedAt) {
        this.resolvedAt = resolvedAt;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder resolvedBy(final GitHubSimpleUser resolvedBy) {
        this.resolvedBy = resolvedBy;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder resolutionComment(final String resolutionComment) {
        this.resolutionComment = resolutionComment;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder secretType(final String secretType) {
        this.secretType = secretType;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder secretTypeDisplayName(final String secretTypeDisplayName) {
        this.secretTypeDisplayName = secretTypeDisplayName;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder provider(final String provider) {
        this.provider = provider;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder providerSlug(final String providerSlug) {
        this.providerSlug = providerSlug;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder secret(final String secret) {
        this.secret = secret;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder pushProtectionBypassed(final Boolean pushProtectionBypassed) {
        this.pushProtectionBypassed = pushProtectionBypassed;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder pushProtectionBypassedBy(final GitHubSimpleUser pushProtectionBypassedBy) {
        this.pushProtectionBypassedBy = pushProtectionBypassedBy;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder pushProtectionBypassedAt(final Instant pushProtectionBypassedAt) {
        this.pushProtectionBypassedAt = pushProtectionBypassedAt;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder pushProtectionBypassRequestReviewer(final GitHubSimpleUser pushProtectionBypassRequestReviewer) {
        this.pushProtectionBypassRequestReviewer = pushProtectionBypassRequestReviewer;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder pushProtectionBypassRequestReviewerComment(final String pushProtectionBypassRequestReviewerComment) {
        this.pushProtectionBypassRequestReviewerComment = pushProtectionBypassRequestReviewerComment;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder pushProtectionBypassRequestComment(final String pushProtectionBypassRequestComment) {
        this.pushProtectionBypassRequestComment = pushProtectionBypassRequestComment;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder pushProtectionBypassRequestHtmlUrl(final String pushProtectionBypassRequestHtmlUrl) {
        this.pushProtectionBypassRequestHtmlUrl = pushProtectionBypassRequestHtmlUrl;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder validity(final GitHubSecretScanningAlertValidity validity) {
        this.validity = validity;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder publiclyLeaked(final Boolean publiclyLeaked) {
        this.publiclyLeaked = publiclyLeaked;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder multiRepo(final Boolean multiRepo) {
        this.multiRepo = multiRepo;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder isBase64Encoded(final Boolean isBase64Encoded) {
        this.isBase64Encoded = isBase64Encoded;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder firstLocationDetected(final GitHubSecretScanningFirstDetectedLocation firstLocationDetected) {
        this.firstLocationDetected = firstLocationDetected;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder hasMoreLocations(final Boolean hasMoreLocations) {
        this.hasMoreLocations = hasMoreLocations;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder assignedTo(final GitHubSimpleUser assignedTo) {
        this.assignedTo = assignedTo;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder closureRequestComment(final String closureRequestComment) {
        this.closureRequestComment = closureRequestComment;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder closureRequestReviewerComment(final String closureRequestReviewerComment) {
        this.closureRequestReviewerComment = closureRequestReviewerComment;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder closureRequestReviewer(final GitHubSimpleUser closureRequestReviewer) {
        this.closureRequestReviewer = closureRequestReviewer;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadataBuilder metadata(final List<GitHubSecretScanningAlertMetadata> metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubSecretScanningAlertWithMetadata build() {
        return new GitHubSecretScanningAlertWithMetadata(number, createdAt, updatedAt, url, htmlUrl, locationsUrl, state, resolution, resolvedAt, resolvedBy, resolutionComment, secretType, secretTypeDisplayName, provider, providerSlug, secret, pushProtectionBypassed, pushProtectionBypassedBy, pushProtectionBypassedAt, pushProtectionBypassRequestReviewer, pushProtectionBypassRequestReviewerComment, pushProtectionBypassRequestComment, pushProtectionBypassRequestHtmlUrl, validity, publiclyLeaked, multiRepo, isBase64Encoded, firstLocationDetected, hasMoreLocations, assignedTo, closureRequestComment, closureRequestReviewerComment, closureRequestReviewer, metadata);
    }
}
