package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.GitHubMergeCommitMessage;
import io.github.piotr_janczukowicz.github.api.common.GitHubMergeCommitTitle;
import io.github.piotr_janczukowicz.github.api.common.GitHubSquashMergeCommitMessage;
import io.github.piotr_janczukowicz.github.api.common.GitHubSquashMergeCommitTitle;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCreateRepositoryForAuthenticatedUserPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder builder =
                GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder.builder(
                                RepositoriesCatalogFixtures.createRepositoryForAuthenticatedUserPayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    private static GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder valid() {
        return GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder.builder(
                RepositoriesCatalogFixtures.createRepositoryForAuthenticatedUserPayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "squash merge commit title is missing and squash merge commit message is given",
                        valid().squashMergeCommitMessage(GitHubSquashMergeCommitMessage.PR_BODY)
                                .squashMergeCommitTitle(null),
                        "squashMergeCommitTitle is required when squashMergeCommitMessage is given"),
                Arguments.of(
                        "merge commit title is missing and merge commit message is given",
                        valid().mergeCommitMessage(GitHubMergeCommitMessage.PR_BODY)
                                .mergeCommitTitle(null),
                        "mergeCommitTitle is required when mergeCommitMessage is given"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name,
            final GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder builder,
            final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "squash merge commit message is null and squash merge commit title is null",
                        valid().squashMergeCommitMessage(null).squashMergeCommitTitle(null)),
                Arguments.of(
                        "squash merge commit message and squash merge commit title is given",
                        valid().squashMergeCommitMessage(GitHubSquashMergeCommitMessage.PR_BODY)
                                .squashMergeCommitTitle(GitHubSquashMergeCommitTitle.PR_TITLE)),
                Arguments.of(
                        "merge commit message is null and merge commit title is null",
                        valid().mergeCommitMessage(null).mergeCommitTitle(null)),
                Arguments.of(
                        "merge commit message and merge commit title is given",
                        valid().mergeCommitMessage(GitHubMergeCommitMessage.PR_BODY)
                                .mergeCommitTitle(GitHubMergeCommitTitle.PR_TITLE)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubCreateRepositoryForAuthenticatedUserPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
