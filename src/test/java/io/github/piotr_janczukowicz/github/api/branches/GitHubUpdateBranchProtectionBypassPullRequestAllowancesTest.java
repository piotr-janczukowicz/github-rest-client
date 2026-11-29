package io.github.piotr_janczukowicz.github.api.branches;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateBranchProtectionBypassPullRequestAllowancesTest {

    @Test
    void constructor_shouldCopyUsers_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateBranchProtectionBypassPullRequestAllowances value =
                GitHubUpdateBranchProtectionBypassPullRequestAllowancesBuilder.builder(
                                BranchesCatalogFixtures.updateBranchProtectionBypassPullRequestAllowances())
                        .users(source)
                        .build();

        source.clear();

        assertThat(value.users()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyTeams_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateBranchProtectionBypassPullRequestAllowances value =
                GitHubUpdateBranchProtectionBypassPullRequestAllowancesBuilder.builder(
                                BranchesCatalogFixtures.updateBranchProtectionBypassPullRequestAllowances())
                        .teams(source)
                        .build();

        source.clear();

        assertThat(value.teams()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyApps_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateBranchProtectionBypassPullRequestAllowances value =
                GitHubUpdateBranchProtectionBypassPullRequestAllowancesBuilder.builder(
                                BranchesCatalogFixtures.updateBranchProtectionBypassPullRequestAllowances())
                        .apps(source)
                        .build();

        source.clear();

        assertThat(value.apps()).isEqualTo(List.of("item-0"));
    }
}
