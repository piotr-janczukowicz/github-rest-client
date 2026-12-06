package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubPreReceiveEnvironmentDownloadStatusBuilder {

    private String url;
    private String state;
    private Instant downloadedAt;
    private String message;

    private GitHubPreReceiveEnvironmentDownloadStatusBuilder() {}

    public static GitHubPreReceiveEnvironmentDownloadStatusBuilder builder() {
        return new GitHubPreReceiveEnvironmentDownloadStatusBuilder();
    }

    public static GitHubPreReceiveEnvironmentDownloadStatusBuilder builder(final GitHubPreReceiveEnvironmentDownloadStatus from) {
        return new GitHubPreReceiveEnvironmentDownloadStatusBuilder()
                .url(from.url())
                .state(from.state())
                .downloadedAt(from.downloadedAt())
                .message(from.message());
    }

    public GitHubPreReceiveEnvironmentDownloadStatusBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPreReceiveEnvironmentDownloadStatusBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubPreReceiveEnvironmentDownloadStatusBuilder downloadedAt(final Instant downloadedAt) {
        this.downloadedAt = downloadedAt;
        return this;
    }

    public GitHubPreReceiveEnvironmentDownloadStatusBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubPreReceiveEnvironmentDownloadStatus build() {
        return new GitHubPreReceiveEnvironmentDownloadStatus(url, state, downloadedAt, message);
    }
}
