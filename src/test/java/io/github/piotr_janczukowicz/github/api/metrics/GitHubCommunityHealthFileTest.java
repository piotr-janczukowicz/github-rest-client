package io.github.piotr_janczukowicz.github.api.metrics;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCommunityHealthFileTest {

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitHubCommunityHealthFileBuilder builder = GitHubCommunityHealthFileBuilder.builder(
                        MetricsCatalogFixtures.communityHealthFile())
                .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }

    @Test
    void constructor_shouldRefuseNull_whenHtmlUrlIsNull() {
        final GitHubCommunityHealthFileBuilder builder = GitHubCommunityHealthFileBuilder.builder(
                        MetricsCatalogFixtures.communityHealthFile())
                .htmlUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("htmlUrl");
    }
}
