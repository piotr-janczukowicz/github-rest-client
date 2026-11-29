package io.github.piotr_janczukowicz.github.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProjectFormattedTextTest {

    @Test
    void constructor_shouldRefuseNull_whenRawIsNull() {
        final GitHubProjectFormattedTextBuilder builder = GitHubProjectFormattedTextBuilder.builder(
                        ProjectsCatalogFixtures.projectFormattedText())
                .raw(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("raw");
    }

    @Test
    void constructor_shouldRefuseNull_whenHtmlIsNull() {
        final GitHubProjectFormattedTextBuilder builder = GitHubProjectFormattedTextBuilder.builder(
                        ProjectsCatalogFixtures.projectFormattedText())
                .html(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("html");
    }
}
