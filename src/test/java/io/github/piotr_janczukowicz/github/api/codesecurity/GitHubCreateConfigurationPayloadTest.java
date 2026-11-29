package io.github.piotr_janczukowicz.github.api.codesecurity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateConfigurationPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCreateConfigurationPayloadBuilder builder = GitHubCreateConfigurationPayloadBuilder.builder(
                        CodeSecurityCatalogFixtures.createConfigurationPayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuse_whenDescriptionIsTooLong() {
        final GitHubCreateConfigurationPayloadBuilder builder = GitHubCreateConfigurationPayloadBuilder.builder(
                        CodeSecurityCatalogFixtures.createConfigurationPayload())
                .description("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDescriptionHasTheMaximumLength() {
        final GitHubCreateConfigurationPayloadBuilder builder = GitHubCreateConfigurationPayloadBuilder.builder(
                        CodeSecurityCatalogFixtures.createConfigurationPayload())
                .description("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
