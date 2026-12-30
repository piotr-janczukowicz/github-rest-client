package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubOrganizationSecretScanningAlertBuilder {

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
    private String secretType;
    private String secretTypeDisplayName;
    private String provider;
    private String providerSlug;
    private String secret;
    private GitHubSimpleRepository repository;
    private Boolean pushProtectionBypassed;
    private GitHubSimpleUser pushProtectionBypassedBy;
    private Instant pushProtectionBypassedAt;
    private GitHubSimpleUser pushProtectionBypassRequestReviewer;
    private String pushProtectionBypassRequestReviewerComment;
    private String pushProtectionBypassRequestComment;
    private String pushProtectionBypassRequestHtmlUrl;
    private String resolutionComment;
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

    private GitHubOrganizationSecretScanningAlertBuilder() {}

    public static GitHubOrganizationSecretScanningAlertBuilder builder() {
        return new GitHubOrganizationSecretScanningAlertBuilder();
    }

    public static GitHubOrganizationSecretScanningAlertBuilder builder(final GitHubOrganizationSecretScanningAlert from) {
        return new GitHubOrganizationSecretScanningAlertBuilder()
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
                .secretType(from.secretType())
                .secretTypeDisplayName(from.secretTypeDisplayName())
                .provider(from.provider())
                .providerSlug(from.providerSlug())
                .secret(from.secret())
                .repository(from.repository())
                .pushProtectionBypassed(from.pushProtectionBypassed())
                .pushProtectionBypassedBy(from.pushProtectionBypassedBy())
                .pushProtectionBypassedAt(from.pushProtectionBypassedAt())
                .pushProtectionBypassRequestReviewer(from.pushProtectionBypassRequestReviewer())
                .pushProtectionBypassRequestReviewerComment(from.pushProtectionBypassRequestReviewerComment())
                .pushProtectionBypassRequestComment(from.pushProtectionBypassRequestComment())
                .pushProtectionBypassRequestHtmlUrl(from.pushProtectionBypassRequestHtmlUrl())
                .resolutionComment(from.resolutionComment())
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

    public GitHubOrganizationSecretScanningAlertBuilder number(final Integer number) {
        this.number = number;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder locationsUrl(final String locationsUrl) {
        this.locationsUrl = locationsUrl;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder state(final GitHubSecretScanningAlertState state) {
        this.state = state;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder resolution(final GitHubSecretScanningAlertResolutionResponse resolution) {
        this.resolution = resolution;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder resolvedAt(final Instant resolvedAt) {
        this.resolvedAt = resolvedAt;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder resolvedBy(final GitHubSimpleUser resolvedBy) {
        this.resolvedBy = resolvedBy;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder secretType(final String secretType) {
        this.secretType = secretType;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder secretTypeDisplayName(final String secretTypeDisplayName) {
        this.secretTypeDisplayName = secretTypeDisplayName;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder provider(final String provider) {
        this.provider = provider;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder providerSlug(final String providerSlug) {
        this.providerSlug = providerSlug;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder secret(final String secret) {
        this.secret = secret;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder repository(final GitHubSimpleRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder pushProtectionBypassed(final Boolean pushProtectionBypassed) {
        this.pushProtectionBypassed = pushProtectionBypassed;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder pushProtectionBypassedBy(final GitHubSimpleUser pushProtectionBypassedBy) {
        this.pushProtectionBypassedBy = pushProtectionBypassedBy;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder pushProtectionBypassedAt(final Instant pushProtectionBypassedAt) {
        this.pushProtectionBypassedAt = pushProtectionBypassedAt;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder pushProtectionBypassRequestReviewer(final GitHubSimpleUser pushProtectionBypassRequestReviewer) {
        this.pushProtectionBypassRequestReviewer = pushProtectionBypassRequestReviewer;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder pushProtectionBypassRequestReviewerComment(final String pushProtectionBypassRequestReviewerComment) {
        this.pushProtectionBypassRequestReviewerComment = pushProtectionBypassRequestReviewerComment;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder pushProtectionBypassRequestComment(final String pushProtectionBypassRequestComment) {
        this.pushProtectionBypassRequestComment = pushProtectionBypassRequestComment;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder pushProtectionBypassRequestHtmlUrl(final String pushProtectionBypassRequestHtmlUrl) {
        this.pushProtectionBypassRequestHtmlUrl = pushProtectionBypassRequestHtmlUrl;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder resolutionComment(final String resolutionComment) {
        this.resolutionComment = resolutionComment;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder validity(final GitHubSecretScanningAlertValidity validity) {
        this.validity = validity;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder publiclyLeaked(final Boolean publiclyLeaked) {
        this.publiclyLeaked = publiclyLeaked;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder multiRepo(final Boolean multiRepo) {
        this.multiRepo = multiRepo;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder isBase64Encoded(final Boolean isBase64Encoded) {
        this.isBase64Encoded = isBase64Encoded;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder firstLocationDetected(final GitHubSecretScanningFirstDetectedLocation firstLocationDetected) {
        this.firstLocationDetected = firstLocationDetected;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder hasMoreLocations(final Boolean hasMoreLocations) {
        this.hasMoreLocations = hasMoreLocations;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder assignedTo(final GitHubSimpleUser assignedTo) {
        this.assignedTo = assignedTo;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder closureRequestComment(final String closureRequestComment) {
        this.closureRequestComment = closureRequestComment;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder closureRequestReviewerComment(final String closureRequestReviewerComment) {
        this.closureRequestReviewerComment = closureRequestReviewerComment;
        return this;
    }

    public GitHubOrganizationSecretScanningAlertBuilder closureRequestReviewer(final GitHubSimpleUser closureRequestReviewer) {
        this.closureRequestReviewer = closureRequestReviewer;
        return this;
    }

    public GitHubOrganizationSecretScanningAlert build() {
        return new GitHubOrganizationSecretScanningAlert(number, createdAt, updatedAt, url, htmlUrl, locationsUrl, state, resolution, resolvedAt, resolvedBy, secretType, secretTypeDisplayName, provider, providerSlug, secret, repository, pushProtectionBypassed, pushProtectionBypassedBy, pushProtectionBypassedAt, pushProtectionBypassRequestReviewer, pushProtectionBypassRequestReviewerComment, pushProtectionBypassRequestComment, pushProtectionBypassRequestHtmlUrl, resolutionComment, validity, publiclyLeaked, multiRepo, isBase64Encoded, firstLocationDetected, hasMoreLocations, assignedTo, closureRequestComment, closureRequestReviewerComment, closureRequestReviewer);
    }
}
