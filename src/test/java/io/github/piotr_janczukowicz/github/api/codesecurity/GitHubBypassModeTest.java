package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubBypassModeTest extends AbstractOpenStringEnumTest<GitHubBypassMode> {

    GitHubBypassModeTest() {
        super(
                GitHubBypassMode.class,
                GitHubBypassMode::of,
                GitHubBypassMode::value,
                "unknown-value",
                GitHubBypassMode.UNRECOGNIZED);
    }
}
