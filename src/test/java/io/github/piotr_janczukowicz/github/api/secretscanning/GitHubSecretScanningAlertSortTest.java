package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSecretScanningAlertSortTest extends AbstractClosedStringEnumTest<GitHubSecretScanningAlertSort> {

    GitHubSecretScanningAlertSortTest() {
        super(
                GitHubSecretScanningAlertSort.class,
                GitHubSecretScanningAlertSort::of,
                GitHubSecretScanningAlertSort::value,
                "unknown-value");
    }
}
