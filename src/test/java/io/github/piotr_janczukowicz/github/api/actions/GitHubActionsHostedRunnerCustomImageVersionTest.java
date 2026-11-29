package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubActionsHostedRunnerCustomImageVersionTest {

    private static GitHubActionsHostedRunnerCustomImageVersionBuilder valid() {
        return GitHubActionsHostedRunnerCustomImageVersionBuilder.builder(
                ActionsCatalogFixtures.actionsHostedRunnerCustomImageVersion());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("version", valid().version(null)),
                Arguments.of("state", valid().state(null)),
                Arguments.of("createdOn", valid().createdOn(null)),
                Arguments.of("stateDetails", valid().stateDetails(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubActionsHostedRunnerCustomImageVersionBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
