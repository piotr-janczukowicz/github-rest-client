package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrganizationPatRepositorySelectionTest
        extends AbstractOpenStringEnumTest<GitHubOrganizationPatRepositorySelection> {

    GitHubOrganizationPatRepositorySelectionTest() {
        super(
                GitHubOrganizationPatRepositorySelection.class,
                GitHubOrganizationPatRepositorySelection::of,
                GitHubOrganizationPatRepositorySelection::value,
                "unknown-value",
                GitHubOrganizationPatRepositorySelection.UNRECOGNIZED);
    }
}
