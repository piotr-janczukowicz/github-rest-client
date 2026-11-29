package io.github.piotr_janczukowicz.github.api.metrics;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCommunityProfileTest {

    @Test
    void constructor_shouldRefuseNull_whenFilesIsNull() {
        final GitHubCommunityProfileBuilder builder = GitHubCommunityProfileBuilder.builder(
                        MetricsCatalogFixtures.communityProfile())
                .files(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("files");
    }
}
