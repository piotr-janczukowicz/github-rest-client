package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeScanningAnalysisToolBuilder {

    private String name;
    private String version;
    private String guid;

    private GitHubCodeScanningAnalysisToolBuilder() {}

    public static GitHubCodeScanningAnalysisToolBuilder builder() {
        return new GitHubCodeScanningAnalysisToolBuilder();
    }

    public static GitHubCodeScanningAnalysisToolBuilder builder(final GitHubCodeScanningAnalysisTool from) {
        return new GitHubCodeScanningAnalysisToolBuilder()
                .name(from.name())
                .version(from.version())
                .guid(from.guid());
    }

    public GitHubCodeScanningAnalysisToolBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCodeScanningAnalysisToolBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubCodeScanningAnalysisToolBuilder guid(final String guid) {
        this.guid = guid;
        return this;
    }

    public GitHubCodeScanningAnalysisTool build() {
        return new GitHubCodeScanningAnalysisTool(name, version, guid);
    }
}
