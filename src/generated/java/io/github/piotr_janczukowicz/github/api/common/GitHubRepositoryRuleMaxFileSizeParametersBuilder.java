package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryRuleMaxFileSizeParametersBuilder {

    private List<String> ignoredFilePaths;
    private long maxFileSize;

    private GitHubRepositoryRuleMaxFileSizeParametersBuilder() {}

    public static GitHubRepositoryRuleMaxFileSizeParametersBuilder builder() {
        return new GitHubRepositoryRuleMaxFileSizeParametersBuilder();
    }

    public static GitHubRepositoryRuleMaxFileSizeParametersBuilder builder(final GitHubRepositoryRuleMaxFileSizeParameters from) {
        return new GitHubRepositoryRuleMaxFileSizeParametersBuilder()
                .ignoredFilePaths(from.ignoredFilePaths())
                .maxFileSize(from.maxFileSize());
    }

    public GitHubRepositoryRuleMaxFileSizeParametersBuilder ignoredFilePaths(final List<String> ignoredFilePaths) {
        this.ignoredFilePaths = ignoredFilePaths;
        return this;
    }

    public GitHubRepositoryRuleMaxFileSizeParametersBuilder maxFileSize(final long maxFileSize) {
        this.maxFileSize = maxFileSize;
        return this;
    }

    public GitHubRepositoryRuleMaxFileSizeParameters build() {
        return new GitHubRepositoryRuleMaxFileSizeParameters(ignoredFilePaths, maxFileSize);
    }
}
