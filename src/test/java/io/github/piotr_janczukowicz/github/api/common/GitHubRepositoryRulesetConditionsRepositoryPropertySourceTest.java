package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRulesetConditionsRepositoryPropertySourceTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRulesetConditionsRepositoryPropertySource> {

    GitHubRepositoryRulesetConditionsRepositoryPropertySourceTest() {
        super(
                GitHubRepositoryRulesetConditionsRepositoryPropertySource.class,
                GitHubRepositoryRulesetConditionsRepositoryPropertySource::of,
                GitHubRepositoryRulesetConditionsRepositoryPropertySource::value,
                "unknown-value",
                GitHubRepositoryRulesetConditionsRepositoryPropertySource.UNRECOGNIZED);
    }
}
