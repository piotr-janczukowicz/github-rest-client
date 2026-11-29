package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSecretScanningCustomPatternPushProtectionSettingTest
        extends AbstractOpenStringEnumTest<GitHubSecretScanningCustomPatternPushProtectionSetting> {

    GitHubSecretScanningCustomPatternPushProtectionSettingTest() {
        super(
                GitHubSecretScanningCustomPatternPushProtectionSetting.class,
                GitHubSecretScanningCustomPatternPushProtectionSetting::of,
                GitHubSecretScanningCustomPatternPushProtectionSetting::value,
                "unknown-value",
                GitHubSecretScanningCustomPatternPushProtectionSetting.UNRECOGNIZED);
    }
}
