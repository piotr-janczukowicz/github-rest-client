package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleRulesetInfoSourceTypeTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRuleRulesetInfoSourceType> {

    GitHubRepositoryRuleRulesetInfoSourceTypeTest() {
        super(
                GitHubRepositoryRuleRulesetInfoSourceType.class,
                GitHubRepositoryRuleRulesetInfoSourceType::of,
                GitHubRepositoryRuleRulesetInfoSourceType::value,
                "unknown-value",
                GitHubRepositoryRuleRulesetInfoSourceType.UNRECOGNIZED);
    }
}
