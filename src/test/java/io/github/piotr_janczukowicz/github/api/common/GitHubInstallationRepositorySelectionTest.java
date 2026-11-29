package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubInstallationRepositorySelectionTest
        extends AbstractOpenStringEnumTest<GitHubInstallationRepositorySelection> {

    GitHubInstallationRepositorySelectionTest() {
        super(
                GitHubInstallationRepositorySelection.class,
                GitHubInstallationRepositorySelection::of,
                GitHubInstallationRepositorySelection::value,
                "unknown-value",
                GitHubInstallationRepositorySelection.UNRECOGNIZED);
    }
}
