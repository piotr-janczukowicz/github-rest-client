package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubListAvailableRepoAutomationTriggersItemTest {

    private static GitHubListAvailableRepoAutomationTriggersItemBuilder valid() {
        return GitHubListAvailableRepoAutomationTriggersItemBuilder.builder(
                AgentAutomationsCatalogFixtures.listAvailableRepoAutomationTriggersItem());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("id", valid().id(null)),
                Arguments.of("title", valid().title(null)),
                Arguments.of("description", valid().description(null)),
                Arguments.of("fields", valid().fields(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubListAvailableRepoAutomationTriggersItemBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
