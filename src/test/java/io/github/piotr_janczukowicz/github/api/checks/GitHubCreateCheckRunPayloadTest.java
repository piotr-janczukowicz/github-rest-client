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
class GitHubCreateCheckRunPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCreateCheckRunPayloadBuilder builder = GitHubCreateCheckRunPayloadBuilder.builder(
                        ChecksCatalogFixtures.createCheckRunPayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenHeadShaIsNull() {
        final GitHubCreateCheckRunPayloadBuilder builder = GitHubCreateCheckRunPayloadBuilder.builder(
                        ChecksCatalogFixtures.createCheckRunPayload())
                .headSha(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("headSha");
    }

    @Test
    void constructor_shouldRefuse_whenActionsHasTooManyItems() {
        final GitHubCreateCheckRunPayloadBuilder builder = GitHubCreateCheckRunPayloadBuilder.builder(
                        ChecksCatalogFixtures.createCheckRunPayload())
                .actions(List.of(
                        ChecksCatalogFixtures.createCheckRunAction(),
                        ChecksCatalogFixtures.createCheckRunAction(),
                        ChecksCatalogFixtures.createCheckRunAction(),
                        ChecksCatalogFixtures.createCheckRunAction()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveActionsNull_whenActionsIsNull() {
        final GitHubCreateCheckRunPayload value = GitHubCreateCheckRunPayloadBuilder.builder(
                        ChecksCatalogFixtures.createCheckRunPayload())
                .actions(null)
                .build();

        assertThat(value.actions()).isNull();
    }

    @Test
    void constructor_shouldCopyActions_whenSourceChanges() {
        final List<GitHubCreateCheckRunAction> source =
                new ArrayList<>(List.of(ChecksCatalogFixtures.createCheckRunAction()));
        final GitHubCreateCheckRunPayload value = GitHubCreateCheckRunPayloadBuilder.builder(
                        ChecksCatalogFixtures.createCheckRunPayload())
                .actions(source)
                .build();

        source.clear();

        assertThat(value.actions()).isEqualTo(List.of(ChecksCatalogFixtures.createCheckRunAction()));
    }

    @Test
    void constructor_shouldRefuse_whenConclusionIsMissingAndStatusIsCompleted() {
        final GitHubCreateCheckRunPayloadBuilder builder = GitHubCreateCheckRunPayloadBuilder.builder(
                        ChecksCatalogFixtures.createCheckRunPayload())
                .status(GitHubCreateCheckRunStatus.COMPLETED)
                .conclusion(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("conclusion is required when status is completed");
    }

    private static GitHubCreateCheckRunPayloadBuilder valid() {
        return GitHubCreateCheckRunPayloadBuilder.builder(ChecksCatalogFixtures.createCheckRunPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "conclusion is given and status is completed",
                        valid().status(GitHubCreateCheckRunStatus.COMPLETED)
                                .conclusion(GitHubCreateCheckRunConclusion.ACTION_REQUIRED)),
                Arguments.of(
                        "conclusion is missing and status is another value",
                        valid().status(GitHubCreateCheckRunStatus.QUEUED).conclusion(null)),
                Arguments.of(
                        "conclusion is missing and status is null",
                        valid().status(null).conclusion(null)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubCreateCheckRunPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
