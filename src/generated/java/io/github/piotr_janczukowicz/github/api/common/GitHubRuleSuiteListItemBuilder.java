package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubRuleSuiteListItemBuilder {

    private Long id;
    private Long actorId;
    private String actorName;
    private String beforeSha;
    private String afterSha;
    private String ref;
    private Long repositoryId;
    private String repositoryName;
    private Instant pushedAt;
    private GitHubRuleSuiteResult result;
    private GitHubRuleSuiteResult evaluationResult;

    private GitHubRuleSuiteListItemBuilder() {}

    public static GitHubRuleSuiteListItemBuilder builder() {
        return new GitHubRuleSuiteListItemBuilder();
    }

    public static GitHubRuleSuiteListItemBuilder builder(final GitHubRuleSuiteListItem from) {
        return new GitHubRuleSuiteListItemBuilder()
                .id(from.id())
                .actorId(from.actorId())
                .actorName(from.actorName())
                .beforeSha(from.beforeSha())
                .afterSha(from.afterSha())
                .ref(from.ref())
                .repositoryId(from.repositoryId())
                .repositoryName(from.repositoryName())
                .pushedAt(from.pushedAt())
                .result(from.result())
                .evaluationResult(from.evaluationResult());
    }

    public GitHubRuleSuiteListItemBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubRuleSuiteListItemBuilder actorId(final Long actorId) {
        this.actorId = actorId;
        return this;
    }

    public GitHubRuleSuiteListItemBuilder actorName(final String actorName) {
        this.actorName = actorName;
        return this;
    }

    public GitHubRuleSuiteListItemBuilder beforeSha(final String beforeSha) {
        this.beforeSha = beforeSha;
        return this;
    }

    public GitHubRuleSuiteListItemBuilder afterSha(final String afterSha) {
        this.afterSha = afterSha;
        return this;
    }

    public GitHubRuleSuiteListItemBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubRuleSuiteListItemBuilder repositoryId(final Long repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubRuleSuiteListItemBuilder repositoryName(final String repositoryName) {
        this.repositoryName = repositoryName;
        return this;
    }

    public GitHubRuleSuiteListItemBuilder pushedAt(final Instant pushedAt) {
        this.pushedAt = pushedAt;
        return this;
    }

    public GitHubRuleSuiteListItemBuilder result(final GitHubRuleSuiteResult result) {
        this.result = result;
        return this;
    }

    public GitHubRuleSuiteListItemBuilder evaluationResult(final GitHubRuleSuiteResult evaluationResult) {
        this.evaluationResult = evaluationResult;
        return this;
    }

    public GitHubRuleSuiteListItem build() {
        return new GitHubRuleSuiteListItem(id, actorId, actorName, beforeSha, afterSha, ref, repositoryId, repositoryName, pushedAt, result, evaluationResult);
    }
}
