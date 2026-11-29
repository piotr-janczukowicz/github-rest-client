package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubInstallationTokenRepositorySelectionTest
        extends AbstractOpenStringEnumTest<GitHubInstallationTokenRepositorySelection> {

    GitHubInstallationTokenRepositorySelectionTest() {
        super(
                GitHubInstallationTokenRepositorySelection.class,
                GitHubInstallationTokenRepositorySelection::of,
                GitHubInstallationTokenRepositorySelection::value,
                "unknown-value",
                GitHubInstallationTokenRepositorySelection.UNRECOGNIZED);
    }
}
