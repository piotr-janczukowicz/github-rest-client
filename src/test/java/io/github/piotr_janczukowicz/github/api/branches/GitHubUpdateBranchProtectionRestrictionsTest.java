package io.github.piotr_janczukowicz.github.api.branches;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateBranchProtectionRestrictionsTest {

    @Test
    void constructor_shouldRefuseNull_whenUsersIsNull() {
        final GitHubUpdateBranchProtectionRestrictionsBuilder builder =
                GitHubUpdateBranchProtectionRestrictionsBuilder.builder(
                                BranchesCatalogFixtures.updateBranchProtectionRestrictions())
                        .users(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("users");
    }

    @Test
    void constructor_shouldCopyUsers_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateBranchProtectionRestrictions value = GitHubUpdateBranchProtectionRestrictionsBuilder.builder(
                        BranchesCatalogFixtures.updateBranchProtectionRestrictions())
                .users(source)
                .build();

        source.clear();

        assertThat(value.users()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuseNull_whenTeamsIsNull() {
        final GitHubUpdateBranchProtectionRestrictionsBuilder builder =
                GitHubUpdateBranchProtectionRestrictionsBuilder.builder(
                                BranchesCatalogFixtures.updateBranchProtectionRestrictions())
                        .teams(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("teams");
    }

    @Test
    void constructor_shouldCopyTeams_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateBranchProtectionRestrictions value = GitHubUpdateBranchProtectionRestrictionsBuilder.builder(
                        BranchesCatalogFixtures.updateBranchProtectionRestrictions())
                .teams(source)
                .build();

        source.clear();

        assertThat(value.teams()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyApps_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateBranchProtectionRestrictions value = GitHubUpdateBranchProtectionRestrictionsBuilder.builder(
                        BranchesCatalogFixtures.updateBranchProtectionRestrictions())
                .apps(source)
                .build();

        source.clear();

        assertThat(value.apps()).isEqualTo(List.of("item-0"));
    }
}
