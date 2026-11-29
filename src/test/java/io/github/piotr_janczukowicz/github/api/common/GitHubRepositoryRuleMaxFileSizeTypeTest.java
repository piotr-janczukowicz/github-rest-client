package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleMaxFileSizeTypeTest extends AbstractOpenStringEnumTest<GitHubRepositoryRuleMaxFileSizeType> {

    GitHubRepositoryRuleMaxFileSizeTypeTest() {
        super(
                GitHubRepositoryRuleMaxFileSizeType.class,
                GitHubRepositoryRuleMaxFileSizeType::of,
                GitHubRepositoryRuleMaxFileSizeType::value,
                "unknown-value",
                GitHubRepositoryRuleMaxFileSizeType.UNRECOGNIZED);
    }
}
