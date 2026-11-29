package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleLicenseComplianceScanningTypeTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRuleLicenseComplianceScanningType> {

    GitHubRepositoryRuleLicenseComplianceScanningTypeTest() {
        super(
                GitHubRepositoryRuleLicenseComplianceScanningType.class,
                GitHubRepositoryRuleLicenseComplianceScanningType::of,
                GitHubRepositoryRuleLicenseComplianceScanningType::value,
                "unknown-value",
                GitHubRepositoryRuleLicenseComplianceScanningType.UNRECOGNIZED);
    }
}
