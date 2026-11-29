package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubTeamMembersListRoleTest extends AbstractClosedStringEnumTest<GitHubTeamMembersListRole> {

    GitHubTeamMembersListRoleTest() {
        super(
                GitHubTeamMembersListRole.class,
                GitHubTeamMembersListRole::of,
                GitHubTeamMembersListRole::value,
                "unknown-value");
    }
}
