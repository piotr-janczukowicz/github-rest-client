package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleMaxFilePathLengthTypeTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRuleMaxFilePathLengthType> {

    GitHubRepositoryRuleMaxFilePathLengthTypeTest() {
        super(
                GitHubRepositoryRuleMaxFilePathLengthType.class,
                GitHubRepositoryRuleMaxFilePathLengthType::of,
                GitHubRepositoryRuleMaxFilePathLengthType::value,
                "unknown-value",
                GitHubRepositoryRuleMaxFilePathLengthType.UNRECOGNIZED);
    }
}
