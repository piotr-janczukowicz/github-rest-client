package io.github.piotr_janczukowicz.github.api.migrations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MigrationsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGetStatusForAuthenticatedUserFilterIsCopied() {
        final GitHubGetStatusForAuthenticatedUserFilter fixture =
                MigrationsCatalogFixtures.getStatusForAuthenticatedUserFilter();

        assertThat(GitHubGetStatusForAuthenticatedUserFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenImportValueIsCopied() {
        final GitHubImport fixture = MigrationsCatalogFixtures.importValue();

        assertThat(GitHubImportBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenImportProjectChoiceIsCopied() {
        final GitHubImportProjectChoice fixture = MigrationsCatalogFixtures.importProjectChoice();

        assertThat(GitHubImportProjectChoiceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListMigrationsForOrgFilterIsCopied() {
        final GitHubListMigrationsForOrgFilter fixture = MigrationsCatalogFixtures.listMigrationsForOrgFilter();

        assertThat(GitHubListMigrationsForOrgFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMapCommitAuthorPayloadIsCopied() {
        final GitHubMapCommitAuthorPayload fixture = MigrationsCatalogFixtures.mapCommitAuthorPayload();

        assertThat(GitHubMapCommitAuthorPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMigrationIsCopied() {
        final GitHubMigration fixture = MigrationsCatalogFixtures.migration();

        assertThat(GitHubMigrationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPorterAuthorIsCopied() {
        final GitHubPorterAuthor fixture = MigrationsCatalogFixtures.porterAuthor();

        assertThat(GitHubPorterAuthorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPorterLargeFileIsCopied() {
        final GitHubPorterLargeFile fixture = MigrationsCatalogFixtures.porterLargeFile();

        assertThat(GitHubPorterLargeFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetLfsPreferencePayloadIsCopied() {
        final GitHubSetLfsPreferencePayload fixture = MigrationsCatalogFixtures.setLfsPreferencePayload();

        assertThat(GitHubSetLfsPreferencePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenStartImportPayloadIsCopied() {
        final GitHubStartImportPayload fixture = MigrationsCatalogFixtures.startImportPayload();

        assertThat(GitHubStartImportPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenStartMigrationForAuthenticatedUserPayloadIsCopied() {
        final GitHubStartMigrationForAuthenticatedUserPayload fixture =
                MigrationsCatalogFixtures.startMigrationForAuthenticatedUserPayload();

        assertThat(GitHubStartMigrationForAuthenticatedUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenStartMigrationForOrgPayloadIsCopied() {
        final GitHubStartMigrationForOrgPayload fixture = MigrationsCatalogFixtures.startMigrationForOrgPayload();

        assertThat(GitHubStartMigrationForOrgPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateImportPayloadIsCopied() {
        final GitHubUpdateImportPayload fixture = MigrationsCatalogFixtures.updateImportPayload();

        assertThat(GitHubUpdateImportPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
