package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubWorkflowRunTest {

    private static GitHubWorkflowRunBuilder valid() {
        return GitHubWorkflowRunBuilder.builder(ActionsCatalogFixtures.workflowRun());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("headSha", valid().headSha(null)),
                Arguments.of("path", valid().path(null)),
                Arguments.of("event", valid().event(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("jobsUrl", valid().jobsUrl(null)),
                Arguments.of("logsUrl", valid().logsUrl(null)),
                Arguments.of("checkSuiteUrl", valid().checkSuiteUrl(null)),
                Arguments.of("artifactsUrl", valid().artifactsUrl(null)),
                Arguments.of("cancelUrl", valid().cancelUrl(null)),
                Arguments.of("rerunUrl", valid().rerunUrl(null)),
                Arguments.of("workflowUrl", valid().workflowUrl(null)),
                Arguments.of("repository", valid().repository(null)),
                Arguments.of("headRepository", valid().headRepository(null)),
                Arguments.of("displayTitle", valid().displayTitle(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubWorkflowRunBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
