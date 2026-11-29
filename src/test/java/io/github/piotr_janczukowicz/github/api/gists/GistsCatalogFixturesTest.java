package io.github.piotr_janczukowicz.github.api.gists;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GistsCatalogFixturesTest {

    @Test
    void createCommentPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateCommentPayload fixture = GistsCatalogFixtures.createCommentPayload();

        assertThat(GitHubCreateCommentPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createGistFile_shouldEqualItsBuilderCopy() {
        final GitHubCreateGistFile fixture = GistsCatalogFixtures.createGistFile();

        assertThat(GitHubCreateGistFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreatePayload fixture = GistsCatalogFixtures.createPayload();

        assertThat(GitHubCreatePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gistComment_shouldEqualItsBuilderCopy() {
        final GitHubGistComment fixture = GistsCatalogFixtures.gistComment();

        assertThat(GitHubGistCommentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gistCommit_shouldEqualItsBuilderCopy() {
        final GitHubGistCommit fixture = GistsCatalogFixtures.gistCommit();

        assertThat(GitHubGistCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gistCommitChangeStatus_shouldEqualItsBuilderCopy() {
        final GitHubGistCommitChangeStatus fixture = GistsCatalogFixtures.gistCommitChangeStatus();

        assertThat(GitHubGistCommitChangeStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gistSimple_shouldEqualItsBuilderCopy() {
        final GitHubGistSimple fixture = GistsCatalogFixtures.gistSimple();

        assertThat(GitHubGistSimpleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gistSimpleFile_shouldEqualItsBuilderCopy() {
        final GitHubGistSimpleFile fixture = GistsCatalogFixtures.gistSimpleFile();

        assertThat(GitHubGistSimpleFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gistSimpleForkOf_shouldEqualItsBuilderCopy() {
        final GitHubGistSimpleForkOf fixture = GistsCatalogFixtures.gistSimpleForkOf();

        assertThat(GitHubGistSimpleForkOfBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void gistSimpleForkOfFile_shouldEqualItsBuilderCopy() {
        final GitHubGistSimpleForkOfFile fixture = GistsCatalogFixtures.gistSimpleForkOfFile();

        assertThat(GitHubGistSimpleForkOfFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listFilter_shouldEqualItsBuilderCopy() {
        final GitHubListFilter fixture = GistsCatalogFixtures.listFilter();

        assertThat(GitHubListFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listForUserFilter_shouldEqualItsBuilderCopy() {
        final GitHubListForUserFilter fixture = GistsCatalogFixtures.listForUserFilter();

        assertThat(GitHubListForUserFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listPublicFilter_shouldEqualItsBuilderCopy() {
        final GitHubListPublicFilter fixture = GistsCatalogFixtures.listPublicFilter();

        assertThat(GitHubListPublicFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void listStarredFilter_shouldEqualItsBuilderCopy() {
        final GitHubListStarredFilter fixture = GistsCatalogFixtures.listStarredFilter();

        assertThat(GitHubListStarredFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateCommentPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateCommentPayload fixture = GistsCatalogFixtures.updateCommentPayload();

        assertThat(GitHubUpdateCommentPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateGistFile_shouldEqualItsBuilderCopy() {
        final GitHubUpdateGistFile fixture = GistsCatalogFixtures.updateGistFile();

        assertThat(GitHubUpdateGistFileBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updatePayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdatePayload fixture = GistsCatalogFixtures.updatePayload();

        assertThat(GitHubUpdatePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
