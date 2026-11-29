package io.github.piotr_janczukowicz.github.api.branches;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubMergeBranchPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenBaseIsNull() {
        final GitHubMergeBranchPayloadBuilder builder = GitHubMergeBranchPayloadBuilder.builder(
                        BranchesCatalogFixtures.mergeBranchPayload())
                .base(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("base");
    }

    @Test
    void constructor_shouldRefuseNull_whenHeadIsNull() {
        final GitHubMergeBranchPayloadBuilder builder = GitHubMergeBranchPayloadBuilder.builder(
                        BranchesCatalogFixtures.mergeBranchPayload())
                .head(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("head");
    }
}
