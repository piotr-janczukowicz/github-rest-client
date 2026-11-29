package io.github.piotr_janczukowicz.github.api.branches;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateBranchProtectionRequiredStatusCheckTest {

    @Test
    void constructor_shouldRefuseNull_whenContextIsNull() {
        final GitHubUpdateBranchProtectionRequiredStatusCheckBuilder builder =
                GitHubUpdateBranchProtectionRequiredStatusCheckBuilder.builder(
                                BranchesCatalogFixtures.updateBranchProtectionRequiredStatusCheck())
                        .context(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("context");
    }
}
