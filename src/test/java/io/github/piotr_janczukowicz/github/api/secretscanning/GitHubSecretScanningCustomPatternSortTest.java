package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSecretScanningCustomPatternSortTest
        extends AbstractClosedStringEnumTest<GitHubSecretScanningCustomPatternSort> {

    GitHubSecretScanningCustomPatternSortTest() {
        super(
                GitHubSecretScanningCustomPatternSort.class,
                GitHubSecretScanningCustomPatternSort::of,
                GitHubSecretScanningCustomPatternSort::value,
                "unknown-value");
    }
}
