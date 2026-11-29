package io.github.piotr_janczukowicz.github.api.branches;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProtectedBranchAdminEnforcedTest {

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitHubProtectedBranchAdminEnforcedBuilder builder = GitHubProtectedBranchAdminEnforcedBuilder.builder(
                        BranchesCatalogFixtures.protectedBranchAdminEnforced())
                .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }
}
