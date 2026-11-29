package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCheckLicenseComplianceForPackagesPurlResultReasonTest
        extends AbstractOpenStringEnumTest<GitHubCheckLicenseComplianceForPackagesPurlResultReason> {

    GitHubCheckLicenseComplianceForPackagesPurlResultReasonTest() {
        super(
                GitHubCheckLicenseComplianceForPackagesPurlResultReason.class,
                GitHubCheckLicenseComplianceForPackagesPurlResultReason::of,
                GitHubCheckLicenseComplianceForPackagesPurlResultReason::value,
                "unknown-value",
                GitHubCheckLicenseComplianceForPackagesPurlResultReason.UNRECOGNIZED);
    }
}
