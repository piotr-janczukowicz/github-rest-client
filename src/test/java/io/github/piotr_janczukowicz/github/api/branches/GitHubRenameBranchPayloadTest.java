package io.github.piotr_janczukowicz.github.api.branches;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRenameBranchPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNewNameIsNull() {
        final GitHubRenameBranchPayloadBuilder builder = GitHubRenameBranchPayloadBuilder.builder(
                        BranchesCatalogFixtures.renameBranchPayload())
                .newName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("newName");
    }
}
