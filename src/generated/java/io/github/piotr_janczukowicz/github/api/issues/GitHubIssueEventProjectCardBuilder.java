package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueEventProjectCardBuilder {

    private String url;
    private long id;
    private String projectUrl;
    private long projectId;
    private String columnName;
    private String previousColumnName;

    private GitHubIssueEventProjectCardBuilder() {}

    public static GitHubIssueEventProjectCardBuilder builder() {
        return new GitHubIssueEventProjectCardBuilder();
    }

    public static GitHubIssueEventProjectCardBuilder builder(final GitHubIssueEventProjectCard from) {
        return new GitHubIssueEventProjectCardBuilder()
                .url(from.url())
                .id(from.id())
                .projectUrl(from.projectUrl())
                .projectId(from.projectId())
                .columnName(from.columnName())
                .previousColumnName(from.previousColumnName());
    }

    public GitHubIssueEventProjectCardBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubIssueEventProjectCardBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubIssueEventProjectCardBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitHubIssueEventProjectCardBuilder projectId(final long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubIssueEventProjectCardBuilder columnName(final String columnName) {
        this.columnName = columnName;
        return this;
    }

    public GitHubIssueEventProjectCardBuilder previousColumnName(final String previousColumnName) {
        this.previousColumnName = previousColumnName;
        return this;
    }

    public GitHubIssueEventProjectCard build() {
        return new GitHubIssueEventProjectCard(url, id, projectUrl, projectId, columnName, previousColumnName);
    }
}
