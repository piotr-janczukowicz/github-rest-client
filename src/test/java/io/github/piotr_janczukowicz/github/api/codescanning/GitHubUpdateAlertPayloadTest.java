package io.github.piotr_janczukowicz.github.api.codescanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubUpdateAlertPayloadTest {

    @Test
    void constructor_shouldRefuse_whenDismissedCommentIsTooLong() {
        final GitHubUpdateAlertPayloadBuilder builder = GitHubUpdateAlertPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.updateAlertPayload())
                .dismissedComment(OptionalNull.of("x".repeat(281)));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDismissedCommentHasTheMaximumLength() {
        final GitHubUpdateAlertPayloadBuilder builder = GitHubUpdateAlertPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.updateAlertPayload())
                .dismissedComment(OptionalNull.of("x".repeat(280)));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveDismissedCommentNull_whenDismissedCommentIsNull() {
        final GitHubUpdateAlertPayload value = GitHubUpdateAlertPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.updateAlertPayload())
                .dismissedComment(null)
                .build();

        assertThat(value.dismissedComment()).isNull();
    }

    @Test
    void constructor_shouldCopyAssignees_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateAlertPayload value = GitHubUpdateAlertPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.updateAlertPayload())
                .state(null)
                .assignees(source)
                .build();

        source.clear();

        assertThat(value.assignees()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitHubUpdateAlertPayloadBuilder builder = GitHubUpdateAlertPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.updateAlertPayload())
                .state(null)
                .assignees(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of state or assignees is required");
    }

    private static GitHubUpdateAlertPayloadBuilder valid() {
        return GitHubUpdateAlertPayloadBuilder.builder(CodeScanningCatalogFixtures.updateAlertPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only state is given",
                        valid().state(GitHubCodeScanningAlertSetState.OPEN).assignees(null)),
                Arguments.of("only assignees is given", valid().state(null).assignees(List.of("item-0"))));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubUpdateAlertPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
