package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubUserIssueFieldOptionBuilder {

    private long id;
    private String name;
    private String description;
    private GitHubUserIssueFieldOptionColor color;
    private Integer priority;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubUserIssueFieldOptionBuilder() {}

    public static GitHubUserIssueFieldOptionBuilder builder() {
        return new GitHubUserIssueFieldOptionBuilder();
    }

    public static GitHubUserIssueFieldOptionBuilder builder(final GitHubUserIssueFieldOption from) {
        return new GitHubUserIssueFieldOptionBuilder()
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .color(from.color())
                .priority(from.priority())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubUserIssueFieldOptionBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubUserIssueFieldOptionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUserIssueFieldOptionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubUserIssueFieldOptionBuilder color(final GitHubUserIssueFieldOptionColor color) {
        this.color = color;
        return this;
    }

    public GitHubUserIssueFieldOptionBuilder priority(final Integer priority) {
        this.priority = priority;
        return this;
    }

    public GitHubUserIssueFieldOptionBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubUserIssueFieldOptionBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubUserIssueFieldOption build() {
        return new GitHubUserIssueFieldOption(id, name, description, color, priority, createdAt, updatedAt);
    }
}
