package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateHostedRunnerForEnterprisePayloadTest {

    @Test
    void constructor_shouldRefuse_whenNameIsTooShort() {
        final GitHubUpdateHostedRunnerForEnterprisePayloadBuilder builder =
                GitHubUpdateHostedRunnerForEnterprisePayloadBuilder.builder(
                                ActionsCatalogFixtures.updateHostedRunnerForEnterprisePayload())
                        .name("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMinimumLength() {
        final GitHubUpdateHostedRunnerForEnterprisePayloadBuilder builder =
                GitHubUpdateHostedRunnerForEnterprisePayloadBuilder.builder(
                                ActionsCatalogFixtures.updateHostedRunnerForEnterprisePayload())
                        .name("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenNameIsTooLong() {
        final GitHubUpdateHostedRunnerForEnterprisePayloadBuilder builder =
                GitHubUpdateHostedRunnerForEnterprisePayloadBuilder.builder(
                                ActionsCatalogFixtures.updateHostedRunnerForEnterprisePayload())
                        .name("x".repeat(65));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMaximumLength() {
        final GitHubUpdateHostedRunnerForEnterprisePayloadBuilder builder =
                GitHubUpdateHostedRunnerForEnterprisePayloadBuilder.builder(
                                ActionsCatalogFixtures.updateHostedRunnerForEnterprisePayload())
                        .name("x".repeat(64));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
