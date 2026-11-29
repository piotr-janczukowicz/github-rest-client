package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeScanningSarifsStatusProcessingStatusTest
        extends AbstractOpenStringEnumTest<GitHubCodeScanningSarifsStatusProcessingStatus> {

    GitHubCodeScanningSarifsStatusProcessingStatusTest() {
        super(
                GitHubCodeScanningSarifsStatusProcessingStatus.class,
                GitHubCodeScanningSarifsStatusProcessingStatus::of,
                GitHubCodeScanningSarifsStatusProcessingStatus::value,
                "unknown-value",
                GitHubCodeScanningSarifsStatusProcessingStatus.UNRECOGNIZED);
    }
}
