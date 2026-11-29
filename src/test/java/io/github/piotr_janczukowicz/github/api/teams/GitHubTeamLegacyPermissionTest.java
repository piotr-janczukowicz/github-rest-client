package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubTeamLegacyPermissionTest extends AbstractClosedStringEnumTest<GitHubTeamLegacyPermission> {

    GitHubTeamLegacyPermissionTest() {
        super(
                GitHubTeamLegacyPermission.class,
                GitHubTeamLegacyPermission::of,
                GitHubTeamLegacyPermission::value,
                "unknown-value");
    }
}
