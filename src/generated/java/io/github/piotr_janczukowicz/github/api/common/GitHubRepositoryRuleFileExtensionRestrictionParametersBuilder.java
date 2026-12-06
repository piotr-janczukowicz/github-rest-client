package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryRuleFileExtensionRestrictionParametersBuilder {

    private List<String> restrictedFileExtensions;

    private GitHubRepositoryRuleFileExtensionRestrictionParametersBuilder() {}

    public static GitHubRepositoryRuleFileExtensionRestrictionParametersBuilder builder() {
        return new GitHubRepositoryRuleFileExtensionRestrictionParametersBuilder();
    }

    public static GitHubRepositoryRuleFileExtensionRestrictionParametersBuilder builder(final GitHubRepositoryRuleFileExtensionRestrictionParameters from) {
        return new GitHubRepositoryRuleFileExtensionRestrictionParametersBuilder()
                .restrictedFileExtensions(from.restrictedFileExtensions());
    }

    public GitHubRepositoryRuleFileExtensionRestrictionParametersBuilder restrictedFileExtensions(final List<String> restrictedFileExtensions) {
        this.restrictedFileExtensions = restrictedFileExtensions;
        return this;
    }

    public GitHubRepositoryRuleFileExtensionRestrictionParameters build() {
        return new GitHubRepositoryRuleFileExtensionRestrictionParameters(restrictedFileExtensions);
    }
}
