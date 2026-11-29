package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubListRepoAutomationTasksTaskArtifactTest {

    private static GitHubListRepoAutomationTasksTaskArtifactBuilder valid() {
        return GitHubListRepoAutomationTasksTaskArtifactBuilder.builder(
                AgentAutomationsCatalogFixtures.listRepoAutomationTasksTaskArtifact());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("provider", valid().provider(null)),
                Arguments.of("type", valid().type(null)),
                Arguments.of("data", valid().data(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubListRepoAutomationTasksTaskArtifactBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
