package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueTypeColor;

@Generated
public final class GitHubIssueTypeWebhookBuilder {

    private long id;
    private String name;
    private GitHubIssueTypeColor color;

    private GitHubIssueTypeWebhookBuilder() {}

    public static GitHubIssueTypeWebhookBuilder builder() {
        return new GitHubIssueTypeWebhookBuilder();
    }

    public static GitHubIssueTypeWebhookBuilder builder(final GitHubIssueTypeWebhook from) {
        return new GitHubIssueTypeWebhookBuilder()
                .id(from.id())
                .name(from.name())
                .color(from.color());
    }

    public GitHubIssueTypeWebhookBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubIssueTypeWebhookBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubIssueTypeWebhookBuilder color(final GitHubIssueTypeColor color) {
        this.color = color;
        return this;
    }

    public GitHubIssueTypeWebhook build() {
        return new GitHubIssueTypeWebhook(id, name, color);
    }
}
