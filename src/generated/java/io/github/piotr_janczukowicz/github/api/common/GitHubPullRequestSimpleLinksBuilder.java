package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestSimpleLinksBuilder {

    private GitHubLink comments;
    private GitHubLink commits;
    private GitHubLink statuses;
    private GitHubLink html;
    private GitHubLink issue;
    private GitHubLink reviewComments;
    private GitHubLink reviewComment;
    private GitHubLink self;

    private GitHubPullRequestSimpleLinksBuilder() {}

    public static GitHubPullRequestSimpleLinksBuilder builder() {
        return new GitHubPullRequestSimpleLinksBuilder();
    }

    public static GitHubPullRequestSimpleLinksBuilder builder(final GitHubPullRequestSimpleLinks from) {
        return new GitHubPullRequestSimpleLinksBuilder()
                .comments(from.comments())
                .commits(from.commits())
                .statuses(from.statuses())
                .html(from.html())
                .issue(from.issue())
                .reviewComments(from.reviewComments())
                .reviewComment(from.reviewComment())
                .self(from.self());
    }

    public GitHubPullRequestSimpleLinksBuilder comments(final GitHubLink comments) {
        this.comments = comments;
        return this;
    }

    public GitHubPullRequestSimpleLinksBuilder commits(final GitHubLink commits) {
        this.commits = commits;
        return this;
    }

    public GitHubPullRequestSimpleLinksBuilder statuses(final GitHubLink statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitHubPullRequestSimpleLinksBuilder html(final GitHubLink html) {
        this.html = html;
        return this;
    }

    public GitHubPullRequestSimpleLinksBuilder issue(final GitHubLink issue) {
        this.issue = issue;
        return this;
    }

    public GitHubPullRequestSimpleLinksBuilder reviewComments(final GitHubLink reviewComments) {
        this.reviewComments = reviewComments;
        return this;
    }

    public GitHubPullRequestSimpleLinksBuilder reviewComment(final GitHubLink reviewComment) {
        this.reviewComment = reviewComment;
        return this;
    }

    public GitHubPullRequestSimpleLinksBuilder self(final GitHubLink self) {
        this.self = self;
        return this;
    }

    public GitHubPullRequestSimpleLinks build() {
        return new GitHubPullRequestSimpleLinks(comments, commits, statuses, html, issue, reviewComments, reviewComment, self);
    }
}
