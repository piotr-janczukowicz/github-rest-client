package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateEnterpriseTeamOrganizationSelectionTypeTest
        extends AbstractClosedStringEnumTest<GitHubUpdateEnterpriseTeamOrganizationSelectionType> {

    GitHubUpdateEnterpriseTeamOrganizationSelectionTypeTest() {
        super(
                GitHubUpdateEnterpriseTeamOrganizationSelectionType.class,
                GitHubUpdateEnterpriseTeamOrganizationSelectionType::of,
                GitHubUpdateEnterpriseTeamOrganizationSelectionType::value,
                "unknown-value");
    }
}
