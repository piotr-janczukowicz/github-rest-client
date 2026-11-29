package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCheckLicenseComplianceForPackagesPurlResultStatusTest
        extends AbstractOpenStringEnumTest<GitHubCheckLicenseComplianceForPackagesPurlResultStatus> {

    GitHubCheckLicenseComplianceForPackagesPurlResultStatusTest() {
        super(
                GitHubCheckLicenseComplianceForPackagesPurlResultStatus.class,
                GitHubCheckLicenseComplianceForPackagesPurlResultStatus::of,
                GitHubCheckLicenseComplianceForPackagesPurlResultStatus::value,
                "unknown-value",
                GitHubCheckLicenseComplianceForPackagesPurlResultStatus.UNRECOGNIZED);
    }
}
