package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeScanningDefaultSetupThreatModelTest
        extends AbstractOpenStringEnumTest<GitHubCodeScanningDefaultSetupThreatModel> {

    GitHubCodeScanningDefaultSetupThreatModelTest() {
        super(
                GitHubCodeScanningDefaultSetupThreatModel.class,
                GitHubCodeScanningDefaultSetupThreatModel::of,
                GitHubCodeScanningDefaultSetupThreatModel::value,
                "unknown-value",
                GitHubCodeScanningDefaultSetupThreatModel.UNRECOGNIZED);
    }
}
