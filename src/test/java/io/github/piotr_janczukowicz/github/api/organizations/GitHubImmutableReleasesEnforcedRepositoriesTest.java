package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubImmutableReleasesEnforcedRepositoriesTest
        extends AbstractOpenStringEnumTest<GitHubImmutableReleasesEnforcedRepositories> {

    GitHubImmutableReleasesEnforcedRepositoriesTest() {
        super(
                GitHubImmutableReleasesEnforcedRepositories.class,
                GitHubImmutableReleasesEnforcedRepositories::of,
                GitHubImmutableReleasesEnforcedRepositories::value,
                "unknown-value",
                GitHubImmutableReleasesEnforcedRepositories.UNRECOGNIZED);
    }
}
