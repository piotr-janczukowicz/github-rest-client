package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitDatabaseCatalogFixturesTest {

    @Test
    void blob_shouldEqualItsBuilderCopy() {
        final GitHubBlob fixture = GitDatabaseCatalogFixtures.blob();

        assertThat(GitHubBlobBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createBlobPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateBlobPayload fixture = GitDatabaseCatalogFixtures.createBlobPayload();

        assertThat(GitHubCreateBlobPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createCommitAuthor_shouldEqualItsBuilderCopy() {
        final GitHubCreateCommitAuthor fixture = GitDatabaseCatalogFixtures.createCommitAuthor();

        assertThat(GitHubCreateCommitAuthorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createCommitCommitter_shouldEqualItsBuilderCopy() {
        final GitHubCreateCommitCommitter fixture = GitDatabaseCatalogFixtures.createCommitCommitter();

        assertThat(GitHubCreateCommitCommitterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createCommitPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateCommitPayload fixture = GitDatabaseCatalogFixtures.createCommitPayload();

        assertThat(GitHubCreateCommitPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createRefPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateRefPayload fixture = GitDatabaseCatalogFixtures.createRefPayload();

        assertThat(GitHubCreateRefPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createTagPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateTagPayload fixture = GitDatabaseCatalogFixtures.createTagPayload();

        assertThat(GitHubCreateTagPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createTagTagger_shouldEqualItsBuilderCopy() {
        final GitHubCreateTagTagger fixture = GitDatabaseCatalogFixtures.createTagTagger();

        assertThat(GitHubCreateTagTaggerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createTreeEntry_shouldEqualItsBuilderCopy() {
        final GitHubCreateTreeEntry fixture = GitDatabaseCatalogFixtures.createTreeEntry();

        assertThat(GitHubCreateTreeEntryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createTreePayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateTreePayload fixture = GitDatabaseCatalogFixtures.createTreePayload();

        assertThat(GitHubCreateTreePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void getTreeFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetTreeFilter fixture = GitDatabaseCatalogFixtures.getTreeFilter();

        assertThat(GitHubGetTreeFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gitCommit_shouldEqualItsBuilderCopy() {
        final GitHubGitCommit fixture = GitDatabaseCatalogFixtures.gitCommit();

        assertThat(GitHubGitCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gitCommitParent_shouldEqualItsBuilderCopy() {
        final GitHubGitCommitParent fixture = GitDatabaseCatalogFixtures.gitCommitParent();

        assertThat(GitHubGitCommitParentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gitCommitTree_shouldEqualItsBuilderCopy() {
        final GitHubGitCommitTree fixture = GitDatabaseCatalogFixtures.gitCommitTree();

        assertThat(GitHubGitCommitTreeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gitCommitUser_shouldEqualItsBuilderCopy() {
        final GitHubGitCommitUser fixture = GitDatabaseCatalogFixtures.gitCommitUser();

        assertThat(GitHubGitCommitUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gitCommitVerification_shouldEqualItsBuilderCopy() {
        final GitHubGitCommitVerification fixture = GitDatabaseCatalogFixtures.gitCommitVerification();

        assertThat(GitHubGitCommitVerificationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gitRef_shouldEqualItsBuilderCopy() {
        final GitHubGitRef fixture = GitDatabaseCatalogFixtures.gitRef();

        assertThat(GitHubGitRefBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gitRefObject_shouldEqualItsBuilderCopy() {
        final GitHubGitRefObject fixture = GitDatabaseCatalogFixtures.gitRefObject();

        assertThat(GitHubGitRefObjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gitTag_shouldEqualItsBuilderCopy() {
        final GitHubGitTag fixture = GitDatabaseCatalogFixtures.gitTag();

        assertThat(GitHubGitTagBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gitTagObject_shouldEqualItsBuilderCopy() {
        final GitHubGitTagObject fixture = GitDatabaseCatalogFixtures.gitTagObject();

        assertThat(GitHubGitTagObjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gitTagTagger_shouldEqualItsBuilderCopy() {
        final GitHubGitTagTagger fixture = GitDatabaseCatalogFixtures.gitTagTagger();

        assertThat(GitHubGitTagTaggerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gitTree_shouldEqualItsBuilderCopy() {
        final GitHubGitTree fixture = GitDatabaseCatalogFixtures.gitTree();

        assertThat(GitHubGitTreeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gitTreeEntry_shouldEqualItsBuilderCopy() {
        final GitHubGitTreeEntry fixture = GitDatabaseCatalogFixtures.gitTreeEntry();

        assertThat(GitHubGitTreeEntryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void shortBlob_shouldEqualItsBuilderCopy() {
        final GitHubShortBlob fixture = GitDatabaseCatalogFixtures.shortBlob();

        assertThat(GitHubShortBlobBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateRefPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateRefPayload fixture = GitDatabaseCatalogFixtures.updateRefPayload();

        assertThat(GitHubUpdateRefPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
