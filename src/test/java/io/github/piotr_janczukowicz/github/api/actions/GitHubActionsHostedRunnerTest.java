package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubActionsHostedRunnerTest {

    private static GitHubActionsHostedRunnerBuilder valid() {
        return GitHubActionsHostedRunnerBuilder.builder(ActionsCatalogFixtures.actionsHostedRunner());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("machineSizeDetails", valid().machineSizeDetails(null)),
                Arguments.of("status", valid().status(null)),
                Arguments.of("platform", valid().platform(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubActionsHostedRunnerBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
