package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreatePullRequestPayloadBuilder {

    private String title;
    private String head;
    private String headRepo;
    private String base;
    private String body;
    private Boolean maintainerCanModify;
    private Boolean draft;
    private Long issue;

    private GitHubCreatePullRequestPayloadBuilder() {}

    public static GitHubCreatePullRequestPayloadBuilder builder() {
        return new GitHubCreatePullRequestPayloadBuilder();
    }

    public static GitHubCreatePullRequestPayloadBuilder builder(final GitHubCreatePullRequestPayload from) {
        return new GitHubCreatePullRequestPayloadBuilder()
                .title(from.title())
                .head(from.head())
                .headRepo(from.headRepo())
                .base(from.base())
                .body(from.body())
                .maintainerCanModify(from.maintainerCanModify())
                .draft(from.draft())
                .issue(from.issue());
    }

    public GitHubCreatePullRequestPayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubCreatePullRequestPayloadBuilder head(final String head) {
        this.head = head;
        return this;
    }

    public GitHubCreatePullRequestPayloadBuilder headRepo(final String headRepo) {
        this.headRepo = headRepo;
        return this;
    }

    public GitHubCreatePullRequestPayloadBuilder base(final String base) {
        this.base = base;
        return this;
    }

    public GitHubCreatePullRequestPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubCreatePullRequestPayloadBuilder maintainerCanModify(final Boolean maintainerCanModify) {
        this.maintainerCanModify = maintainerCanModify;
        return this;
    }

    public GitHubCreatePullRequestPayloadBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubCreatePullRequestPayloadBuilder issue(final Long issue) {
        this.issue = issue;
        return this;
    }

    public GitHubCreatePullRequestPayload build() {
        return new GitHubCreatePullRequestPayload(title, head, headRepo, base, body, maintainerCanModify, draft, issue);
    }
}
