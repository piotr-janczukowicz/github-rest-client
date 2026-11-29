package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpsertTeamRepositoryPermissionLegacyPermissionTest
        extends AbstractClosedStringEnumTest<GitHubUpsertTeamRepositoryPermissionLegacyPermission> {

    GitHubUpsertTeamRepositoryPermissionLegacyPermissionTest() {
        super(
                GitHubUpsertTeamRepositoryPermissionLegacyPermission.class,
                GitHubUpsertTeamRepositoryPermissionLegacyPermission::of,
                GitHubUpsertTeamRepositoryPermissionLegacyPermission::value,
                "unknown-value");
    }
}
