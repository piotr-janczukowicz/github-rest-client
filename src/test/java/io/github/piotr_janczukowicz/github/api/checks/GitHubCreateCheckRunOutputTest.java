package io.github.piotr_janczukowicz.github.api.checks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateCheckRunOutputTest {

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitHubCreateCheckRunOutputBuilder builder = GitHubCreateCheckRunOutputBuilder.builder(
                        ChecksCatalogFixtures.createCheckRunOutput())
                .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }

    @Test
    void constructor_shouldRefuseNull_whenSummaryIsNull() {
        final GitHubCreateCheckRunOutputBuilder builder = GitHubCreateCheckRunOutputBuilder.builder(
                        ChecksCatalogFixtures.createCheckRunOutput())
                .summary(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("summary");
    }

    @Test
    void constructor_shouldRefuse_whenSummaryIsTooLong() {
        final GitHubCreateCheckRunOutputBuilder builder = GitHubCreateCheckRunOutputBuilder.builder(
                        ChecksCatalogFixtures.createCheckRunOutput())
                .summary("x".repeat(65_536));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenSummaryHasTheMaximumLength() {
        final GitHubCreateCheckRunOutputBuilder builder = GitHubCreateCheckRunOutputBuilder.builder(
                        ChecksCatalogFixtures.createCheckRunOutput())
                .summary("x".repeat(65_535));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenTextIsTooLong() {
        final GitHubCreateCheckRunOutputBuilder builder = GitHubCreateCheckRunOutputBuilder.builder(
                        ChecksCatalogFixtures.createCheckRunOutput())
                .text("x".repeat(65_536));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenTextHasTheMaximumLength() {
        final GitHubCreateCheckRunOutputBuilder builder = GitHubCreateCheckRunOutputBuilder.builder(
                        ChecksCatalogFixtures.createCheckRunOutput())
                .text("x".repeat(65_535));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenAnnotationsHasTooManyItems() {
        final GitHubCreateCheckRunOutputBuilder builder = GitHubCreateCheckRunOutputBuilder.builder(
                        ChecksCatalogFixtures.createCheckRunOutput())
                .annotations(List.of(
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation(),
                        ChecksCatalogFixtures.createCheckRunAnnotation()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveAnnotationsNull_whenAnnotationsIsNull() {
        final GitHubCreateCheckRunOutput value = GitHubCreateCheckRunOutputBuilder.builder(
                        ChecksCatalogFixtures.createCheckRunOutput())
                .annotations(null)
                .build();

        assertThat(value.annotations()).isNull();
    }

    @Test
    void constructor_shouldCopyAnnotations_whenSourceChanges() {
        final List<GitHubCreateCheckRunAnnotation> source =
                new ArrayList<>(List.of(ChecksCatalogFixtures.createCheckRunAnnotation()));
        final GitHubCreateCheckRunOutput value = GitHubCreateCheckRunOutputBuilder.builder(
                        ChecksCatalogFixtures.createCheckRunOutput())
                .annotations(source)
                .build();

        source.clear();

        assertThat(value.annotations()).isEqualTo(List.of(ChecksCatalogFixtures.createCheckRunAnnotation()));
    }

    @Test
    void constructor_shouldCopyImages_whenSourceChanges() {
        final List<GitHubCreateCheckRunImage> source =
                new ArrayList<>(List.of(ChecksCatalogFixtures.createCheckRunImage()));
        final GitHubCreateCheckRunOutput value = GitHubCreateCheckRunOutputBuilder.builder(
                        ChecksCatalogFixtures.createCheckRunOutput())
                .images(source)
                .build();

        source.clear();

        assertThat(value.images()).isEqualTo(List.of(ChecksCatalogFixtures.createCheckRunImage()));
    }
}
