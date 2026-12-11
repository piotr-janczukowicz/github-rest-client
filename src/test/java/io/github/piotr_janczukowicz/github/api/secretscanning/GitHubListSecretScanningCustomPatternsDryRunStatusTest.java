package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListSecretScanningCustomPatternsDryRunStatusTest
        extends AbstractClosedStringEnumTest<GitHubListSecretScanningCustomPatternsDryRunStatus> {

    GitHubListSecretScanningCustomPatternsDryRunStatusTest() {
        super(
                GitHubListSecretScanningCustomPatternsDryRunStatus.class,
                GitHubListSecretScanningCustomPatternsDryRunStatus::of,
                GitHubListSecretScanningCustomPatternsDryRunStatus::value,
                "unknown-value");
    }
}
