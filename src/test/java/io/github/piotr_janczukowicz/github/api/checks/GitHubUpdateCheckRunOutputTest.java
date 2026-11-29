package io.github.piotr_janczukowicz.github.api.checks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateCheckRunOutputTest {

    @Test
    void constructor_shouldRefuseNull_whenSummaryIsNull() {
        final GitHubUpdateCheckRunOutputBuilder builder = GitHubUpdateCheckRunOutputBuilder.builder(
                        ChecksCatalogFixtures.updateCheckRunOutput())
                .summary(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("summary");
    }

    @Test
    void constructor_shouldRefuse_whenSummaryIsTooLong() {
        final GitHubUpdateCheckRunOutputBuilder builder = GitHubUpdateCheckRunOutputBuilder.builder(
                        ChecksCatalogFixtures.updateCheckRunOutput())
                .summary("x".repeat(65_536));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSummaryHasTheMaximumLength() {
        final GitHubUpdateCheckRunOutputBuilder builder = GitHubUpdateCheckRunOutputBuilder.builder(
                        ChecksCatalogFixtures.updateCheckRunOutput())
                .summary("x".repeat(65_535));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenTextIsTooLong() {
        final GitHubUpdateCheckRunOutputBuilder builder = GitHubUpdateCheckRunOutputBuilder.builder(
                        ChecksCatalogFixtures.updateCheckRunOutput())
                .text("x".repeat(65_536));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTextHasTheMaximumLength() {
        final GitHubUpdateCheckRunOutputBuilder builder = GitHubUpdateCheckRunOutputBuilder.builder(
                        ChecksCatalogFixtures.updateCheckRunOutput())
                .text("x".repeat(65_535));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenAnnotationsHasTooManyItems() {
        final GitHubUpdateCheckRunOutputBuilder builder = GitHubUpdateCheckRunOutputBuilder.builder(
                        ChecksCatalogFixtures.updateCheckRunOutput())
                .annotations(List.of(
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation(),
                        ChecksCatalogFixtures.updateCheckRunAnnotation()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveAnnotationsNull_whenAnnotationsIsNull() {
        final GitHubUpdateCheckRunOutput value = GitHubUpdateCheckRunOutputBuilder.builder(
                        ChecksCatalogFixtures.updateCheckRunOutput())
                .annotations(null)
                .build();

        assertThat(value.annotations()).isNull();
    }

    @Test
    void constructor_shouldCopyAnnotations_whenSourceChanges() {
        final List<GitHubUpdateCheckRunAnnotation> source =
                new ArrayList<>(List.of(ChecksCatalogFixtures.updateCheckRunAnnotation()));
        final GitHubUpdateCheckRunOutput value = GitHubUpdateCheckRunOutputBuilder.builder(
                        ChecksCatalogFixtures.updateCheckRunOutput())
                .annotations(source)
                .build();

        source.clear();

        assertThat(value.annotations()).isEqualTo(List.of(ChecksCatalogFixtures.updateCheckRunAnnotation()));
    }

    @Test
    void constructor_shouldCopyImages_whenSourceChanges() {
        final List<GitHubUpdateCheckRunImage> source =
                new ArrayList<>(List.of(ChecksCatalogFixtures.updateCheckRunImage()));
        final GitHubUpdateCheckRunOutput value = GitHubUpdateCheckRunOutputBuilder.builder(
                        ChecksCatalogFixtures.updateCheckRunOutput())
                .images(source)
                .build();

        source.clear();

        assertThat(value.images()).isEqualTo(List.of(ChecksCatalogFixtures.updateCheckRunImage()));
    }
}
