package io.github.piotr_janczukowicz.github.api.commits;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CommitsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenBranchShortIsCopied() {
        final GitHubBranchShort fixture = CommitsCatalogFixtures.branchShort();

        assertThat(GitHubBranchShortBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBranchShortCommitIsCopied() {
        final GitHubBranchShortCommit fixture = CommitsCatalogFixtures.branchShortCommit();

        assertThat(GitHubBranchShortCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCombinedCommitStatusIsCopied() {
        final GitHubCombinedCommitStatus fixture = CommitsCatalogFixtures.combinedCommitStatus();

        assertThat(GitHubCombinedCommitStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitComparisonIsCopied() {
        final GitHubCommitComparison fixture = CommitsCatalogFixtures.commitComparison();

        assertThat(GitHubCommitComparisonBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitStatusIsCopied() {
        final GitHubCommitStatus fixture = CommitsCatalogFixtures.commitStatus();

        assertThat(GitHubCommitStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCommitCommentPayloadIsCopied() {
        final GitHubCreateCommitCommentPayload fixture = CommitsCatalogFixtures.createCommitCommentPayload();

        assertThat(GitHubCreateCommitCommentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateCommitStatusPayloadIsCopied() {
        final GitHubCreateCommitStatusPayload fixture = CommitsCatalogFixtures.createCommitStatusPayload();

        assertThat(GitHubCreateCommitStatusPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListCommitsFilterIsCopied() {
        final GitHubListCommitsFilter fixture = CommitsCatalogFixtures.listCommitsFilter();

        assertThat(GitHubListCommitsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSimpleCommitStatusIsCopied() {
        final GitHubSimpleCommitStatus fixture = CommitsCatalogFixtures.simpleCommitStatus();

        assertThat(GitHubSimpleCommitStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateCommitCommentPayloadIsCopied() {
        final GitHubUpdateCommitCommentPayload fixture = CommitsCatalogFixtures.updateCommitCommentPayload();

        assertThat(GitHubUpdateCommitCommentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
