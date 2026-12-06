package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDismissalRequestResponse;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubDependabotDismissalRequestBuilder {

    private Long id;
    private Long number;
    private GitHubDependabotDismissalRequestRepository repository;
    private GitHubDependabotDismissalRequestOrganization organization;
    private GitHubDependabotDismissalRequestRequester requester;
    private String requestType;
    private List<GitHubDependabotDismissalRequestData> data;
    private String resourceIdentifier;
    private GitHubDependabotDismissalRequestStatus status;
    private String requesterComment;
    private Instant expiresAt;
    private Instant createdAt;
    private List<GitHubDismissalRequestResponse> responses;
    private String url;
    private String htmlUrl;

    private GitHubDependabotDismissalRequestBuilder() {}

    public static GitHubDependabotDismissalRequestBuilder builder() {
        return new GitHubDependabotDismissalRequestBuilder();
    }

    public static GitHubDependabotDismissalRequestBuilder builder(final GitHubDependabotDismissalRequest from) {
        return new GitHubDependabotDismissalRequestBuilder()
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

    public GitHubDependabotDismissalRequestBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubDependabotDismissalRequestBuilder number(final Long number) {
        this.number = number;
        return this;
    }

    public GitHubDependabotDismissalRequestBuilder repository(final GitHubDependabotDismissalRequestRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubDependabotDismissalRequestBuilder organization(final GitHubDependabotDismissalRequestOrganization organization) {
        this.organization = organization;
        return this;
    }

    public GitHubDependabotDismissalRequestBuilder requester(final GitHubDependabotDismissalRequestRequester requester) {
        this.requester = requester;
        return this;
    }

    public GitHubDependabotDismissalRequestBuilder requestType(final String requestType) {
        this.requestType = requestType;
        return this;
    }

    public GitHubDependabotDismissalRequestBuilder data(final List<GitHubDependabotDismissalRequestData> data) {
        this.data = data;
        return this;
    }

    public GitHubDependabotDismissalRequestBuilder resourceIdentifier(final String resourceIdentifier) {
        this.resourceIdentifier = resourceIdentifier;
        return this;
    }

    public GitHubDependabotDismissalRequestBuilder status(final GitHubDependabotDismissalRequestStatus status) {
        this.status = status;
        return this;
    }

    public GitHubDependabotDismissalRequestBuilder requesterComment(final String requesterComment) {
        this.requesterComment = requesterComment;
        return this;
    }

    public GitHubDependabotDismissalRequestBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubDependabotDismissalRequestBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubDependabotDismissalRequestBuilder responses(final List<GitHubDismissalRequestResponse> responses) {
        this.responses = responses;
        return this;
    }

    public GitHubDependabotDismissalRequestBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubDependabotDismissalRequestBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubDependabotDismissalRequest build() {
        return new GitHubDependabotDismissalRequest(id, number, repository, organization, requester, requestType, data, resourceIdentifier, status, requesterComment, expiresAt, createdAt, responses, url, htmlUrl);
    }
}
