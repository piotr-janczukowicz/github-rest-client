package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubDependabotAlertDismissalRequestBuilder {

    private Long id;
    private GitHubDependabotAlertDismissalRequestStatus status;
    private GitHubDependabotAlertDismissalRequestRequester requester;
    private Instant createdAt;
    private String url;

    private GitHubDependabotAlertDismissalRequestBuilder() {}

    public static GitHubDependabotAlertDismissalRequestBuilder builder() {
        return new GitHubDependabotAlertDismissalRequestBuilder();
    }

    public static GitHubDependabotAlertDismissalRequestBuilder builder(final GitHubDependabotAlertDismissalRequest from) {
        return new GitHubDependabotAlertDismissalRequestBuilder()
                .id(from.id())
                .status(from.status())
                .requester(from.requester())
                .createdAt(from.createdAt())
                .url(from.url());
    }

    public GitHubDependabotAlertDismissalRequestBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubDependabotAlertDismissalRequestBuilder status(final GitHubDependabotAlertDismissalRequestStatus status) {
        this.status = status;
        return this;
    }

    public GitHubDependabotAlertDismissalRequestBuilder requester(final GitHubDependabotAlertDismissalRequestRequester requester) {
        this.requester = requester;
        return this;
    }

    public GitHubDependabotAlertDismissalRequestBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubDependabotAlertDismissalRequestBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubDependabotAlertDismissalRequest build() {
        return new GitHubDependabotAlertDismissalRequest(id, status, requester, createdAt, url);
    }
}
