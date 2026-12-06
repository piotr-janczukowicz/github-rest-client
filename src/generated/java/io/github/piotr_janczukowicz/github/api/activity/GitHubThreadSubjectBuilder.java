package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubThreadSubjectBuilder {

    private String title;
    private String url;
    private String latestCommentUrl;
    private String type;

    private GitHubThreadSubjectBuilder() {}

    public static GitHubThreadSubjectBuilder builder() {
        return new GitHubThreadSubjectBuilder();
    }

    public static GitHubThreadSubjectBuilder builder(final GitHubThreadSubject from) {
        return new GitHubThreadSubjectBuilder()
                .title(from.title())
                .url(from.url())
                .latestCommentUrl(from.latestCommentUrl())
                .type(from.type());
    }

    public GitHubThreadSubjectBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubThreadSubjectBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubThreadSubjectBuilder latestCommentUrl(final String latestCommentUrl) {
        this.latestCommentUrl = latestCommentUrl;
        return this;
    }

    public GitHubThreadSubjectBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubThreadSubject build() {
        return new GitHubThreadSubject(title, url, latestCommentUrl, type);
    }
}
