package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleFilePathRestrictionBuilder {

    private GitHubRepositoryRuleFilePathRestrictionType type;
    private GitHubRepositoryRuleFilePathRestrictionParameters parameters;

    private GitHubRepositoryRuleFilePathRestrictionBuilder() {}

    public static GitHubRepositoryRuleFilePathRestrictionBuilder builder() {
        return new GitHubRepositoryRuleFilePathRestrictionBuilder();
    }

    public static GitHubRepositoryRuleFilePathRestrictionBuilder builder(final GitHubRepositoryRuleFilePathRestriction from) {
        return new GitHubRepositoryRuleFilePathRestrictionBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubRepositoryRuleFilePathRestrictionBuilder type(final GitHubRepositoryRuleFilePathRestrictionType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleFilePathRestrictionBuilder parameters(final GitHubRepositoryRuleFilePathRestrictionParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleFilePathRestriction build() {
        return new GitHubRepositoryRuleFilePathRestriction(type, parameters);
    }
}
