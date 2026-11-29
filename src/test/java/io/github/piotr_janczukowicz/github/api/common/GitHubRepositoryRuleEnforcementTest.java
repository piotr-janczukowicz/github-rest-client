package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleEnforcementTest extends AbstractOpenStringEnumTest<GitHubRepositoryRuleEnforcement> {

    GitHubRepositoryRuleEnforcementTest() {
        super(
                GitHubRepositoryRuleEnforcement.class,
                GitHubRepositoryRuleEnforcement::of,
                GitHubRepositoryRuleEnforcement::value,
                "unknown-value",
                GitHubRepositoryRuleEnforcement.UNRECOGNIZED);
    }
}
