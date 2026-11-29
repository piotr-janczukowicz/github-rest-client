package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubTeamMembershipStateTest extends AbstractOpenStringEnumTest<GitHubTeamMembershipState> {

    GitHubTeamMembershipStateTest() {
        super(
                GitHubTeamMembershipState.class,
                GitHubTeamMembershipState::of,
                GitHubTeamMembershipState::value,
                "unknown-value",
                GitHubTeamMembershipState.UNRECOGNIZED);
    }
}
