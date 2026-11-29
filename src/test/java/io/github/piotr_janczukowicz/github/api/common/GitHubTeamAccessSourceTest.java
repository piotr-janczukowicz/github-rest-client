package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubTeamAccessSourceTest extends AbstractOpenStringEnumTest<GitHubTeamAccessSource> {

    GitHubTeamAccessSourceTest() {
        super(
                GitHubTeamAccessSource.class,
                GitHubTeamAccessSource::of,
                GitHubTeamAccessSource::value,
                "unknown-value",
                GitHubTeamAccessSource.UNRECOGNIZED);
    }
}
