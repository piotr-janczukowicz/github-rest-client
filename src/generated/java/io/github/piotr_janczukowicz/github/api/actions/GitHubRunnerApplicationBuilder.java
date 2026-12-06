package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRunnerApplicationBuilder {

    private String os;
    private String architecture;
    private String downloadUrl;
    private String filename;
    private String tempDownloadToken;
    private String sha256Checksum;

    private GitHubRunnerApplicationBuilder() {}

    public static GitHubRunnerApplicationBuilder builder() {
        return new GitHubRunnerApplicationBuilder();
    }

    public static GitHubRunnerApplicationBuilder builder(final GitHubRunnerApplication from) {
        return new GitHubRunnerApplicationBuilder()
                .os(from.os())
                .architecture(from.architecture())
                .downloadUrl(from.downloadUrl())
                .filename(from.filename())
                .tempDownloadToken(from.tempDownloadToken())
                .sha256Checksum(from.sha256Checksum());
    }

    public GitHubRunnerApplicationBuilder os(final String os) {
        this.os = os;
        return this;
    }

    public GitHubRunnerApplicationBuilder architecture(final String architecture) {
        this.architecture = architecture;
        return this;
    }

    public GitHubRunnerApplicationBuilder downloadUrl(final String downloadUrl) {
        this.downloadUrl = downloadUrl;
        return this;
    }

    public GitHubRunnerApplicationBuilder filename(final String filename) {
        this.filename = filename;
        return this;
    }

    public GitHubRunnerApplicationBuilder tempDownloadToken(final String tempDownloadToken) {
        this.tempDownloadToken = tempDownloadToken;
        return this;
    }

    public GitHubRunnerApplicationBuilder sha256Checksum(final String sha256Checksum) {
        this.sha256Checksum = sha256Checksum;
        return this;
    }

    public GitHubRunnerApplication build() {
        return new GitHubRunnerApplication(os, architecture, downloadUrl, filename, tempDownloadToken, sha256Checksum);
    }
}
