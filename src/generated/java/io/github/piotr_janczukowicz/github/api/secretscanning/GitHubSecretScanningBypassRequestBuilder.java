package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubBypassResponse;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubSecretScanningBypassRequestBuilder {

    private Long id;
    private Integer number;
    private GitHubSecretScanningBypassRequestRepository repository;
    private GitHubSecretScanningBypassRequestOrganization organization;
    private GitHubSecretScanningBypassRequestRequester requester;
    private String requestType;
    private List<GitHubSecretScanningBypassRequestData> data;
    private String resourceIdentifier;
    private GitHubSecretScanningBypassRequestStatus status;
    private String requesterComment;
    private Instant expiresAt;
    private Instant createdAt;
    private List<GitHubBypassResponse> responses;
    private String url;
    private String htmlUrl;

    private GitHubSecretScanningBypassRequestBuilder() {}

    public static GitHubSecretScanningBypassRequestBuilder builder() {
        return new GitHubSecretScanningBypassRequestBuilder();
    }

    public static GitHubSecretScanningBypassRequestBuilder builder(final GitHubSecretScanningBypassRequest from) {
        return new GitHubSecretScanningBypassRequestBuilder()
                .id(from.id())
                .number(from.number())
                .repository(from.repository())
                .organization(from.organization())
                .requester(from.requester())
                .requestType(from.requestType())
                .data(from.data())
                .resourceIdentifier(from.resourceIdentifier())
                .status(from.status())
                .requesterComment(from.requesterComment())
                .expiresAt(from.expiresAt())
                .createdAt(from.createdAt())
                .responses(from.responses())
                .url(from.url())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubSecretScanningBypassRequestBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubSecretScanningBypassRequestBuilder number(final Integer number) {
        this.number = number;
        return this;
    }

    public GitHubSecretScanningBypassRequestBuilder repository(final GitHubSecretScanningBypassRequestRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubSecretScanningBypassRequestBuilder organization(final GitHubSecretScanningBypassRequestOrganization organization) {
        this.organization = organization;
        return this;
    }

    public GitHubSecretScanningBypassRequestBuilder requester(final GitHubSecretScanningBypassRequestRequester requester) {
        this.requester = requester;
        return this;
    }

    public GitHubSecretScanningBypassRequestBuilder requestType(final String requestType) {
        this.requestType = requestType;
        return this;
    }

    public GitHubSecretScanningBypassRequestBuilder data(final List<GitHubSecretScanningBypassRequestData> data) {
        this.data = data;
        return this;
    }

    public GitHubSecretScanningBypassRequestBuilder resourceIdentifier(final String resourceIdentifier) {
        this.resourceIdentifier = resourceIdentifier;
        return this;
    }

    public GitHubSecretScanningBypassRequestBuilder status(final GitHubSecretScanningBypassRequestStatus status) {
        this.status = status;
        return this;
    }

    public GitHubSecretScanningBypassRequestBuilder requesterComment(final String requesterComment) {
        this.requesterComment = requesterComment;
        return this;
    }

    public GitHubSecretScanningBypassRequestBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubSecretScanningBypassRequestBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubSecretScanningBypassRequestBuilder responses(final List<GitHubBypassResponse> responses) {
        this.responses = responses;
        return this;
    }

    public GitHubSecretScanningBypassRequestBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubSecretScanningBypassRequestBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubSecretScanningBypassRequest build() {
        return new GitHubSecretScanningBypassRequest(id, number, repository, organization, requester, requestType, data, resourceIdentifier, status, requesterComment, expiresAt, createdAt, responses, url, htmlUrl);
    }
}
