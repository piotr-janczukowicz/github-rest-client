package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleUpdateTypeTest extends AbstractOpenStringEnumTest<GitHubRepositoryRuleUpdateType> {

    GitHubRepositoryRuleUpdateTypeTest() {
        super(
                GitHubRepositoryRuleUpdateType.class,
                GitHubRepositoryRuleUpdateType::of,
                GitHubRepositoryRuleUpdateType::value,
                "unknown-value",
                GitHubRepositoryRuleUpdateType.UNRECOGNIZED);
    }
}
