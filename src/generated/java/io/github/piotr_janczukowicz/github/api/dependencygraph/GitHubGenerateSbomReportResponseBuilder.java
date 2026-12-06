package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGenerateSbomReportResponseBuilder {

    private String sbomUrl;

    private GitHubGenerateSbomReportResponseBuilder() {}

    public static GitHubGenerateSbomReportResponseBuilder builder() {
        return new GitHubGenerateSbomReportResponseBuilder();
    }

    public static GitHubGenerateSbomReportResponseBuilder builder(final GitHubGenerateSbomReportResponse from) {
        return new GitHubGenerateSbomReportResponseBuilder()
                .sbomUrl(from.sbomUrl());
    }

    public GitHubGenerateSbomReportResponseBuilder sbomUrl(final String sbomUrl) {
        this.sbomUrl = sbomUrl;
        return this;
    }

    public GitHubGenerateSbomReportResponse build() {
        return new GitHubGenerateSbomReportResponse(sbomUrl);
    }
}
