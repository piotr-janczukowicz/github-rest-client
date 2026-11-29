package io.github.piotr_janczukowicz.github.api.codescanning;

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
class GitHubCreateVariantAnalysisPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenLanguageIsNull() {
        final GitHubCreateVariantAnalysisPayloadBuilder builder = GitHubCreateVariantAnalysisPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.createVariantAnalysisPayload())
                .language(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("language");
    }

    @Test
    void constructor_shouldRefuseNull_whenQueryPackIsNull() {
        final GitHubCreateVariantAnalysisPayloadBuilder builder = GitHubCreateVariantAnalysisPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.createVariantAnalysisPayload())
                .queryPack(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("queryPack");
    }

    @Test
    void constructor_shouldCopyRepositories_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreateVariantAnalysisPayload value = GitHubCreateVariantAnalysisPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.createVariantAnalysisPayload())
                .repositoryLists(null)
                .repositoryOwners(null)
                .repositories(source)
                .build();

        source.clear();

        assertThat(value.repositories()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenRepositoryListsHasTooManyItems() {
        final GitHubCreateVariantAnalysisPayloadBuilder builder = GitHubCreateVariantAnalysisPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.createVariantAnalysisPayload())
                .repositories(null)
                .repositoryOwners(null)
                .repositoryLists(List.of("item-0", "item-1"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveRepositoryListsNull_whenRepositoryListsIsNull() {
        final GitHubCreateVariantAnalysisPayload value = GitHubCreateVariantAnalysisPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.createVariantAnalysisPayload())
                .repositories(List.of("item-0"))
                .repositoryOwners(null)
                .repositoryLists(null)
                .build();

        assertThat(value.repositoryLists()).isNull();
    }

    @Test
    void constructor_shouldCopyRepositoryLists_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreateVariantAnalysisPayload value = GitHubCreateVariantAnalysisPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.createVariantAnalysisPayload())
                .repositories(null)
                .repositoryOwners(null)
                .repositoryLists(source)
                .build();

        source.clear();

        assertThat(value.repositoryLists()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenRepositoryOwnersHasTooManyItems() {
        final GitHubCreateVariantAnalysisPayloadBuilder builder = GitHubCreateVariantAnalysisPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.createVariantAnalysisPayload())
                .repositories(null)
                .repositoryLists(null)
                .repositoryOwners(List.of("item-0", "item-1"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveRepositoryOwnersNull_whenRepositoryOwnersIsNull() {
        final GitHubCreateVariantAnalysisPayload value = GitHubCreateVariantAnalysisPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.createVariantAnalysisPayload())
                .repositories(List.of("item-0"))
                .repositoryLists(null)
                .repositoryOwners(null)
                .build();

        assertThat(value.repositoryOwners()).isNull();
    }

    @Test
    void constructor_shouldCopyRepositoryOwners_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreateVariantAnalysisPayload value = GitHubCreateVariantAnalysisPayloadBuilder.builder(
                        CodeScanningCatalogFixtures.createVariantAnalysisPayload())
                .repositories(null)
                .repositoryLists(null)
                .repositoryOwners(source)
                .build();

        source.clear();

        assertThat(value.repositoryOwners()).isEqualTo(List.of("item-0"));
    }

    private static GitHubCreateVariantAnalysisPayloadBuilder valid() {
        return GitHubCreateVariantAnalysisPayloadBuilder.builder(
                CodeScanningCatalogFixtures.createVariantAnalysisPayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given",
                        valid().repositories(null).repositoryLists(null).repositoryOwners(null),
                        "exactly one of repositories, repositoryLists or repositoryOwners is required"),
                Arguments.of(
                        "repositories and repository lists are given",
                        valid().repositories(List.of("item-0"))
                                .repositoryLists(List.of("item-0"))
                                .repositoryOwners(null),
                        "exactly one of repositories, repositoryLists or repositoryOwners is required"),
                Arguments.of(
                        "repositories and repository owners are given",
                        valid().repositories(List.of("item-0"))
                                .repositoryLists(null)
                                .repositoryOwners(List.of("item-0")),
                        "exactly one of repositories, repositoryLists or repositoryOwners is required"),
                Arguments.of(
                        "repository lists and repository owners are given",
                        valid().repositories(null)
                                .repositoryLists(List.of("item-0"))
                                .repositoryOwners(List.of("item-0")),
                        "exactly one of repositories, repositoryLists or repositoryOwners is required"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitHubCreateVariantAnalysisPayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only repositories is given",
                        valid().repositories(List.of("item-0"))
                                .repositoryLists(null)
                                .repositoryOwners(null)),
                Arguments.of(
                        "only repository lists is given",
                        valid().repositories(null)
                                .repositoryLists(List.of("item-0"))
                                .repositoryOwners(null)),
                Arguments.of(
                        "only repository owners is given",
                        valid().repositories(null).repositoryLists(null).repositoryOwners(List.of("item-0"))));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubCreateVariantAnalysisPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
