package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSecretScanningCustomPatternValidationErrorCodeTest
        extends AbstractOpenStringEnumTest<GitHubSecretScanningCustomPatternValidationErrorCode> {

    GitHubSecretScanningCustomPatternValidationErrorCodeTest() {
        super(
                GitHubSecretScanningCustomPatternValidationErrorCode.class,
                GitHubSecretScanningCustomPatternValidationErrorCode::of,
                GitHubSecretScanningCustomPatternValidationErrorCode::value,
                "unknown-value",
                GitHubSecretScanningCustomPatternValidationErrorCode.UNRECOGNIZED);
    }
}
