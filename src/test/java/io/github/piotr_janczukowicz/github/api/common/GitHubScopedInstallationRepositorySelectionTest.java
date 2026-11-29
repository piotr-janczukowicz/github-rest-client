package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubScopedInstallationRepositorySelectionTest
        extends AbstractOpenStringEnumTest<GitHubScopedInstallationRepositorySelection> {

    GitHubScopedInstallationRepositorySelectionTest() {
        super(
                GitHubScopedInstallationRepositorySelection.class,
                GitHubScopedInstallationRepositorySelection::of,
                GitHubScopedInstallationRepositorySelection::value,
                "unknown-value",
                GitHubScopedInstallationRepositorySelection.UNRECOGNIZED);
    }
}
