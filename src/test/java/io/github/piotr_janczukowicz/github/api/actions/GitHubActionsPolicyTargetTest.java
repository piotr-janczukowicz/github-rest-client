package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubActionsPolicyTargetTest extends AbstractOpenStringEnumTest<GitHubActionsPolicyTarget> {

    GitHubActionsPolicyTargetTest() {
        super(
                GitHubActionsPolicyTarget.class,
                GitHubActionsPolicyTarget::of,
                GitHubActionsPolicyTarget::value,
                "unknown-value",
                GitHubActionsPolicyTarget.UNRECOGNIZED);
    }
}
