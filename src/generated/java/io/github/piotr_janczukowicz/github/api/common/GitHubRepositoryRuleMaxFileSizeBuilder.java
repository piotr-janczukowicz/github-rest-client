package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleMaxFileSizeBuilder {

    private GitHubRepositoryRuleMaxFileSizeType type;
    private GitHubRepositoryRuleMaxFileSizeParameters parameters;

    private GitHubRepositoryRuleMaxFileSizeBuilder() {}

    public static GitHubRepositoryRuleMaxFileSizeBuilder builder() {
        return new GitHubRepositoryRuleMaxFileSizeBuilder();
    }

    public static GitHubRepositoryRuleMaxFileSizeBuilder builder(final GitHubRepositoryRuleMaxFileSize from) {
        return new GitHubRepositoryRuleMaxFileSizeBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubRepositoryRuleMaxFileSizeBuilder type(final GitHubRepositoryRuleMaxFileSizeType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleMaxFileSizeBuilder parameters(final GitHubRepositoryRuleMaxFileSizeParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleMaxFileSize build() {
        return new GitHubRepositoryRuleMaxFileSize(type, parameters);
    }
}
