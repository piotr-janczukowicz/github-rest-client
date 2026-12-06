package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleRequiredSignaturesBuilder {

    private GitHubRepositoryRuleRequiredSignaturesType type;

    private GitHubRepositoryRuleRequiredSignaturesBuilder() {}

    public static GitHubRepositoryRuleRequiredSignaturesBuilder builder() {
        return new GitHubRepositoryRuleRequiredSignaturesBuilder();
    }

    public static GitHubRepositoryRuleRequiredSignaturesBuilder builder(final GitHubRepositoryRuleRequiredSignatures from) {
        return new GitHubRepositoryRuleRequiredSignaturesBuilder()
                .type(from.type());
    }

    public GitHubRepositoryRuleRequiredSignaturesBuilder type(final GitHubRepositoryRuleRequiredSignaturesType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleRequiredSignatures build() {
        return new GitHubRepositoryRuleRequiredSignatures(type);
    }
}
