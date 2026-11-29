package io.github.piotr_janczukowicz.github.api.branches;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProtectedBranchRequiredStatusCheckTest {

    @Test
    void constructor_shouldRefuseNull_whenContextsIsNull() {
        final GitHubProtectedBranchRequiredStatusCheckBuilder builder =
                GitHubProtectedBranchRequiredStatusCheckBuilder.builder(
                                BranchesCatalogFixtures.protectedBranchRequiredStatusCheck())
                        .contexts(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("contexts");
    }

    @Test
    void constructor_shouldRefuseNull_whenChecksIsNull() {
        final GitHubProtectedBranchRequiredStatusCheckBuilder builder =
                GitHubProtectedBranchRequiredStatusCheckBuilder.builder(
                                BranchesCatalogFixtures.protectedBranchRequiredStatusCheck())
                        .checks(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("checks");
    }
}
