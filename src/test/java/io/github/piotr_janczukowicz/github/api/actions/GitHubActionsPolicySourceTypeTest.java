package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubActionsPolicySourceTypeTest extends AbstractOpenStringEnumTest<GitHubActionsPolicySourceType> {

    GitHubActionsPolicySourceTypeTest() {
        super(
                GitHubActionsPolicySourceType.class,
                GitHubActionsPolicySourceType::of,
                GitHubActionsPolicySourceType::value,
                "unknown-value",
                GitHubActionsPolicySourceType.UNRECOGNIZED);
    }
}
