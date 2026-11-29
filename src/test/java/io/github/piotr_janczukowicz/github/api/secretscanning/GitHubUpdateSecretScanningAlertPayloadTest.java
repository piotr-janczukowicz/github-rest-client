package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubUpdateSecretScanningAlertPayloadTest {

    private static GitHubUpdateSecretScanningAlertPayloadBuilder valid() {
        return GitHubUpdateSecretScanningAlertPayloadBuilder.builder(
                SecretScanningCatalogFixtures.updateSecretScanningAlertPayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given",
                        valid().state(null).assignee(null).validity(null),
                        "at least one of state, assignee or validity is required"),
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
            final String name, final GitHubUpdateSecretScanningAlertPayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only state is given",
                        valid().state(GitHubSecretScanningAlertState.OPEN)
                                .assignee(null)
                                .validity(null)),
                Arguments.of(
                        "only assignee is given",
                        valid().state(null).assignee(OptionalNull.of("item")).validity(null)),
                Arguments.of(
                        "only validity is given",
                        valid().state(null)
                                .assignee(null)
                                .validity(OptionalNull.of(GitHubSecretScanningAlertUpdateValidity.ACTIVE))),
                Arguments.of(
                        "assignee is explicitly null",
                        valid().state(null).assignee(OptionalNull.ofNull()).validity(null)),
                Arguments.of(
                        "validity is explicitly null",
                        valid().state(null).assignee(null).validity(OptionalNull.ofNull())),
                Arguments.of(
                        "resolution is given and state is resolved",
                        valid().state(GitHubSecretScanningAlertState.RESOLVED)
                                .resolution(OptionalNull.of(GitHubSecretScanningAlertResolution.FALSE_POSITIVE))),
                Arguments.of(
                        "resolution is missing and state is another value",
                        valid().state(GitHubSecretScanningAlertState.OPEN).resolution(null)),
                Arguments.of(
                        "resolution is missing and state is null",
                        valid().assignee(OptionalNull.of("item"))
                                .validity(null)
                                .state(null)
                                .resolution(null)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubUpdateSecretScanningAlertPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
