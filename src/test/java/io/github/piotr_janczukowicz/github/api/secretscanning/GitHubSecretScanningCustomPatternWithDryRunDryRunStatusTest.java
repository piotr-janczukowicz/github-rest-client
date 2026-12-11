package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSecretScanningCustomPatternWithDryRunDryRunStatusTest
        extends AbstractOpenStringEnumTest<GitHubSecretScanningCustomPatternWithDryRunDryRunStatus> {

    GitHubSecretScanningCustomPatternWithDryRunDryRunStatusTest() {
        super(
                GitHubSecretScanningCustomPatternWithDryRunDryRunStatus.class,
                GitHubSecretScanningCustomPatternWithDryRunDryRunStatus::of,
                GitHubSecretScanningCustomPatternWithDryRunDryRunStatus::value,
                "unknown-value",
                GitHubSecretScanningCustomPatternWithDryRunDryRunStatus.UNRECOGNIZED);
    }
}
