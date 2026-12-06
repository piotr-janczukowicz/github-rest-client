package io.github.piotr_janczukowicz.github.api.migrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubStartMigrationForAuthenticatedUserPayloadTest {

    @Test
    void constructor_shouldCopyExclude_whenSourceChanges() {
        final List<GitHubMigrationExclude> source = new ArrayList<>(List.of(GitHubMigrationExclude.REPOSITORIES));
        final GitHubStartMigrationForAuthenticatedUserPayload value =
                GitHubStartMigrationForAuthenticatedUserPayloadBuilder.builder(
                                MigrationsCatalogFixtures.startMigrationForAuthenticatedUserPayload())
                        .exclude(source)
                        .build();

        source.clear();

        assertThat(value.exclude()).isEqualTo(List.of(GitHubMigrationExclude.REPOSITORIES));
    }

    @Test
    void constructor_shouldRefuseNull_whenRepositoriesIsNull() {
        final GitHubStartMigrationForAuthenticatedUserPayloadBuilder builder =
                GitHubStartMigrationForAuthenticatedUserPayloadBuilder.builder(
                                MigrationsCatalogFixtures.startMigrationForAuthenticatedUserPayload())
                        .repositories(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositories");
    }

    @Test
    void constructor_shouldCopyRepositories_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubStartMigrationForAuthenticatedUserPayload value =
                GitHubStartMigrationForAuthenticatedUserPayloadBuilder.builder(
                                MigrationsCatalogFixtures.startMigrationForAuthenticatedUserPayload())
                        .repositories(source)
                        .build();

        source.clear();

        assertThat(value.repositories()).isEqualTo(List.of("item-0"));
    }
}
