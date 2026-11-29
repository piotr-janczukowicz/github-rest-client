package io.github.piotr_janczukowicz.github.api.branches;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateBranchProtectionRequiredStatusChecksTest {

    @Test
    void constructor_shouldRefuseNull_whenContextsIsNull() {
        final GitHubUpdateBranchProtectionRequiredStatusChecksBuilder builder =
                GitHubUpdateBranchProtectionRequiredStatusChecksBuilder.builder(
                                BranchesCatalogFixtures.updateBranchProtectionRequiredStatusChecks())
                        .contexts(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("contexts");
    }

    @Test
    void constructor_shouldCopyContexts_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateBranchProtectionRequiredStatusChecks value =
                GitHubUpdateBranchProtectionRequiredStatusChecksBuilder.builder(
                                BranchesCatalogFixtures.updateBranchProtectionRequiredStatusChecks())
                        .contexts(source)
                        .build();

        source.clear();

        assertThat(value.contexts()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyChecks_whenSourceChanges() {
        final List<GitHubUpdateBranchProtectionRequiredStatusCheck> source =
                new ArrayList<>(List.of(BranchesCatalogFixtures.updateBranchProtectionRequiredStatusCheck()));
        final GitHubUpdateBranchProtectionRequiredStatusChecks value =
                GitHubUpdateBranchProtectionRequiredStatusChecksBuilder.builder(
                                BranchesCatalogFixtures.updateBranchProtectionRequiredStatusChecks())
                        .checks(source)
                        .build();

        source.clear();

        assertThat(value.checks())
                .isEqualTo(List.of(BranchesCatalogFixtures.updateBranchProtectionRequiredStatusCheck()));
    }
}
