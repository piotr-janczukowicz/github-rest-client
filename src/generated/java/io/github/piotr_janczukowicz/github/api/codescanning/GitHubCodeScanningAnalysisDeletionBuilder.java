package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeScanningAnalysisDeletionBuilder {

    private String nextAnalysisUrl;
    private String confirmDeleteUrl;

    private GitHubCodeScanningAnalysisDeletionBuilder() {}

    public static GitHubCodeScanningAnalysisDeletionBuilder builder() {
        return new GitHubCodeScanningAnalysisDeletionBuilder();
    }

    public static GitHubCodeScanningAnalysisDeletionBuilder builder(final GitHubCodeScanningAnalysisDeletion from) {
        return new GitHubCodeScanningAnalysisDeletionBuilder()
                .nextAnalysisUrl(from.nextAnalysisUrl())
                .confirmDeleteUrl(from.confirmDeleteUrl());
    }

    public GitHubCodeScanningAnalysisDeletionBuilder nextAnalysisUrl(final String nextAnalysisUrl) {
        this.nextAnalysisUrl = nextAnalysisUrl;
        return this;
    }

    public GitHubCodeScanningAnalysisDeletionBuilder confirmDeleteUrl(final String confirmDeleteUrl) {
        this.confirmDeleteUrl = confirmDeleteUrl;
        return this;
    }

    public GitHubCodeScanningAnalysisDeletion build() {
        return new GitHubCodeScanningAnalysisDeletion(nextAnalysisUrl, confirmDeleteUrl);
    }
}
