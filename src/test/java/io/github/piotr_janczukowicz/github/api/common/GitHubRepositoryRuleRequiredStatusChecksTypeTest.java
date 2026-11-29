package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleRequiredStatusChecksTypeTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRuleRequiredStatusChecksType> {

    GitHubRepositoryRuleRequiredStatusChecksTypeTest() {
        super(
                GitHubRepositoryRuleRequiredStatusChecksType.class,
                GitHubRepositoryRuleRequiredStatusChecksType::of,
                GitHubRepositoryRuleRequiredStatusChecksType::value,
                "unknown-value",
                GitHubRepositoryRuleRequiredStatusChecksType.UNRECOGNIZED);
    }
}
