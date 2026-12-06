package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryRuleParamsDismissalRestrictionBuilder {

    private List<GitHubRepositoryRuleParamsActor> allowedActors;
    private boolean enabled;

    private GitHubRepositoryRuleParamsDismissalRestrictionBuilder() {}

    public static GitHubRepositoryRuleParamsDismissalRestrictionBuilder builder() {
        return new GitHubRepositoryRuleParamsDismissalRestrictionBuilder();
    }

    public static GitHubRepositoryRuleParamsDismissalRestrictionBuilder builder(final GitHubRepositoryRuleParamsDismissalRestriction from) {
        return new GitHubRepositoryRuleParamsDismissalRestrictionBuilder()
                .allowedActors(from.allowedActors())
                .enabled(from.enabled());
    }

    public GitHubRepositoryRuleParamsDismissalRestrictionBuilder allowedActors(final List<GitHubRepositoryRuleParamsActor> allowedActors) {
        this.allowedActors = allowedActors;
        return this;
    }

    public GitHubRepositoryRuleParamsDismissalRestrictionBuilder enabled(final boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubRepositoryRuleParamsDismissalRestriction build() {
        return new GitHubRepositoryRuleParamsDismissalRestriction(allowedActors, enabled);
    }
}
