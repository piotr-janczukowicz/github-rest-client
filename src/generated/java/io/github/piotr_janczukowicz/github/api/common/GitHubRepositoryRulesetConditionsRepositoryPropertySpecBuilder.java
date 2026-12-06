package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryRulesetConditionsRepositoryPropertySpecBuilder {

    private String name;
    private List<String> propertyValues;
    private GitHubRepositoryRulesetConditionsRepositoryPropertySource source;

    private GitHubRepositoryRulesetConditionsRepositoryPropertySpecBuilder() {}

    public static GitHubRepositoryRulesetConditionsRepositoryPropertySpecBuilder builder() {
        return new GitHubRepositoryRulesetConditionsRepositoryPropertySpecBuilder();
    }

    public static GitHubRepositoryRulesetConditionsRepositoryPropertySpecBuilder builder(final GitHubRepositoryRulesetConditionsRepositoryPropertySpec from) {
        return new GitHubRepositoryRulesetConditionsRepositoryPropertySpecBuilder()
                .name(from.name())
                .propertyValues(from.propertyValues())
                .source(from.source());
    }

    public GitHubRepositoryRulesetConditionsRepositoryPropertySpecBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubRepositoryRulesetConditionsRepositoryPropertySpecBuilder propertyValues(final List<String> propertyValues) {
        this.propertyValues = propertyValues;
        return this;
    }

    public GitHubRepositoryRulesetConditionsRepositoryPropertySpecBuilder source(final GitHubRepositoryRulesetConditionsRepositoryPropertySource source) {
        this.source = source;
        return this;
    }

    public GitHubRepositoryRulesetConditionsRepositoryPropertySpec build() {
        return new GitHubRepositoryRulesetConditionsRepositoryPropertySpec(name, propertyValues, source);
    }
}
