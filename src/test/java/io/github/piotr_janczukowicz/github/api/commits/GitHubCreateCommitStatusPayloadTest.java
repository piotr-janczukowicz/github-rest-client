package io.github.piotr_janczukowicz.github.api.commits;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateCommitStatusPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenStateIsNull() {
        final GitHubCreateCommitStatusPayloadBuilder builder = GitHubCreateCommitStatusPayloadBuilder.builder(
                        CommitsCatalogFixtures.createCommitStatusPayload())
                .state(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("state");
    }
}
