package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateEnterpriseTeamSyncToOrganizationsTest
        extends AbstractClosedStringEnumTest<GitHubUpdateEnterpriseTeamSyncToOrganizations> {

    GitHubUpdateEnterpriseTeamSyncToOrganizationsTest() {
        super(
                GitHubUpdateEnterpriseTeamSyncToOrganizations.class,
                GitHubUpdateEnterpriseTeamSyncToOrganizations::of,
                GitHubUpdateEnterpriseTeamSyncToOrganizations::value,
                "unknown-value");
    }
}
