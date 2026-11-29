package io.github.piotr_janczukowicz.github.api.users;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubGetUserContextFilterTest {

    private static GitHubGetUserContextFilterBuilder valid() {
        return GitHubGetUserContextFilterBuilder.builder(GitHubGetUserContextFilterBuilder.builder()
                .subjectType(GitHubUserContextSubjectType.ORGANIZATION)
                .subjectId("subject_id")
                .build());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "subject type is missing from subject type subject id",
                        valid().subjectType(null).subjectId("item"),
                        "subjectType and subjectId must both be given or both be null"),
                Arguments.of(
                        "subject id is missing from subject type subject id",
                        valid().subjectType(GitHubUserContextSubjectType.ORGANIZATION)
                                .subjectId(null),
                        "subjectType and subjectId must both be given or both be null"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitHubGetUserContextFilterBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "none of subject type subject id is given",
                        valid().subjectType(null).subjectId(null)),
                Arguments.of(
                        "subject type subject id are given",
                        valid().subjectType(GitHubUserContextSubjectType.ORGANIZATION)
                                .subjectId("item")));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubGetUserContextFilterBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubGetUserContextFilter filter = GitHubGetUserContextFilterBuilder.builder()
                .subjectType(GitHubUserContextSubjectType.ORGANIZATION)
                .subjectId("subject_id")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(Map.entry("subject_type", "organization"), Map.entry("subject_id", "subject_id"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubGetUserContextFilter filter = GitHubGetUserContextFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
