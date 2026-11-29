package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleCreationTypeTest extends AbstractOpenStringEnumTest<GitHubRepositoryRuleCreationType> {

    GitHubRepositoryRuleCreationTypeTest() {
        super(
                GitHubRepositoryRuleCreationType.class,
                GitHubRepositoryRuleCreationType::of,
                GitHubRepositoryRuleCreationType::value,
                "unknown-value",
                GitHubRepositoryRuleCreationType.UNRECOGNIZED);
    }
}
