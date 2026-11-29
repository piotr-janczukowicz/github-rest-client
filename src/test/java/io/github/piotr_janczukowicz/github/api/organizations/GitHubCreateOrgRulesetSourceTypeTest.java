package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateOrgRulesetSourceTypeTest extends AbstractClosedStringEnumTest<GitHubCreateOrgRulesetSourceType> {

    GitHubCreateOrgRulesetSourceTypeTest() {
        super(
                GitHubCreateOrgRulesetSourceType.class,
                GitHubCreateOrgRulesetSourceType::of,
                GitHubCreateOrgRulesetSourceType::value,
                "unknown-value");
    }
}
