package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleFilePathRestrictionTypeTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRuleFilePathRestrictionType> {

    GitHubRepositoryRuleFilePathRestrictionTypeTest() {
        super(
                GitHubRepositoryRuleFilePathRestrictionType.class,
                GitHubRepositoryRuleFilePathRestrictionType::of,
                GitHubRepositoryRuleFilePathRestrictionType::value,
                "unknown-value",
                GitHubRepositoryRuleFilePathRestrictionType.UNRECOGNIZED);
    }
}
