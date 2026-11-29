package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSecretScanningCustomPatternPushProtectionTest
        extends AbstractClosedStringEnumTest<GitHubSecretScanningCustomPatternPushProtection> {

    GitHubSecretScanningCustomPatternPushProtectionTest() {
        super(
                GitHubSecretScanningCustomPatternPushProtection.class,
                GitHubSecretScanningCustomPatternPushProtection::of,
                GitHubSecretScanningCustomPatternPushProtection::value,
                "unknown-value");
    }
}
