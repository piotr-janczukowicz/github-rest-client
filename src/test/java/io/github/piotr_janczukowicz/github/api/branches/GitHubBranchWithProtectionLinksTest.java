package io.github.piotr_janczukowicz.github.api.branches;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubBranchWithProtectionLinksTest {

    @Test
    void constructor_shouldRefuseNull_whenHtmlIsNull() {
        final GitHubBranchWithProtectionLinksBuilder builder = GitHubBranchWithProtectionLinksBuilder.builder(
                        BranchesCatalogFixtures.branchWithProtectionLinks())
                .html(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("html");
    }

    @Test
    void constructor_shouldRefuseNull_whenSelfUrlIsNull() {
        final GitHubBranchWithProtectionLinksBuilder builder = GitHubBranchWithProtectionLinksBuilder.builder(
                        BranchesCatalogFixtures.branchWithProtectionLinks())
                .selfUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("selfUrl");
    }
}
