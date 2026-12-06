package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.GitHubMergeCommitMessage;
import io.github.piotr_janczukowicz.github.api.common.GitHubMergeCommitTitle;
import io.github.piotr_janczukowicz.github.api.common.GitHubSquashMergeCommitMessage;
import io.github.piotr_janczukowicz.github.api.common.GitHubSquashMergeCommitTitle;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCreateRepositoryInOrgPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCreateRepositoryInOrgPayloadBuilder builder = GitHubCreateRepositoryInOrgPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createRepositoryInOrgPayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldLeaveCustomPropertiesNull_whenCustomPropertiesIsNull() {
        final GitHubCreateRepositoryInOrgPayload value = GitHubCreateRepositoryInOrgPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createRepositoryInOrgPayload())
                .customProperties(null)
                .build();

        assertThat(value.customProperties()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenCustomPropertiesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitHubCreateRepositoryInOrgPayload value = GitHubCreateRepositoryInOrgPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createRepositoryInOrgPayload())
                .customProperties(values)
                .build();

        assertThat(value.customProperties()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyCustomProperties_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitHubCreateRepositoryInOrgPayload value = GitHubCreateRepositoryInOrgPayloadBuilder.builder(
                        RepositoriesCatalogFixtures.createRepositoryInOrgPayload())
                .customProperties(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.customProperties()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    private static GitHubCreateRepositoryInOrgPayloadBuilder valid() {
        return GitHubCreateRepositoryInOrgPayloadBuilder.builder(
                RepositoriesCatalogFixtures.createRepositoryInOrgPayload());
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
            final String name, final GitHubCreateRepositoryInOrgPayloadBuilder builder, final String message) {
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
            final String name, final GitHubCreateRepositoryInOrgPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
