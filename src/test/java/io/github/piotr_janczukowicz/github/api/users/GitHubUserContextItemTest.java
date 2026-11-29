package io.github.piotr_janczukowicz.github.api.users;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUserContextItemTest {

    @Test
    void constructor_shouldRefuseNull_whenMessageIsNull() {
        final GitHubUserContextItemBuilder builder = GitHubUserContextItemBuilder.builder(
                        UsersCatalogFixtures.userContextItem())
                .message(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("message");
    }

    @Test
    void constructor_shouldRefuseNull_whenOcticonIsNull() {
        final GitHubUserContextItemBuilder builder = GitHubUserContextItemBuilder.builder(
                        UsersCatalogFixtures.userContextItem())
                .octicon(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("octicon");
    }
}
