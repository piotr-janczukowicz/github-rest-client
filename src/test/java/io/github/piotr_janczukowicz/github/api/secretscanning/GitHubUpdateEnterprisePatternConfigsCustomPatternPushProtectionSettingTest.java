package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateEnterprisePatternConfigsCustomPatternPushProtectionSettingTest
        extends AbstractClosedStringEnumTest<GitHubUpdateEnterprisePatternConfigsCustomPatternPushProtectionSetting> {

    GitHubUpdateEnterprisePatternConfigsCustomPatternPushProtectionSettingTest() {
        super(
                GitHubUpdateEnterprisePatternConfigsCustomPatternPushProtectionSetting.class,
                GitHubUpdateEnterprisePatternConfigsCustomPatternPushProtectionSetting::of,
                GitHubUpdateEnterprisePatternConfigsCustomPatternPushProtectionSetting::value,
                "unknown-value");
    }
}
