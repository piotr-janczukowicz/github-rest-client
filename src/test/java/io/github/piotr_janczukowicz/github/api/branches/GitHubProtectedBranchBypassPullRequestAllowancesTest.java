package io.github.piotr_janczukowicz.github.api.branches;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProtectedBranchBypassPullRequestAllowancesTest {

    @Test
    void constructor_shouldRefuseNull_whenUsersIsNull() {
        final GitHubProtectedBranchBypassPullRequestAllowancesBuilder builder =
                GitHubProtectedBranchBypassPullRequestAllowancesBuilder.builder(
                                BranchesCatalogFixtures.protectedBranchBypassPullRequestAllowances())
                        .users(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("users");
    }

    @Test
    void constructor_shouldRefuseNull_whenTeamsIsNull() {
        final GitHubProtectedBranchBypassPullRequestAllowancesBuilder builder =
                GitHubProtectedBranchBypassPullRequestAllowancesBuilder.builder(
                                BranchesCatalogFixtures.protectedBranchBypassPullRequestAllowances())
                        .teams(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("teams");
    }
}
