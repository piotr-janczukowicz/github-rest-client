package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleFileExtensionRestrictionTypeTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRuleFileExtensionRestrictionType> {

    GitHubRepositoryRuleFileExtensionRestrictionTypeTest() {
        super(
                GitHubRepositoryRuleFileExtensionRestrictionType.class,
                GitHubRepositoryRuleFileExtensionRestrictionType::of,
                GitHubRepositoryRuleFileExtensionRestrictionType::value,
                "unknown-value",
                GitHubRepositoryRuleFileExtensionRestrictionType.UNRECOGNIZED);
    }
}
