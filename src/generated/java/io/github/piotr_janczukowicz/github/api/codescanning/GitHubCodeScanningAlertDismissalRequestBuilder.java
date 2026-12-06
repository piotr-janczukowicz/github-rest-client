package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDismissalRequestResponse;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubCodeScanningAlertDismissalRequestBuilder {

    private Long id;
    private Long number;
    private GitHubCodeScanningAlertDismissalRequestRepository repository;
    private GitHubCodeScanningAlertDismissalRequestOrganization organization;
    private GitHubCodeScanningAlertDismissalRequestRequester requester;
    private String requestType;
    private List<GitHubCodeScanningAlertDismissalRequestData> data;
    private String resourceIdentifier;
    private GitHubCodeScanningAlertDismissalRequestStatus status;
    private String requesterComment;
    private Instant expiresAt;
    private Instant createdAt;
    private List<GitHubDismissalRequestResponse> responses;
    private String url;
    private String htmlUrl;

    private GitHubCodeScanningAlertDismissalRequestBuilder() {}

    public static GitHubCodeScanningAlertDismissalRequestBuilder builder() {
        return new GitHubCodeScanningAlertDismissalRequestBuilder();
    }

    public static GitHubCodeScanningAlertDismissalRequestBuilder builder(final GitHubCodeScanningAlertDismissalRequest from) {
        return new GitHubCodeScanningAlertDismissalRequestBuilder()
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

    public GitHubCodeScanningAlertDismissalRequestBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubCodeScanningAlertDismissalRequestBuilder number(final Long number) {
        this.number = number;
        return this;
    }

    public GitHubCodeScanningAlertDismissalRequestBuilder repository(final GitHubCodeScanningAlertDismissalRequestRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubCodeScanningAlertDismissalRequestBuilder organization(final GitHubCodeScanningAlertDismissalRequestOrganization organization) {
        this.organization = organization;
        return this;
    }

    public GitHubCodeScanningAlertDismissalRequestBuilder requester(final GitHubCodeScanningAlertDismissalRequestRequester requester) {
        this.requester = requester;
        return this;
    }

    public GitHubCodeScanningAlertDismissalRequestBuilder requestType(final String requestType) {
        this.requestType = requestType;
        return this;
    }

    public GitHubCodeScanningAlertDismissalRequestBuilder data(final List<GitHubCodeScanningAlertDismissalRequestData> data) {
        this.data = data;
        return this;
    }

    public GitHubCodeScanningAlertDismissalRequestBuilder resourceIdentifier(final String resourceIdentifier) {
        this.resourceIdentifier = resourceIdentifier;
        return this;
    }

    public GitHubCodeScanningAlertDismissalRequestBuilder status(final GitHubCodeScanningAlertDismissalRequestStatus status) {
        this.status = status;
        return this;
    }

    public GitHubCodeScanningAlertDismissalRequestBuilder requesterComment(final String requesterComment) {
        this.requesterComment = requesterComment;
        return this;
    }

    public GitHubCodeScanningAlertDismissalRequestBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubCodeScanningAlertDismissalRequestBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCodeScanningAlertDismissalRequestBuilder responses(final List<GitHubDismissalRequestResponse> responses) {
        this.responses = responses;
        return this;
    }

    public GitHubCodeScanningAlertDismissalRequestBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCodeScanningAlertDismissalRequestBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCodeScanningAlertDismissalRequest build() {
        return new GitHubCodeScanningAlertDismissalRequest(id, number, repository, organization, requester, requestType, data, resourceIdentifier, status, requesterComment, expiresAt, createdAt, responses, url, htmlUrl);
    }
}
