package io.github.piotr_janczukowicz.github.api.migrations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MigrationsCatalogFixturesTest {

    @Test
    void getStatusForAuthenticatedUserFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetStatusForAuthenticatedUserFilter fixture =
                MigrationsCatalogFixtures.getStatusForAuthenticatedUserFilter();

        assertThat(GitHubGetStatusForAuthenticatedUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void importValue_shouldEqualItsBuilderCopy() {
        final GitHubImport fixture = MigrationsCatalogFixtures.importValue();

        assertThat(GitHubImportBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void importProjectChoice_shouldEqualItsBuilderCopy() {
        final GitHubImportProjectChoice fixture = MigrationsCatalogFixtures.importProjectChoice();

        assertThat(GitHubImportProjectChoiceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listForOrgFilter_shouldEqualItsBuilderCopy() {
        final GitHubListForOrgFilter fixture = MigrationsCatalogFixtures.listForOrgFilter();

        assertThat(GitHubListForOrgFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void mapCommitAuthorPayload_shouldEqualItsBuilderCopy() {
        final GitHubMapCommitAuthorPayload fixture = MigrationsCatalogFixtures.mapCommitAuthorPayload();

        assertThat(GitHubMapCommitAuthorPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void migration_shouldEqualItsBuilderCopy() {
        final GitHubMigration fixture = MigrationsCatalogFixtures.migration();

        assertThat(GitHubMigrationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void porterAuthor_shouldEqualItsBuilderCopy() {
        final GitHubPorterAuthor fixture = MigrationsCatalogFixtures.porterAuthor();

        assertThat(GitHubPorterAuthorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void porterLargeFile_shouldEqualItsBuilderCopy() {
        final GitHubPorterLargeFile fixture = MigrationsCatalogFixtures.porterLargeFile();

        assertThat(GitHubPorterLargeFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void setLfsPreferencePayload_shouldEqualItsBuilderCopy() {
        final GitHubSetLfsPreferencePayload fixture = MigrationsCatalogFixtures.setLfsPreferencePayload();

        assertThat(GitHubSetLfsPreferencePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void startForAuthenticatedUserPayload_shouldEqualItsBuilderCopy() {
        final GitHubStartForAuthenticatedUserPayload fixture =
                MigrationsCatalogFixtures.startForAuthenticatedUserPayload();

        assertThat(GitHubStartForAuthenticatedUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void startForOrgPayload_shouldEqualItsBuilderCopy() {
        final GitHubStartForOrgPayload fixture = MigrationsCatalogFixtures.startForOrgPayload();

        assertThat(GitHubStartForOrgPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void startImportPayload_shouldEqualItsBuilderCopy() {
        final GitHubStartImportPayload fixture = MigrationsCatalogFixtures.startImportPayload();

        assertThat(GitHubStartImportPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateImportPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateImportPayload fixture = MigrationsCatalogFixtures.updateImportPayload();

        assertThat(GitHubUpdateImportPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
