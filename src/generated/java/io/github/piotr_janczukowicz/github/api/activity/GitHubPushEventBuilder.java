package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubPushEventBuilder {

    private long repositoryId;
    private long pushId;
    private String ref;
    private String head;
    private String before;
    private Long size;
    private Long distinctSize;
    private List<GitHubPushEventCommit> commits;

    private GitHubPushEventBuilder() {}

    public static GitHubPushEventBuilder builder() {
        return new GitHubPushEventBuilder();
    }

    public static GitHubPushEventBuilder builder(final GitHubPushEvent from) {
        return new GitHubPushEventBuilder()
                .repositoryId(from.repositoryId())
                .pushId(from.pushId())
                .ref(from.ref())
                .head(from.head())
                .before(from.before())
                .size(from.size())
                .distinctSize(from.distinctSize())
                .commits(from.commits());
    }

    public GitHubPushEventBuilder repositoryId(final long repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubPushEventBuilder pushId(final long pushId) {
        this.pushId = pushId;
        return this;
    }

    public GitHubPushEventBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubPushEventBuilder head(final String head) {
        this.head = head;
        return this;
    }

    public GitHubPushEventBuilder before(final String before) {
        this.before = before;
        return this;
    }

    public GitHubPushEventBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitHubPushEventBuilder distinctSize(final Long distinctSize) {
        this.distinctSize = distinctSize;
        return this;
    }

    public GitHubPushEventBuilder commits(final List<GitHubPushEventCommit> commits) {
        this.commits = commits;
        return this;
    }

    public GitHubPushEvent build() {
        return new GitHubPushEvent(repositoryId, pushId, ref, head, before, size, distinctSize, commits);
    }
}
