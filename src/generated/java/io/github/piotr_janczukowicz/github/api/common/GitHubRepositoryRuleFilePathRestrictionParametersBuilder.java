package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryRuleFilePathRestrictionParametersBuilder {

    private List<String> ignoredFilePaths;
    private List<String> restrictedFilePaths;

    private GitHubRepositoryRuleFilePathRestrictionParametersBuilder() {}

    public static GitHubRepositoryRuleFilePathRestrictionParametersBuilder builder() {
        return new GitHubRepositoryRuleFilePathRestrictionParametersBuilder();
    }

    public static GitHubRepositoryRuleFilePathRestrictionParametersBuilder builder(final GitHubRepositoryRuleFilePathRestrictionParameters from) {
        return new GitHubRepositoryRuleFilePathRestrictionParametersBuilder()
                .ignoredFilePaths(from.ignoredFilePaths())
                .restrictedFilePaths(from.restrictedFilePaths());
    }

    public GitHubRepositoryRuleFilePathRestrictionParametersBuilder ignoredFilePaths(final List<String> ignoredFilePaths) {
        this.ignoredFilePaths = ignoredFilePaths;
        return this;
    }

    public GitHubRepositoryRuleFilePathRestrictionParametersBuilder restrictedFilePaths(final List<String> restrictedFilePaths) {
        this.restrictedFilePaths = restrictedFilePaths;
        return this;
    }

    public GitHubRepositoryRuleFilePathRestrictionParameters build() {
        return new GitHubRepositoryRuleFilePathRestrictionParameters(ignoredFilePaths, restrictedFilePaths);
    }
}
