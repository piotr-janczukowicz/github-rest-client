package io.github.piotr_janczukowicz.github.api.checks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubUpdateCheckRunPayloadTest {

    @Test
    void constructor_shouldRefuse_whenActionsHasTooManyItems() {
        final GitHubUpdateCheckRunPayloadBuilder builder = GitHubUpdateCheckRunPayloadBuilder.builder(
                        ChecksCatalogFixtures.updateCheckRunPayload())
                .actions(List.of(
                        ChecksCatalogFixtures.updateCheckRunAction(),
                        ChecksCatalogFixtures.updateCheckRunAction(),
                        ChecksCatalogFixtures.updateCheckRunAction(),
                        ChecksCatalogFixtures.updateCheckRunAction()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveActionsNull_whenActionsIsNull() {
        final GitHubUpdateCheckRunPayload value = GitHubUpdateCheckRunPayloadBuilder.builder(
                        ChecksCatalogFixtures.updateCheckRunPayload())
                .actions(null)
                .build();

        assertThat(value.actions()).isNull();
    }

    @Test
    void constructor_shouldCopyActions_whenSourceChanges() {
        final List<GitHubUpdateCheckRunAction> source =
                new ArrayList<>(List.of(ChecksCatalogFixtures.updateCheckRunAction()));
        final GitHubUpdateCheckRunPayload value = GitHubUpdateCheckRunPayloadBuilder.builder(
                        ChecksCatalogFixtures.updateCheckRunPayload())
                .actions(source)
                .build();

        source.clear();

        assertThat(value.actions()).isEqualTo(List.of(ChecksCatalogFixtures.updateCheckRunAction()));
    }

    @Test
    void constructor_shouldRefuse_whenConclusionIsMissingAndStatusIsCompleted() {
        final GitHubUpdateCheckRunPayloadBuilder builder = GitHubUpdateCheckRunPayloadBuilder.builder(
                        ChecksCatalogFixtures.updateCheckRunPayload())
                .status(GitHubUpdateCheckRunStatus.COMPLETED)
                .conclusion(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("conclusion is required when status is completed");
    }

    private static GitHubUpdateCheckRunPayloadBuilder valid() {
        return GitHubUpdateCheckRunPayloadBuilder.builder(ChecksCatalogFixtures.updateCheckRunPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "conclusion is given and status is completed",
                        valid().status(GitHubUpdateCheckRunStatus.COMPLETED)
                                .conclusion(GitHubUpdateCheckRunConclusion.ACTION_REQUIRED)),
                Arguments.of(
                        "conclusion is missing and status is another value",
                        valid().status(GitHubUpdateCheckRunStatus.QUEUED).conclusion(null)),
                Arguments.of(
                        "conclusion is missing and status is null",
                        valid().status(null).conclusion(null)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubUpdateCheckRunPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
