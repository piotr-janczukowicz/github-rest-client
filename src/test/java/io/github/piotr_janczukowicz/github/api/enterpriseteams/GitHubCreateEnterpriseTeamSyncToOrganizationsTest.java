package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateEnterpriseTeamSyncToOrganizationsTest
        extends AbstractClosedStringEnumTest<GitHubCreateEnterpriseTeamSyncToOrganizations> {

    GitHubCreateEnterpriseTeamSyncToOrganizationsTest() {
        super(
                GitHubCreateEnterpriseTeamSyncToOrganizations.class,
                GitHubCreateEnterpriseTeamSyncToOrganizations::of,
                GitHubCreateEnterpriseTeamSyncToOrganizations::value,
                "unknown-value");
    }
}
