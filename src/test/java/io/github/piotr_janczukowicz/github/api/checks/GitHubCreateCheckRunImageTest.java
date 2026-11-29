package io.github.piotr_janczukowicz.github.api.checks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateCheckRunImageTest {

    @Test
    void constructor_shouldRefuseNull_whenAltIsNull() {
        final GitHubCreateCheckRunImageBuilder builder = GitHubCreateCheckRunImageBuilder.builder(
                        ChecksCatalogFixtures.createCheckRunImage())
                .alt(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("alt");
    }

    @Test
    void constructor_shouldRefuseNull_whenImageUrlIsNull() {
        final GitHubCreateCheckRunImageBuilder builder = GitHubCreateCheckRunImageBuilder.builder(
                        ChecksCatalogFixtures.createCheckRunImage())
                .imageUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("imageUrl");
    }
}
