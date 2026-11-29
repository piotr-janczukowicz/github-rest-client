package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRulesetSourceTypeTest extends AbstractOpenStringEnumTest<GitHubRulesetSourceType> {

    GitHubRulesetSourceTypeTest() {
        super(
                GitHubRulesetSourceType.class,
                GitHubRulesetSourceType::of,
                GitHubRulesetSourceType::value,
                "unknown-value",
                GitHubRulesetSourceType.UNRECOGNIZED);
    }
}
