package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubBypassResponse;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubSecretScanningDismissalRequestBuilder {

    private Long id;
    private Integer number;
    private GitHubSecretScanningDismissalRequestRepository repository;
    private GitHubSecretScanningDismissalRequestOrganization organization;
    private GitHubSecretScanningDismissalRequestRequester requester;
    private String requestType;
    private List<GitHubSecretScanningDismissalRequestData> data;
    private String resourceIdentifier;
    private GitHubSecretScanningDismissalRequestStatus status;
    private String requesterComment;
    private Instant expiresAt;
    private Instant createdAt;
    private List<GitHubBypassResponse> responses;
    private String url;
    private String htmlUrl;

    private GitHubSecretScanningDismissalRequestBuilder() {}

    public static GitHubSecretScanningDismissalRequestBuilder builder() {
        return new GitHubSecretScanningDismissalRequestBuilder();
    }

    public static GitHubSecretScanningDismissalRequestBuilder builder(final GitHubSecretScanningDismissalRequest from) {
        return new GitHubSecretScanningDismissalRequestBuilder()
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

    public GitHubSecretScanningDismissalRequestBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubSecretScanningDismissalRequestBuilder number(final Integer number) {
        this.number = number;
        return this;
    }

    public GitHubSecretScanningDismissalRequestBuilder repository(final GitHubSecretScanningDismissalRequestRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubSecretScanningDismissalRequestBuilder organization(final GitHubSecretScanningDismissalRequestOrganization organization) {
        this.organization = organization;
        return this;
    }

    public GitHubSecretScanningDismissalRequestBuilder requester(final GitHubSecretScanningDismissalRequestRequester requester) {
        this.requester = requester;
        return this;
    }

    public GitHubSecretScanningDismissalRequestBuilder requestType(final String requestType) {
        this.requestType = requestType;
        return this;
    }

    public GitHubSecretScanningDismissalRequestBuilder data(final List<GitHubSecretScanningDismissalRequestData> data) {
        this.data = data;
        return this;
    }

    public GitHubSecretScanningDismissalRequestBuilder resourceIdentifier(final String resourceIdentifier) {
        this.resourceIdentifier = resourceIdentifier;
        return this;
    }

    public GitHubSecretScanningDismissalRequestBuilder status(final GitHubSecretScanningDismissalRequestStatus status) {
        this.status = status;
        return this;
    }

    public GitHubSecretScanningDismissalRequestBuilder requesterComment(final String requesterComment) {
        this.requesterComment = requesterComment;
        return this;
    }

    public GitHubSecretScanningDismissalRequestBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubSecretScanningDismissalRequestBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubSecretScanningDismissalRequestBuilder responses(final List<GitHubBypassResponse> responses) {
        this.responses = responses;
        return this;
    }

    public GitHubSecretScanningDismissalRequestBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubSecretScanningDismissalRequestBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubSecretScanningDismissalRequest build() {
        return new GitHubSecretScanningDismissalRequest(id, number, repository, organization, requester, requestType, data, resourceIdentifier, status, requesterComment, expiresAt, createdAt, responses, url, htmlUrl);
    }
}
