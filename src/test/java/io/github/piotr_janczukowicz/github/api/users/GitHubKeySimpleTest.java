package io.github.piotr_janczukowicz.github.api.users;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubKeySimpleTest {

    @Test
    void constructor_shouldRefuseNull_whenKeyIsNull() {
        final GitHubKeySimpleBuilder builder =
                GitHubKeySimpleBuilder.builder(UsersCatalogFixtures.keySimple()).key(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("key");
    }
}
