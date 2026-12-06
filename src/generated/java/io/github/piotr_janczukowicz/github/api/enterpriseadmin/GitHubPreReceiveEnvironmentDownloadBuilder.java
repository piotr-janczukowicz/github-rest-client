package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubPreReceiveEnvironmentDownloadBuilder {

    private String url;
    private String state;
    private Instant downloadedAt;
    private String message;

    private GitHubPreReceiveEnvironmentDownloadBuilder() {}

    public static GitHubPreReceiveEnvironmentDownloadBuilder builder() {
        return new GitHubPreReceiveEnvironmentDownloadBuilder();
    }

    public static GitHubPreReceiveEnvironmentDownloadBuilder builder(final GitHubPreReceiveEnvironmentDownload from) {
        return new GitHubPreReceiveEnvironmentDownloadBuilder()
                .url(from.url())
                .state(from.state())
                .downloadedAt(from.downloadedAt())
                .message(from.message());
    }

    public GitHubPreReceiveEnvironmentDownloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPreReceiveEnvironmentDownloadBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubPreReceiveEnvironmentDownloadBuilder downloadedAt(final Instant downloadedAt) {
        this.downloadedAt = downloadedAt;
        return this;
    }

    public GitHubPreReceiveEnvironmentDownloadBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubPreReceiveEnvironmentDownload build() {
        return new GitHubPreReceiveEnvironmentDownload(url, state, downloadedAt, message);
    }
}
