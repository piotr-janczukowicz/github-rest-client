package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubPushRuleBypassRequestBuilder {

    private Long id;
    private Integer number;
    private GitHubPushRuleBypassRequestRepository repository;
    private GitHubPushRuleBypassRequestOrganization organization;
    private GitHubPushRuleBypassRequestRequester requester;
    private String requestType;
    private List<GitHubPushRuleBypassRequestData> data;
    private String resourceIdentifier;
    private GitHubPushRuleBypassRequestStatus status;
    private String requesterComment;
    private Instant expiresAt;
    private Instant createdAt;
    private List<GitHubBypassResponse> responses;
    private String url;
    private String htmlUrl;

    private GitHubPushRuleBypassRequestBuilder() {}

    public static GitHubPushRuleBypassRequestBuilder builder() {
        return new GitHubPushRuleBypassRequestBuilder();
    }

    public static GitHubPushRuleBypassRequestBuilder builder(final GitHubPushRuleBypassRequest from) {
        return new GitHubPushRuleBypassRequestBuilder()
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

    public GitHubPushRuleBypassRequestBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubPushRuleBypassRequestBuilder number(final Integer number) {
        this.number = number;
        return this;
    }

    public GitHubPushRuleBypassRequestBuilder repository(final GitHubPushRuleBypassRequestRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubPushRuleBypassRequestBuilder organization(final GitHubPushRuleBypassRequestOrganization organization) {
        this.organization = organization;
        return this;
    }

    public GitHubPushRuleBypassRequestBuilder requester(final GitHubPushRuleBypassRequestRequester requester) {
        this.requester = requester;
        return this;
    }

    public GitHubPushRuleBypassRequestBuilder requestType(final String requestType) {
        this.requestType = requestType;
        return this;
    }

    public GitHubPushRuleBypassRequestBuilder data(final List<GitHubPushRuleBypassRequestData> data) {
        this.data = data;
        return this;
    }

    public GitHubPushRuleBypassRequestBuilder resourceIdentifier(final String resourceIdentifier) {
        this.resourceIdentifier = resourceIdentifier;
        return this;
    }

    public GitHubPushRuleBypassRequestBuilder status(final GitHubPushRuleBypassRequestStatus status) {
        this.status = status;
        return this;
    }

    public GitHubPushRuleBypassRequestBuilder requesterComment(final String requesterComment) {
        this.requesterComment = requesterComment;
        return this;
    }

    public GitHubPushRuleBypassRequestBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubPushRuleBypassRequestBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubPushRuleBypassRequestBuilder responses(final List<GitHubBypassResponse> responses) {
        this.responses = responses;
        return this;
    }

    public GitHubPushRuleBypassRequestBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPushRuleBypassRequestBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubPushRuleBypassRequest build() {
        return new GitHubPushRuleBypassRequest(id, number, repository, organization, requester, requestType, data, resourceIdentifier, status, requesterComment, expiresAt, createdAt, responses, url, htmlUrl);
    }
}
