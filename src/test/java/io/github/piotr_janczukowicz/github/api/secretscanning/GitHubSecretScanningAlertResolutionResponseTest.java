package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSecretScanningAlertResolutionResponseTest
        extends AbstractOpenStringEnumTest<GitHubSecretScanningAlertResolutionResponse> {

    GitHubSecretScanningAlertResolutionResponseTest() {
        super(
                GitHubSecretScanningAlertResolutionResponse.class,
                GitHubSecretScanningAlertResolutionResponse::of,
                GitHubSecretScanningAlertResolutionResponse::value,
                "unknown-value",
                GitHubSecretScanningAlertResolutionResponse.UNRECOGNIZED);
    }
}
