package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSecretScanningCustomPatternBulkDryRunStatusStatusTest
        extends AbstractOpenStringEnumTest<GitHubSecretScanningCustomPatternBulkDryRunStatusStatus> {

    GitHubSecretScanningCustomPatternBulkDryRunStatusStatusTest() {
        super(
                GitHubSecretScanningCustomPatternBulkDryRunStatusStatus.class,
                GitHubSecretScanningCustomPatternBulkDryRunStatusStatus::of,
                GitHubSecretScanningCustomPatternBulkDryRunStatusStatus::value,
                "unknown-value",
                GitHubSecretScanningCustomPatternBulkDryRunStatusStatus.UNRECOGNIZED);
    }
}
