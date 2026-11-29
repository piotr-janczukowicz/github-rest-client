package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSecretScanningPatternPushProtectionSettingTest
        extends AbstractOpenStringEnumTest<GitHubSecretScanningPatternPushProtectionSetting> {

    GitHubSecretScanningPatternPushProtectionSettingTest() {
        super(
                GitHubSecretScanningPatternPushProtectionSetting.class,
                GitHubSecretScanningPatternPushProtectionSetting::of,
                GitHubSecretScanningPatternPushProtectionSetting::value,
                "unknown-value",
                GitHubSecretScanningPatternPushProtectionSetting.UNRECOGNIZED);
    }
}
