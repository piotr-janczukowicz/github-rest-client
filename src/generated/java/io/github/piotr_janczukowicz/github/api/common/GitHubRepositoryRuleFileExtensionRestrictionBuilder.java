package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleFileExtensionRestrictionBuilder {

    private GitHubRepositoryRuleFileExtensionRestrictionType type;
    private GitHubRepositoryRuleFileExtensionRestrictionParameters parameters;

    private GitHubRepositoryRuleFileExtensionRestrictionBuilder() {}

    public static GitHubRepositoryRuleFileExtensionRestrictionBuilder builder() {
        return new GitHubRepositoryRuleFileExtensionRestrictionBuilder();
    }

    public static GitHubRepositoryRuleFileExtensionRestrictionBuilder builder(final GitHubRepositoryRuleFileExtensionRestriction from) {
        return new GitHubRepositoryRuleFileExtensionRestrictionBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubRepositoryRuleFileExtensionRestrictionBuilder type(final GitHubRepositoryRuleFileExtensionRestrictionType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleFileExtensionRestrictionBuilder parameters(final GitHubRepositoryRuleFileExtensionRestrictionParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleFileExtensionRestriction build() {
        return new GitHubRepositoryRuleFileExtensionRestriction(type, parameters);
    }
}
