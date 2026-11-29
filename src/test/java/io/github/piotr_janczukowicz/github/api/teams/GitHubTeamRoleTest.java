package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubTeamRoleTest extends AbstractOpenStringEnumTest<GitHubTeamRole> {

    GitHubTeamRoleTest() {
        super(
                GitHubTeamRole.class,
                GitHubTeamRole::of,
                GitHubTeamRole::value,
                "unknown-value",
                GitHubTeamRole.UNRECOGNIZED);
    }
}
