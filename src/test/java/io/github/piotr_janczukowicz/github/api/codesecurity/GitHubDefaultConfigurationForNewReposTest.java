package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDefaultConfigurationForNewReposTest
        extends AbstractOpenStringEnumTest<GitHubDefaultConfigurationForNewRepos> {

    GitHubDefaultConfigurationForNewReposTest() {
        super(
                GitHubDefaultConfigurationForNewRepos.class,
                GitHubDefaultConfigurationForNewRepos::of,
                GitHubDefaultConfigurationForNewRepos::value,
                "unknown-value",
                GitHubDefaultConfigurationForNewRepos.UNRECOGNIZED);
    }
}
