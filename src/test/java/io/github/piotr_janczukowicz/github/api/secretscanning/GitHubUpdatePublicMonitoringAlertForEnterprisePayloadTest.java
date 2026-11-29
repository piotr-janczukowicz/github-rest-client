package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubUpdatePublicMonitoringAlertForEnterprisePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenStateIsNull() {
        final GitHubUpdatePublicMonitoringAlertForEnterprisePayloadBuilder builder =
                GitHubUpdatePublicMonitoringAlertForEnterprisePayloadBuilder.builder(
                                SecretScanningCatalogFixtures.updatePublicMonitoringAlertForEnterprisePayload())
                        .state(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("state");
    }

    private static GitHubUpdatePublicMonitoringAlertForEnterprisePayloadBuilder valid() {
        return GitHubUpdatePublicMonitoringAlertForEnterprisePayloadBuilder.builder(
                SecretScanningCatalogFixtures.updatePublicMonitoringAlertForEnterprisePayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "resolution is missing and state is resolved",
                        valid().state(GitHubSecretScanningAlertState.RESOLVED).resolution(null),
                        "resolution is required when state is resolved"),
                Arguments.of(
                        "resolution is explicitly null and state is resolved",
                        valid().state(GitHubSecretScanningAlertState.RESOLVED).resolution(OptionalNull.ofNull()),
                        "resolution is required when state is resolved"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name,
            final GitHubUpdatePublicMonitoringAlertForEnterprisePayloadBuilder builder,
            final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "resolution is given and state is resolved",
                        valid().state(GitHubSecretScanningAlertState.RESOLVED)
                                .resolution(OptionalNull.of(
                                        GitHubUpdatePublicMonitoringAlertForEnterpriseResolution.DISMISSED))),
                Arguments.of(
                        "resolution is missing and state is another value",
                        valid().state(GitHubSecretScanningAlertState.OPEN).resolution(null)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubUpdatePublicMonitoringAlertForEnterprisePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
