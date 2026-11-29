package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateEnvironmentVariablePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCreateEnvironmentVariablePayloadBuilder builder =
                GitHubCreateEnvironmentVariablePayloadBuilder.builder(
                                ActionsCatalogFixtures.createEnvironmentVariablePayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenValueIsNull() {
        final GitHubCreateEnvironmentVariablePayloadBuilder builder =
                GitHubCreateEnvironmentVariablePayloadBuilder.builder(
                                ActionsCatalogFixtures.createEnvironmentVariablePayload())
                        .value(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
