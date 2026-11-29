package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSecretScanningDelegatedBypassModeTest
        extends AbstractOpenStringEnumTest<GitHubSecretScanningDelegatedBypassMode> {

    GitHubSecretScanningDelegatedBypassModeTest() {
        super(
                GitHubSecretScanningDelegatedBypassMode.class,
                GitHubSecretScanningDelegatedBypassMode::of,
                GitHubSecretScanningDelegatedBypassMode::value,
                "unknown-value",
                GitHubSecretScanningDelegatedBypassMode.UNRECOGNIZED);
    }
}
