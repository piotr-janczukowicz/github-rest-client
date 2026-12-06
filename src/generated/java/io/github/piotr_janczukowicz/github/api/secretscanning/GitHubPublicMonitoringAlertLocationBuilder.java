package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPublicMonitoringAlertLocationBuilder {

    private String path;
    private Integer startLine;
    private Integer endLine;
    private Integer startColumn;
    private Integer endColumn;
    private String blobSha;
    private String commitSha;
    private String htmlUrl;
    private Integer contentNumber;
    private Long contentId;

    private GitHubPublicMonitoringAlertLocationBuilder() {}

    public static GitHubPublicMonitoringAlertLocationBuilder builder() {
        return new GitHubPublicMonitoringAlertLocationBuilder();
    }

    public static GitHubPublicMonitoringAlertLocationBuilder builder(final GitHubPublicMonitoringAlertLocation from) {
        return new GitHubPublicMonitoringAlertLocationBuilder()
                .path(from.path())
                .startLine(from.startLine())
                .endLine(from.endLine())
                .startColumn(from.startColumn())
                .endColumn(from.endColumn())
                .blobSha(from.blobSha())
                .commitSha(from.commitSha())
                .htmlUrl(from.htmlUrl())
                .contentNumber(from.contentNumber())
                .contentId(from.contentId());
    }

    public GitHubPublicMonitoringAlertLocationBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubPublicMonitoringAlertLocationBuilder startLine(final Integer startLine) {
        this.startLine = startLine;
        return this;
    }

    public GitHubPublicMonitoringAlertLocationBuilder endLine(final Integer endLine) {
        this.endLine = endLine;
        return this;
    }

    public GitHubPublicMonitoringAlertLocationBuilder startColumn(final Integer startColumn) {
        this.startColumn = startColumn;
        return this;
    }

    public GitHubPublicMonitoringAlertLocationBuilder endColumn(final Integer endColumn) {
        this.endColumn = endColumn;
        return this;
    }

    public GitHubPublicMonitoringAlertLocationBuilder blobSha(final String blobSha) {
        this.blobSha = blobSha;
        return this;
    }

    public GitHubPublicMonitoringAlertLocationBuilder commitSha(final String commitSha) {
        this.commitSha = commitSha;
        return this;
    }

    public GitHubPublicMonitoringAlertLocationBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubPublicMonitoringAlertLocationBuilder contentNumber(final Integer contentNumber) {
        this.contentNumber = contentNumber;
        return this;
    }

    public GitHubPublicMonitoringAlertLocationBuilder contentId(final Long contentId) {
        this.contentId = contentId;
        return this;
    }

    public GitHubPublicMonitoringAlertLocation build() {
        return new GitHubPublicMonitoringAlertLocation(path, startLine, endLine, startColumn, endColumn, blobSha, commitSha, htmlUrl, contentNumber, contentId);
    }
}
