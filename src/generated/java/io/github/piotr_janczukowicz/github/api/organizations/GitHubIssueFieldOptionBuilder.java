package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubIssueFieldOptionBuilder {

    private long id;
    private String name;
    private String description;
    private GitHubIssueFieldOptionColor color;
    private Integer priority;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubIssueFieldOptionBuilder() {}

    public static GitHubIssueFieldOptionBuilder builder() {
        return new GitHubIssueFieldOptionBuilder();
    }

    public static GitHubIssueFieldOptionBuilder builder(final GitHubIssueFieldOption from) {
        return new GitHubIssueFieldOptionBuilder()
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .color(from.color())
                .priority(from.priority())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubIssueFieldOptionBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubIssueFieldOptionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubIssueFieldOptionBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubIssueFieldOptionBuilder color(final GitHubIssueFieldOptionColor color) {
        this.color = color;
        return this;
    }

    public GitHubIssueFieldOptionBuilder priority(final Integer priority) {
        this.priority = priority;
        return this;
    }

    public GitHubIssueFieldOptionBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubIssueFieldOptionBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubIssueFieldOption build() {
        return new GitHubIssueFieldOption(id, name, description, color, priority, createdAt, updatedAt);
    }
}
