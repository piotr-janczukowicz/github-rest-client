package io.github.piotr_janczukowicz.github.api.migrations;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;

public final class MigrationsCatalogFixtures {

    private MigrationsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubGetStatusForAuthenticatedUserFilter getStatusForAuthenticatedUserFilter() {
        return GitHubGetStatusForAuthenticatedUserFilterBuilder.builder()
                .exclude(List.of("exclude"))
                .build();
    }

    public static GitHubImport importValue() {
        return GitHubImportBuilder.builder()
                .vcs("vcs")
                .useLfs(GitHubImportLfsPreference.of(true))
                .vcsUrl("vcs_url")
                .svcRoot("svc_root")
                .tfvcProject("tfvc_project")
                .status(GitHubImportStatus.AUTH)
                .statusText("status_text")
                .failedStep("failed_step")
                .errorMessage("error_message")
                .importPercent(1)
                .commitCount(1)
                .pushPercent(1)
                .hasLargeFiles(true)
                .largeFilesSize(3_000_000_000L)
                .largeFilesCount(1)
                .projectChoices(List.of(importProjectChoice()))
                .message("message")
                .authorsCount(1)
                .url("url")
                .htmlUrl("html_url")
                .authorsUrl("authors_url")
                .repositoryUrl("repository_url")
                .svnRoot("svn_root")
                .build();
    }

    public static GitHubImportProjectChoice importProjectChoice() {
        return GitHubImportProjectChoiceBuilder.builder()
                .vcs("vcs")
                .tfvcProject("tfvc_project")
                .humanName("human_name")
                .build();
    }

    public static GitHubListMigrationsForOrgFilter listMigrationsForOrgFilter() {
        return GitHubListMigrationsForOrgFilterBuilder.builder()
                .exclude(List.of(GitHubMigrationExclude.REPOSITORIES))
                .build();
    }

    public static GitHubMapCommitAuthorPayload mapCommitAuthorPayload() {
        return GitHubMapCommitAuthorPayloadBuilder.builder()
                .email("email")
                .name("name")
                .build();
    }

    public static GitHubMigration migration() {
        return GitHubMigrationBuilder.builder()
                .id(3_000_000_000L)
                .owner(CommonCatalogFixtures.simpleUser())
                .guid("0b989ba4-242f-11e5-81e1-c7b6966d2516")
                .state("pending")
                .lockRepositories(true)
                .excludeMetadata(true)
                .excludeGitData(true)
                .excludeAttachments(true)
                .excludeReleases(true)
                .excludeOwnerProjects(true)
                .orgMetadataOnly(true)
                .url("https://api.github.com/orgs/octo-org/migrations/79")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .nodeId("node_id")
                .archiveUrl("archive_url")
                .exclude(List.of("exclude"))
                .repositories(List.of(CommonCatalogFixtures.simpleRepository()))
                .build();
    }

    public static GitHubPorterAuthor porterAuthor() {
        return GitHubPorterAuthorBuilder.builder()
                .id(3_000_000_000L)
                .remoteId("remote_id")
                .remoteName("remote_name")
                .email("email")
                .name("name")
                .url("url")
                .importUrl("import_url")
                .build();
    }

    public static GitHubPorterLargeFile porterLargeFile() {
        return GitHubPorterLargeFileBuilder.builder()
                .refName("ref_name")
                .path("path")
                .oid("oid")
                .size(3_000_000_000L)
                .build();
    }

    public static GitHubSetLfsPreferencePayload setLfsPreferencePayload() {
        return GitHubSetLfsPreferencePayloadBuilder.builder()
                .useLfs(GitHubImportUseLfs.OPT_IN)
                .build();
    }

    public static GitHubStartImportPayload startImportPayload() {
        return GitHubStartImportPayloadBuilder.builder()
                .vcsUrl("vcs_url")
                .vcs(GitHubImportVcs.SUBVERSION)
                .vcsUsername("vcs_username")
                .vcsPassword("vcs_password")
                .tfvcProject("tfvc_project")
                .build();
    }

    public static GitHubStartMigrationForAuthenticatedUserPayload startMigrationForAuthenticatedUserPayload() {
        return GitHubStartMigrationForAuthenticatedUserPayloadBuilder.builder()
                .lockRepositories(true)
                .excludeMetadata(true)
                .excludeGitData(true)
                .excludeAttachments(true)
                .excludeReleases(true)
                .excludeOwnerProjects(true)
                .orgMetadataOnly(true)
                .exclude(List.of(GitHubMigrationExclude.REPOSITORIES))
                .repositories(List.of("acme/widgets"))
                .build();
    }

    public static GitHubStartMigrationForOrgPayload startMigrationForOrgPayload() {
        return GitHubStartMigrationForOrgPayloadBuilder.builder()
                .repositories(List.of("repository"))
                .lockRepositories(true)
                .excludeMetadata(true)
                .excludeGitData(true)
                .excludeAttachments(true)
                .excludeReleases(true)
                .excludeOwnerProjects(true)
                .orgMetadataOnly(true)
                .exclude(List.of(GitHubMigrationExclude.REPOSITORIES))
                .build();
    }

    public static GitHubUpdateImportPayload updateImportPayload() {
        return GitHubUpdateImportPayloadBuilder.builder()
                .vcsUsername("vcs_username")
                .vcsPassword("vcs_password")
                .vcs(GitHubImportVcs.SUBVERSION)
                .tfvcProject("\"project1\"")
                .build();
    }
}
