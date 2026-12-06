package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubRuleSuiteBuilder {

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
    private List<GitHubRuleSuiteEvaluation> ruleEvaluations;

    private GitHubRuleSuiteBuilder() {}

    public static GitHubRuleSuiteBuilder builder() {
        return new GitHubRuleSuiteBuilder();
    }

    public static GitHubRuleSuiteBuilder builder(final GitHubRuleSuite from) {
        return new GitHubRuleSuiteBuilder()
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
                .evaluationResult(from.evaluationResult())
                .ruleEvaluations(from.ruleEvaluations());
    }

    public GitHubRuleSuiteBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubRuleSuiteBuilder actorId(final Long actorId) {
        this.actorId = actorId;
        return this;
    }

    public GitHubRuleSuiteBuilder actorName(final String actorName) {
        this.actorName = actorName;
        return this;
    }

    public GitHubRuleSuiteBuilder beforeSha(final String beforeSha) {
        this.beforeSha = beforeSha;
        return this;
    }

    public GitHubRuleSuiteBuilder afterSha(final String afterSha) {
        this.afterSha = afterSha;
        return this;
    }

    public GitHubRuleSuiteBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubRuleSuiteBuilder repositoryId(final Long repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubRuleSuiteBuilder repositoryName(final String repositoryName) {
        this.repositoryName = repositoryName;
        return this;
    }

    public GitHubRuleSuiteBuilder pushedAt(final Instant pushedAt) {
        this.pushedAt = pushedAt;
        return this;
    }

    public GitHubRuleSuiteBuilder result(final GitHubRuleSuiteResult result) {
        this.result = result;
        return this;
    }

    public GitHubRuleSuiteBuilder evaluationResult(final GitHubRuleSuiteResult evaluationResult) {
        this.evaluationResult = evaluationResult;
        return this;
    }

    public GitHubRuleSuiteBuilder ruleEvaluations(final List<GitHubRuleSuiteEvaluation> ruleEvaluations) {
        this.ruleEvaluations = ruleEvaluations;
        return this;
    }

    public GitHubRuleSuite build() {
        return new GitHubRuleSuite(id, actorId, actorName, beforeSha, afterSha, ref, repositoryId, repositoryName, pushedAt, result, evaluationResult, ruleEvaluations);
    }
}
