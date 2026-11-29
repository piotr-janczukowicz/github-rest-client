package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDefaultForNewReposTest extends AbstractOpenStringEnumTest<GitHubDefaultForNewRepos> {

    GitHubDefaultForNewReposTest() {
        super(
                GitHubDefaultForNewRepos.class,
                GitHubDefaultForNewRepos::of,
                GitHubDefaultForNewRepos::value,
                "unknown-value",
                GitHubDefaultForNewRepos.UNRECOGNIZED);
    }
}
