package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSecretScanningPushProtectionBypassReasonTest
        extends AbstractOpenStringEnumTest<GitHubSecretScanningPushProtectionBypassReason> {

    GitHubSecretScanningPushProtectionBypassReasonTest() {
        super(
                GitHubSecretScanningPushProtectionBypassReason.class,
                GitHubSecretScanningPushProtectionBypassReason::of,
                GitHubSecretScanningPushProtectionBypassReason::value,
                "unknown-value",
                GitHubSecretScanningPushProtectionBypassReason.UNRECOGNIZED);
    }
}
