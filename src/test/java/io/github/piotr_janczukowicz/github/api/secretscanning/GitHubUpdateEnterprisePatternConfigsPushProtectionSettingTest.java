package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateEnterprisePatternConfigsPushProtectionSettingTest
        extends AbstractClosedStringEnumTest<GitHubUpdateEnterprisePatternConfigsPushProtectionSetting> {

    GitHubUpdateEnterprisePatternConfigsPushProtectionSettingTest() {
        super(
                GitHubUpdateEnterprisePatternConfigsPushProtectionSetting.class,
                GitHubUpdateEnterprisePatternConfigsPushProtectionSetting::of,
                GitHubUpdateEnterprisePatternConfigsPushProtectionSetting::value,
                "unknown-value");
    }
}
