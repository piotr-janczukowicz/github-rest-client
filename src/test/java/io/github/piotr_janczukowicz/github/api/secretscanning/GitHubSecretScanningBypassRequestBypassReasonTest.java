package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSecretScanningBypassRequestBypassReasonTest
        extends AbstractOpenStringEnumTest<GitHubSecretScanningBypassRequestBypassReason> {

    GitHubSecretScanningBypassRequestBypassReasonTest() {
        super(
                GitHubSecretScanningBypassRequestBypassReason.class,
                GitHubSecretScanningBypassRequestBypassReason::of,
                GitHubSecretScanningBypassRequestBypassReason::value,
                "unknown-value",
                GitHubSecretScanningBypassRequestBypassReason.UNRECOGNIZED);
    }
}
