package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateEnterpriseRulesetTargetTest
        extends AbstractClosedStringEnumTest<GitHubCreateEnterpriseRulesetTarget> {

    GitHubCreateEnterpriseRulesetTargetTest() {
        super(
                GitHubCreateEnterpriseRulesetTarget.class,
                GitHubCreateEnterpriseRulesetTarget::of,
                GitHubCreateEnterpriseRulesetTarget::value,
                "unknown-value");
    }
}
