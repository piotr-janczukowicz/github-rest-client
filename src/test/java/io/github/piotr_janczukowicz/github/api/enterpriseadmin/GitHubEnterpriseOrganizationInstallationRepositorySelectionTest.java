package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubEnterpriseOrganizationInstallationRepositorySelectionTest
        extends AbstractOpenStringEnumTest<GitHubEnterpriseOrganizationInstallationRepositorySelection> {

    GitHubEnterpriseOrganizationInstallationRepositorySelectionTest() {
        super(
                GitHubEnterpriseOrganizationInstallationRepositorySelection.class,
                GitHubEnterpriseOrganizationInstallationRepositorySelection::of,
                GitHubEnterpriseOrganizationInstallationRepositorySelection::value,
                "unknown-value",
                GitHubEnterpriseOrganizationInstallationRepositorySelection.UNRECOGNIZED);
    }
}
