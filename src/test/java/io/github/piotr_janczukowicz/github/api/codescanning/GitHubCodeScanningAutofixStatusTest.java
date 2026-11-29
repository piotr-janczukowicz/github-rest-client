package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeScanningAutofixStatusTest extends AbstractOpenStringEnumTest<GitHubCodeScanningAutofixStatus> {

    GitHubCodeScanningAutofixStatusTest() {
        super(
                GitHubCodeScanningAutofixStatus.class,
                GitHubCodeScanningAutofixStatus::of,
                GitHubCodeScanningAutofixStatus::value,
                "unknown-value",
                GitHubCodeScanningAutofixStatus.UNRECOGNIZED);
    }
}
