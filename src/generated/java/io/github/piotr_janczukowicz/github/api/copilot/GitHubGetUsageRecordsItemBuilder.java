package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class GitHubGetUsageRecordsItemBuilder {

    private String type;
    private Long userId;
    private Long enterpriseId;
    private String githubRequestId;
    private String endpoint;
    private String body;
    private Instant timestamp;
    private String eventId;
    private Map<String, Object> additionalProperties;

    private GitHubGetUsageRecordsItemBuilder() {}

    public static GitHubGetUsageRecordsItemBuilder builder() {
        return new GitHubGetUsageRecordsItemBuilder();
    }

    public static GitHubGetUsageRecordsItemBuilder builder(final GitHubGetUsageRecordsItem from) {
        return new GitHubGetUsageRecordsItemBuilder()
                .type(from.type())
                .userId(from.userId())
                .enterpriseId(from.enterpriseId())
                .githubRequestId(from.githubRequestId())
                .endpoint(from.endpoint())
                .body(from.body())
                .timestamp(from.timestamp())
                .eventId(from.eventId())
                .additionalProperties(from.additionalProperties());
    }

    public GitHubGetUsageRecordsItemBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubGetUsageRecordsItemBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitHubGetUsageRecordsItemBuilder enterpriseId(final Long enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubGetUsageRecordsItemBuilder githubRequestId(final String githubRequestId) {
        this.githubRequestId = githubRequestId;
        return this;
    }

    public GitHubGetUsageRecordsItemBuilder endpoint(final String endpoint) {
        this.endpoint = endpoint;
        return this;
    }

    public GitHubGetUsageRecordsItemBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubGetUsageRecordsItemBuilder timestamp(final Instant timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public GitHubGetUsageRecordsItemBuilder eventId(final String eventId) {
        this.eventId = eventId;
        return this;
    }

    public GitHubGetUsageRecordsItemBuilder additionalProperties(final Map<String, Object> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public GitHubGetUsageRecordsItem build() {
        return new GitHubGetUsageRecordsItem(type, userId, enterpriseId, githubRequestId, endpoint, body, timestamp, eventId, additionalProperties);
    }
}
