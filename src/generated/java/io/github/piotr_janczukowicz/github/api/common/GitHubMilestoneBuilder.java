package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubMilestoneBuilder {

    private String url;
    private String htmlUrl;
    private String labelsUrl;
    private long id;
    private String nodeId;
    private int number;
    private GitHubMilestoneState state;
    private String title;
    private String description;
    private GitHubSimpleUser creator;
    private int openIssues;
    private int closedIssues;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant closedAt;
    private Instant dueOn;

    private GitHubMilestoneBuilder() {}

    public static GitHubMilestoneBuilder builder() {
        return new GitHubMilestoneBuilder();
    }

    public static GitHubMilestoneBuilder builder(final GitHubMilestone from) {
        return new GitHubMilestoneBuilder()
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .labelsUrl(from.labelsUrl())
                .id(from.id())
                .nodeId(from.nodeId())
                .number(from.number())
                .state(from.state())
                .title(from.title())
                .description(from.description())
                .creator(from.creator())
                .openIssues(from.openIssues())
                .closedIssues(from.closedIssues())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .closedAt(from.closedAt())
                .dueOn(from.dueOn());
    }

    public GitHubMilestoneBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubMilestoneBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubMilestoneBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubMilestoneBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubMilestoneBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubMilestoneBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubMilestoneBuilder state(final GitHubMilestoneState state) {
        this.state = state;
        return this;
    }

    public GitHubMilestoneBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubMilestoneBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubMilestoneBuilder creator(final GitHubSimpleUser creator) {
        this.creator = creator;
        return this;
    }

    public GitHubMilestoneBuilder openIssues(final int openIssues) {
        this.openIssues = openIssues;
        return this;
    }

    public GitHubMilestoneBuilder closedIssues(final int closedIssues) {
        this.closedIssues = closedIssues;
        return this;
    }

    public GitHubMilestoneBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubMilestoneBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubMilestoneBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubMilestoneBuilder dueOn(final Instant dueOn) {
        this.dueOn = dueOn;
        return this;
    }

    public GitHubMilestone build() {
        return new GitHubMilestone(url, htmlUrl, labelsUrl, id, nodeId, number, state, title, description, creator, openIssues, closedIssues, createdAt, updatedAt, closedAt, dueOn);
    }
}
