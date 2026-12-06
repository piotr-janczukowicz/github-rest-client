package io.github.piotr_janczukowicz.github.api.gists;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GistsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCreateCommentPayloadIsCopied() {
        final GitHubCreateCommentPayload fixture = GistsCatalogFixtures.createCommentPayload();

        assertThat(GitHubCreateCommentPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateGistFileIsCopied() {
        final GitHubCreateGistFile fixture = GistsCatalogFixtures.createGistFile();

        assertThat(GitHubCreateGistFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateGistPayloadIsCopied() {
        final GitHubCreateGistPayload fixture = GistsCatalogFixtures.createGistPayload();

        assertThat(GitHubCreateGistPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGistCommentIsCopied() {
        final GitHubGistComment fixture = GistsCatalogFixtures.gistComment();

        assertThat(GitHubGistCommentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGistCommitIsCopied() {
        final GitHubGistCommit fixture = GistsCatalogFixtures.gistCommit();

        assertThat(GitHubGistCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGistCommitChangeStatusIsCopied() {
        final GitHubGistCommitChangeStatus fixture = GistsCatalogFixtures.gistCommitChangeStatus();

        assertThat(GitHubGistCommitChangeStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGistSimpleIsCopied() {
        final GitHubGistSimple fixture = GistsCatalogFixtures.gistSimple();

        assertThat(GitHubGistSimpleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGistSimpleFileIsCopied() {
        final GitHubGistSimpleFile fixture = GistsCatalogFixtures.gistSimpleFile();

        assertThat(GitHubGistSimpleFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGistSimpleForkOfIsCopied() {
        final GitHubGistSimpleForkOf fixture = GistsCatalogFixtures.gistSimpleForkOf();

        assertThat(GitHubGistSimpleForkOfBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGistSimpleForkOfFileIsCopied() {
        final GitHubGistSimpleForkOfFile fixture = GistsCatalogFixtures.gistSimpleForkOfFile();

        assertThat(GitHubGistSimpleForkOfFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListGistsFilterIsCopied() {
        final GitHubListGistsFilter fixture = GistsCatalogFixtures.listGistsFilter();

        assertThat(GitHubListGistsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListGistsForUserFilterIsCopied() {
        final GitHubListGistsForUserFilter fixture = GistsCatalogFixtures.listGistsForUserFilter();

        assertThat(GitHubListGistsForUserFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListPublicGistsFilterIsCopied() {
        final GitHubListPublicGistsFilter fixture = GistsCatalogFixtures.listPublicGistsFilter();

        assertThat(GitHubListPublicGistsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListStarredFilterIsCopied() {
        final GitHubListStarredFilter fixture = GistsCatalogFixtures.listStarredFilter();

        assertThat(GitHubListStarredFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateCommentPayloadIsCopied() {
        final GitHubUpdateCommentPayload fixture = GistsCatalogFixtures.updateCommentPayload();

        assertThat(GitHubUpdateCommentPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateGistFileIsCopied() {
        final GitHubUpdateGistFile fixture = GistsCatalogFixtures.updateGistFile();

        assertThat(GitHubUpdateGistFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateGistPayloadIsCopied() {
        final GitHubUpdateGistPayload fixture = GistsCatalogFixtures.updateGistPayload();

        assertThat(GitHubUpdateGistPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
