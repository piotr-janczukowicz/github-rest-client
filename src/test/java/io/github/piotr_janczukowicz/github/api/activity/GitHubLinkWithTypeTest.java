package io.github.piotr_janczukowicz.github.api.activity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubLinkWithTypeTest {

    @Test
    void constructor_shouldRefuseNull_whenHrefIsNull() {
        final GitHubLinkWithTypeBuilder builder = GitHubLinkWithTypeBuilder.builder(
                        ActivityCatalogFixtures.linkWithType())
                .href(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("href");
    }

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final GitHubLinkWithTypeBuilder builder = GitHubLinkWithTypeBuilder.builder(
                        ActivityCatalogFixtures.linkWithType())
                .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }
}
