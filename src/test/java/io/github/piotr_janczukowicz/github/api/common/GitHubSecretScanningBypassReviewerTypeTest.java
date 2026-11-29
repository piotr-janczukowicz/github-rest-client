package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSecretScanningBypassReviewerTypeTest
        extends AbstractOpenStringEnumTest<GitHubSecretScanningBypassReviewerType> {

    GitHubSecretScanningBypassReviewerTypeTest() {
        super(
                GitHubSecretScanningBypassReviewerType.class,
                GitHubSecretScanningBypassReviewerType::of,
                GitHubSecretScanningBypassReviewerType::value,
                "unknown-value",
                GitHubSecretScanningBypassReviewerType.UNRECOGNIZED);
    }
}
