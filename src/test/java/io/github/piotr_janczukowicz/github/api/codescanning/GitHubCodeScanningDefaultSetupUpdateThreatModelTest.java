package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCodeScanningDefaultSetupUpdateThreatModelTest
        extends AbstractClosedStringEnumTest<GitHubCodeScanningDefaultSetupUpdateThreatModel> {

    GitHubCodeScanningDefaultSetupUpdateThreatModelTest() {
        super(
                GitHubCodeScanningDefaultSetupUpdateThreatModel.class,
                GitHubCodeScanningDefaultSetupUpdateThreatModel::of,
                GitHubCodeScanningDefaultSetupUpdateThreatModel::value,
                "unknown-value");
    }
}
