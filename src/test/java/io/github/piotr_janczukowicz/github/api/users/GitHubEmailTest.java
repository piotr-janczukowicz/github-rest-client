package io.github.piotr_janczukowicz.github.api.users;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEmailTest {

    @Test
    void constructor_shouldRefuseNull_whenEmailIsNull() {
        final GitHubEmailBuilder builder =
                GitHubEmailBuilder.builder(UsersCatalogFixtures.email()).email(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("email");
    }
}
