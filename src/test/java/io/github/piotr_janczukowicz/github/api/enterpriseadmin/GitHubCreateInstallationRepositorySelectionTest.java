package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateInstallationRepositorySelectionTest
        extends AbstractClosedStringEnumTest<GitHubCreateInstallationRepositorySelection> {

    GitHubCreateInstallationRepositorySelectionTest() {
        super(
                GitHubCreateInstallationRepositorySelection.class,
                GitHubCreateInstallationRepositorySelection::of,
                GitHubCreateInstallationRepositorySelection::value,
                "unknown-value");
    }
}
