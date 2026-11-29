package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubEnabledOrganizationsTest extends AbstractOpenStringEnumTest<GitHubEnabledOrganizations> {

    GitHubEnabledOrganizationsTest() {
        super(
                GitHubEnabledOrganizations.class,
                GitHubEnabledOrganizations::of,
                GitHubEnabledOrganizations::value,
                "unknown-value",
                GitHubEnabledOrganizations.UNRECOGNIZED);
    }
}
