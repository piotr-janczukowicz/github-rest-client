package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateEnterpriseRulesetTargetTest
        extends AbstractClosedStringEnumTest<GitHubUpdateEnterpriseRulesetTarget> {

    GitHubUpdateEnterpriseRulesetTargetTest() {
        super(
                GitHubUpdateEnterpriseRulesetTarget.class,
                GitHubUpdateEnterpriseRulesetTarget::of,
                GitHubUpdateEnterpriseRulesetTarget::value,
                "unknown-value");
    }
}
