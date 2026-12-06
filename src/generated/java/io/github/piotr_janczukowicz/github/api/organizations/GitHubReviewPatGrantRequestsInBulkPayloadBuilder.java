package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubReviewPatGrantRequestsInBulkPayloadBuilder {

    private List<Long> patRequestIds;
    private GitHubOrganizationPatGrantReviewAction action;
    private OptionalNull<String> reason;

    private GitHubReviewPatGrantRequestsInBulkPayloadBuilder() {}

    public static GitHubReviewPatGrantRequestsInBulkPayloadBuilder builder() {
        return new GitHubReviewPatGrantRequestsInBulkPayloadBuilder();
    }

    public static GitHubReviewPatGrantRequestsInBulkPayloadBuilder builder(final GitHubReviewPatGrantRequestsInBulkPayload from) {
        return new GitHubReviewPatGrantRequestsInBulkPayloadBuilder()
                .patRequestIds(from.patRequestIds())
                .action(from.action())
                .reason(from.reason());
    }

    public GitHubReviewPatGrantRequestsInBulkPayloadBuilder patRequestIds(final List<Long> patRequestIds) {
        this.patRequestIds = patRequestIds;
        return this;
    }

    public GitHubReviewPatGrantRequestsInBulkPayloadBuilder action(final GitHubOrganizationPatGrantReviewAction action) {
        this.action = action;
        return this;
    }

    public GitHubReviewPatGrantRequestsInBulkPayloadBuilder reason(final OptionalNull<String> reason) {
        this.reason = reason;
        return this;
    }

    public GitHubReviewPatGrantRequestsInBulkPayload build() {
        return new GitHubReviewPatGrantRequestsInBulkPayload(patRequestIds, action, reason);
    }
}
