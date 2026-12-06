package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubCodeScanningAnalysisBuilder {

    private String ref;
    private String commitSha;
    private String analysisKey;
    private String environment;
    private String category;
    private String error;
    private Instant createdAt;
    private int resultsCount;
    private int rulesCount;
    private long id;
    private String url;
    private String sarifId;
    private GitHubCodeScanningAnalysisTool tool;
    private boolean deletable;
    private String warning;

    private GitHubCodeScanningAnalysisBuilder() {}

    public static GitHubCodeScanningAnalysisBuilder builder() {
        return new GitHubCodeScanningAnalysisBuilder();
    }

    public static GitHubCodeScanningAnalysisBuilder builder(final GitHubCodeScanningAnalysis from) {
        return new GitHubCodeScanningAnalysisBuilder()
                .ref(from.ref())
                .commitSha(from.commitSha())
                .analysisKey(from.analysisKey())
                .environment(from.environment())
                .category(from.category())
                .error(from.error())
                .createdAt(from.createdAt())
                .resultsCount(from.resultsCount())
                .rulesCount(from.rulesCount())
                .id(from.id())
                .url(from.url())
                .sarifId(from.sarifId())
                .tool(from.tool())
                .deletable(from.deletable())
                .warning(from.warning());
    }

    public GitHubCodeScanningAnalysisBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubCodeScanningAnalysisBuilder commitSha(final String commitSha) {
        this.commitSha = commitSha;
        return this;
    }

    public GitHubCodeScanningAnalysisBuilder analysisKey(final String analysisKey) {
        this.analysisKey = analysisKey;
        return this;
    }

    public GitHubCodeScanningAnalysisBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitHubCodeScanningAnalysisBuilder category(final String category) {
        this.category = category;
        return this;
    }

    public GitHubCodeScanningAnalysisBuilder error(final String error) {
        this.error = error;
        return this;
    }

    public GitHubCodeScanningAnalysisBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCodeScanningAnalysisBuilder resultsCount(final int resultsCount) {
        this.resultsCount = resultsCount;
        return this;
    }

    public GitHubCodeScanningAnalysisBuilder rulesCount(final int rulesCount) {
        this.rulesCount = rulesCount;
        return this;
    }

    public GitHubCodeScanningAnalysisBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubCodeScanningAnalysisBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCodeScanningAnalysisBuilder sarifId(final String sarifId) {
        this.sarifId = sarifId;
        return this;
    }

    public GitHubCodeScanningAnalysisBuilder tool(final GitHubCodeScanningAnalysisTool tool) {
        this.tool = tool;
        return this;
    }

    public GitHubCodeScanningAnalysisBuilder deletable(final boolean deletable) {
        this.deletable = deletable;
        return this;
    }

    public GitHubCodeScanningAnalysisBuilder warning(final String warning) {
        this.warning = warning;
        return this;
    }

    public GitHubCodeScanningAnalysis build() {
        return new GitHubCodeScanningAnalysis(ref, commitSha, analysisKey, environment, category, error, createdAt, resultsCount, rulesCount, id, url, sarifId, tool, deletable, warning);
    }
}
