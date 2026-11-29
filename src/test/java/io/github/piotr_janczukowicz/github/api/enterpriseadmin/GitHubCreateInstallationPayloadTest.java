package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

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
class GitHubCreateInstallationPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenClientIdIsNull() {
        final GitHubCreateInstallationPayloadBuilder builder = GitHubCreateInstallationPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.createInstallationPayload())
                .clientId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("clientId");
    }

    @Test
    void constructor_shouldRefuseNull_whenRepositorySelectionIsNull() {
        final GitHubCreateInstallationPayloadBuilder builder = GitHubCreateInstallationPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.createInstallationPayload())
                .repositorySelection(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositorySelection");
    }

    @Test
    void constructor_shouldRefuse_whenRepositoriesHasTooManyItems() {
        final GitHubCreateInstallationPayloadBuilder builder = GitHubCreateInstallationPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.createInstallationPayload())
                .repositories(List.of(
                        "item-0", "item-1", "item-2", "item-3", "item-4", "item-5", "item-6", "item-7", "item-8",
                        "item-9", "item-10", "item-11", "item-12", "item-13", "item-14", "item-15", "item-16",
                        "item-17", "item-18", "item-19", "item-20", "item-21", "item-22", "item-23", "item-24",
                        "item-25", "item-26", "item-27", "item-28", "item-29", "item-30", "item-31", "item-32",
                        "item-33", "item-34", "item-35", "item-36", "item-37", "item-38", "item-39", "item-40",
                        "item-41", "item-42", "item-43", "item-44", "item-45", "item-46", "item-47", "item-48",
                        "item-49", "item-50"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveRepositoriesNull_whenRepositoriesIsNull() {
        final GitHubCreateInstallationPayload value = GitHubCreateInstallationPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.createInstallationPayload())
                .repositories(null)
                .build();

        assertThat(value.repositories()).isNull();
    }

    @Test
    void constructor_shouldCopyRepositories_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreateInstallationPayload value = GitHubCreateInstallationPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.createInstallationPayload())
                .repositories(source)
                .build();

        source.clear();

        assertThat(value.repositories()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenRepositoriesIsMissingAndRepositorySelectionIsSelected() {
        final GitHubCreateInstallationPayloadBuilder builder = GitHubCreateInstallationPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.createInstallationPayload())
                .repositorySelection(GitHubCreateInstallationRepositorySelection.SELECTED)
                .repositories(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("repositories is required when repositorySelection is selected");
    }

    private static GitHubCreateInstallationPayloadBuilder valid() {
        return GitHubCreateInstallationPayloadBuilder.builder(
                EnterpriseAdminCatalogFixtures.createInstallationPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "repositories is given and repository selection is selected",
                        valid().repositorySelection(GitHubCreateInstallationRepositorySelection.SELECTED)
                                .repositories(List.of("item-0"))),
                Arguments.of(
                        "repositories is missing and repository selection is another value",
                        valid().repositorySelection(GitHubCreateInstallationRepositorySelection.ALL)
                                .repositories(null)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubCreateInstallationPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
