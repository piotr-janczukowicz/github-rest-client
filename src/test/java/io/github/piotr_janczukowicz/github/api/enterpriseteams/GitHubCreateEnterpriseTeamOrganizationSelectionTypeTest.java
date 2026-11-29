package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateEnterpriseTeamOrganizationSelectionTypeTest
        extends AbstractClosedStringEnumTest<GitHubCreateEnterpriseTeamOrganizationSelectionType> {

    GitHubCreateEnterpriseTeamOrganizationSelectionTypeTest() {
        super(
                GitHubCreateEnterpriseTeamOrganizationSelectionType.class,
                GitHubCreateEnterpriseTeamOrganizationSelectionType::of,
                GitHubCreateEnterpriseTeamOrganizationSelectionType::value,
                "unknown-value");
    }
}
