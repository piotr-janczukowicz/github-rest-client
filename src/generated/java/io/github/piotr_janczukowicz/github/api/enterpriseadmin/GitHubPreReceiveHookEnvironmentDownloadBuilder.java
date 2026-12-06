package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubPreReceiveHookEnvironmentDownloadBuilder {

    private String url;
    private String state;
    private Instant downloadedAt;
    private String message;

    private GitHubPreReceiveHookEnvironmentDownloadBuilder() {}

    public static GitHubPreReceiveHookEnvironmentDownloadBuilder builder() {
        return new GitHubPreReceiveHookEnvironmentDownloadBuilder();
    }

    public static GitHubPreReceiveHookEnvironmentDownloadBuilder builder(final GitHubPreReceiveHookEnvironmentDownload from) {
        return new GitHubPreReceiveHookEnvironmentDownloadBuilder()
                .url(from.url())
                .state(from.state())
                .downloadedAt(from.downloadedAt())
                .message(from.message());
    }

    public GitHubPreReceiveHookEnvironmentDownloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPreReceiveHookEnvironmentDownloadBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubPreReceiveHookEnvironmentDownloadBuilder downloadedAt(final Instant downloadedAt) {
        this.downloadedAt = downloadedAt;
        return this;
    }

    public GitHubPreReceiveHookEnvironmentDownloadBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubPreReceiveHookEnvironmentDownload build() {
        return new GitHubPreReceiveHookEnvironmentDownload(url, state, downloadedAt, message);
    }
}
