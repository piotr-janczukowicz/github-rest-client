package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitDatabaseCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenBlobIsCopied() {
        final GitHubBlob fixture = GitDatabaseCatalogFixtures.blob();

        assertThat(GitHubBlobBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateBlobPayloadIsCopied() {
        final GitHubCreateBlobPayload fixture = GitDatabaseCatalogFixtures.createBlobPayload();

        assertThat(GitHubCreateBlobPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCommitAuthorIsCopied() {
        final GitHubCreateCommitAuthor fixture = GitDatabaseCatalogFixtures.createCommitAuthor();

        assertThat(GitHubCreateCommitAuthorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCommitCommitterIsCopied() {
        final GitHubCreateCommitCommitter fixture = GitDatabaseCatalogFixtures.createCommitCommitter();

        assertThat(GitHubCreateCommitCommitterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCommitPayloadIsCopied() {
        final GitHubCreateCommitPayload fixture = GitDatabaseCatalogFixtures.createCommitPayload();

        assertThat(GitHubCreateCommitPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateRefPayloadIsCopied() {
        final GitHubCreateRefPayload fixture = GitDatabaseCatalogFixtures.createRefPayload();

        assertThat(GitHubCreateRefPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateTagPayloadIsCopied() {
        final GitHubCreateTagPayload fixture = GitDatabaseCatalogFixtures.createTagPayload();

        assertThat(GitHubCreateTagPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateTagTaggerIsCopied() {
        final GitHubCreateTagTagger fixture = GitDatabaseCatalogFixtures.createTagTagger();

        assertThat(GitHubCreateTagTaggerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateTreeEntryIsCopied() {
        final GitHubCreateTreeEntry fixture = GitDatabaseCatalogFixtures.createTreeEntry();

        assertThat(GitHubCreateTreeEntryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateTreePayloadIsCopied() {
        final GitHubCreateTreePayload fixture = GitDatabaseCatalogFixtures.createTreePayload();

        assertThat(GitHubCreateTreePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetTreeFilterIsCopied() {
        final GitHubGetTreeFilter fixture = GitDatabaseCatalogFixtures.getTreeFilter();

        assertThat(GitHubGetTreeFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGitCommitIsCopied() {
        final GitHubGitCommit fixture = GitDatabaseCatalogFixtures.gitCommit();

        assertThat(GitHubGitCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGitCommitParentIsCopied() {
        final GitHubGitCommitParent fixture = GitDatabaseCatalogFixtures.gitCommitParent();

        assertThat(GitHubGitCommitParentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGitCommitTreeIsCopied() {
        final GitHubGitCommitTree fixture = GitDatabaseCatalogFixtures.gitCommitTree();

        assertThat(GitHubGitCommitTreeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGitCommitUserIsCopied() {
        final GitHubGitCommitUser fixture = GitDatabaseCatalogFixtures.gitCommitUser();

        assertThat(GitHubGitCommitUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGitCommitVerificationIsCopied() {
        final GitHubGitCommitVerification fixture = GitDatabaseCatalogFixtures.gitCommitVerification();

        assertThat(GitHubGitCommitVerificationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGitRefIsCopied() {
        final GitHubGitRef fixture = GitDatabaseCatalogFixtures.gitRef();

        assertThat(GitHubGitRefBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGitRefObjectIsCopied() {
        final GitHubGitRefObject fixture = GitDatabaseCatalogFixtures.gitRefObject();

        assertThat(GitHubGitRefObjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGitTagIsCopied() {
        final GitHubGitTag fixture = GitDatabaseCatalogFixtures.gitTag();

        assertThat(GitHubGitTagBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGitTagObjectIsCopied() {
        final GitHubGitTagObject fixture = GitDatabaseCatalogFixtures.gitTagObject();

        assertThat(GitHubGitTagObjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGitTagTaggerIsCopied() {
        final GitHubGitTagTagger fixture = GitDatabaseCatalogFixtures.gitTagTagger();

        assertThat(GitHubGitTagTaggerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGitTreeIsCopied() {
        final GitHubGitTree fixture = GitDatabaseCatalogFixtures.gitTree();

        assertThat(GitHubGitTreeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGitTreeEntryIsCopied() {
        final GitHubGitTreeEntry fixture = GitDatabaseCatalogFixtures.gitTreeEntry();

        assertThat(GitHubGitTreeEntryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenShortBlobIsCopied() {
        final GitHubShortBlob fixture = GitDatabaseCatalogFixtures.shortBlob();

        assertThat(GitHubShortBlobBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateRefPayloadIsCopied() {
        final GitHubUpdateRefPayload fixture = GitDatabaseCatalogFixtures.updateRefPayload();

        assertThat(GitHubUpdateRefPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
