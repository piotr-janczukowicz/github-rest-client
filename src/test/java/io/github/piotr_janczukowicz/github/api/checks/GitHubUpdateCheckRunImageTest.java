package io.github.piotr_janczukowicz.github.api.checks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateCheckRunImageTest {

    @Test
    void constructor_shouldRefuseNull_whenAltIsNull() {
        final GitHubUpdateCheckRunImageBuilder builder = GitHubUpdateCheckRunImageBuilder.builder(
                        ChecksCatalogFixtures.updateCheckRunImage())
                .alt(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("alt");
    }

    @Test
    void constructor_shouldRefuseNull_whenImageUrlIsNull() {
        final GitHubUpdateCheckRunImageBuilder builder = GitHubUpdateCheckRunImageBuilder.builder(
                        ChecksCatalogFixtures.updateCheckRunImage())
                .imageUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("imageUrl");
    }
}
