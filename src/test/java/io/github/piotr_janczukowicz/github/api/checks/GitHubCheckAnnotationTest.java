package io.github.piotr_janczukowicz.github.api.checks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCheckAnnotationTest {

    @Test
    void constructor_shouldRefuseNull_whenPathIsNull() {
        final GitHubCheckAnnotationBuilder builder = GitHubCheckAnnotationBuilder.builder(
                        ChecksCatalogFixtures.checkAnnotation())
                .path(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("path");
    }

    @Test
    void constructor_shouldRefuseNull_whenBlobHrefIsNull() {
        final GitHubCheckAnnotationBuilder builder = GitHubCheckAnnotationBuilder.builder(
                        ChecksCatalogFixtures.checkAnnotation())
                .blobHref(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("blobHref");
    }
}
