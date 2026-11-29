package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubTeamListTypeTest extends AbstractClosedStringEnumTest<GitHubTeamListType> {

    GitHubTeamListTypeTest() {
        super(GitHubTeamListType.class, GitHubTeamListType::of, GitHubTeamListType::value, "unknown-value");
    }
}
