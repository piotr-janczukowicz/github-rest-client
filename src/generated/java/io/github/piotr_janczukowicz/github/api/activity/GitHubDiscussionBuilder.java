package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubLabel;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubDiscussionBuilder {

    private String activeLockReason;
    private Instant answerChosenAt;
    private GitHubDiscussionUser answerChosenBy;
    private String answerHtmlUrl;
    private GitHubDiscussionAuthorAssociation authorAssociation;
    private String body;
    private GitHubDiscussionCategory category;
    private int comments;
    private Instant createdAt;
    private String htmlUrl;
    private long id;
    private boolean locked;
    private String nodeId;
    private int number;
    private GitHubDiscussionReactions reactions;
    private String repositoryUrl;
    private GitHubDiscussionState state;
    private GitHubDiscussionStateReason stateReason;
    private String timelineUrl;
    private String title;
    private Instant updatedAt;
    private GitHubDiscussionUser user;
    private List<GitHubLabel> labels;

    private GitHubDiscussionBuilder() {}

    public static GitHubDiscussionBuilder builder() {
        return new GitHubDiscussionBuilder();
    }

    public static GitHubDiscussionBuilder builder(final GitHubDiscussion from) {
        return new GitHubDiscussionBuilder()
                .activeLockReason(from.activeLockReason())
                .answerChosenAt(from.answerChosenAt())
                .answerChosenBy(from.answerChosenBy())
                .answerHtmlUrl(from.answerHtmlUrl())
                .authorAssociation(from.authorAssociation())
                .body(from.body())
                .category(from.category())
                .comments(from.comments())
                .createdAt(from.createdAt())
                .htmlUrl(from.htmlUrl())
                .id(from.id())
                .locked(from.locked())
                .nodeId(from.nodeId())
                .number(from.number())
                .reactions(from.reactions())
                .repositoryUrl(from.repositoryUrl())
                .state(from.state())
                .stateReason(from.stateReason())
                .timelineUrl(from.timelineUrl())
                .title(from.title())
                .updatedAt(from.updatedAt())
                .user(from.user())
                .labels(from.labels());
    }

    public GitHubDiscussionBuilder activeLockReason(final String activeLockReason) {
        this.activeLockReason = activeLockReason;
        return this;
    }

    public GitHubDiscussionBuilder answerChosenAt(final Instant answerChosenAt) {
        this.answerChosenAt = answerChosenAt;
        return this;
    }

    public GitHubDiscussionBuilder answerChosenBy(final GitHubDiscussionUser answerChosenBy) {
        this.answerChosenBy = answerChosenBy;
        return this;
    }

    public GitHubDiscussionBuilder answerHtmlUrl(final String answerHtmlUrl) {
        this.answerHtmlUrl = answerHtmlUrl;
        return this;
    }

    public GitHubDiscussionBuilder authorAssociation(final GitHubDiscussionAuthorAssociation authorAssociation) {
        this.authorAssociation = authorAssociation;
        return this;
    }

    public GitHubDiscussionBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubDiscussionBuilder category(final GitHubDiscussionCategory category) {
        this.category = category;
        return this;
    }

    public GitHubDiscussionBuilder comments(final int comments) {
        this.comments = comments;
        return this;
    }

    public GitHubDiscussionBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubDiscussionBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubDiscussionBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubDiscussionBuilder locked(final boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitHubDiscussionBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubDiscussionBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubDiscussionBuilder reactions(final GitHubDiscussionReactions reactions) {
        this.reactions = reactions;
        return this;
    }

    public GitHubDiscussionBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitHubDiscussionBuilder state(final GitHubDiscussionState state) {
        this.state = state;
        return this;
    }

    public GitHubDiscussionBuilder stateReason(final GitHubDiscussionStateReason stateReason) {
        this.stateReason = stateReason;
        return this;
    }

    public GitHubDiscussionBuilder timelineUrl(final String timelineUrl) {
        this.timelineUrl = timelineUrl;
        return this;
    }

    public GitHubDiscussionBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubDiscussionBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubDiscussionBuilder user(final GitHubDiscussionUser user) {
        this.user = user;
        return this;
    }

    public GitHubDiscussionBuilder labels(final List<GitHubLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubDiscussion build() {
        return new GitHubDiscussion(activeLockReason, answerChosenAt, answerChosenBy, answerHtmlUrl, authorAssociation, body, category, comments, createdAt, htmlUrl, id, locked, nodeId, number, reactions, repositoryUrl, state, stateReason, timelineUrl, title, updatedAt, user, labels);
    }
}
