package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateHostedRunnerForOrgPayloadTest {

    @Test
    void constructor_shouldRefuse_whenNameIsTooShort() {
        final GitHubUpdateHostedRunnerForOrgPayloadBuilder builder =
                GitHubUpdateHostedRunnerForOrgPayloadBuilder.builder(
                                ActionsCatalogFixtures.updateHostedRunnerForOrgPayload())
                        .name("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMinimumLength() {
        final GitHubUpdateHostedRunnerForOrgPayloadBuilder builder =
                GitHubUpdateHostedRunnerForOrgPayloadBuilder.builder(
                                ActionsCatalogFixtures.updateHostedRunnerForOrgPayload())
                        .name("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenNameIsTooLong() {
        final GitHubUpdateHostedRunnerForOrgPayloadBuilder builder =
                GitHubUpdateHostedRunnerForOrgPayloadBuilder.builder(
                                ActionsCatalogFixtures.updateHostedRunnerForOrgPayload())
                        .name("x".repeat(65));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMaximumLength() {
        final GitHubUpdateHostedRunnerForOrgPayloadBuilder builder =
                GitHubUpdateHostedRunnerForOrgPayloadBuilder.builder(
                                ActionsCatalogFixtures.updateHostedRunnerForOrgPayload())
                        .name("x".repeat(64));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
