package io.github.piotr_janczukowicz.github.api.commits;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CommitsCatalogFixturesTest {

    @Test
    void branchShort_shouldEqualItsBuilderCopy() {
        final GitHubBranchShort fixture = CommitsCatalogFixtures.branchShort();

        assertThat(GitHubBranchShortBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void branchShortCommit_shouldEqualItsBuilderCopy() {
        final GitHubBranchShortCommit fixture = CommitsCatalogFixtures.branchShortCommit();

        assertThat(GitHubBranchShortCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void combinedCommitStatus_shouldEqualItsBuilderCopy() {
        final GitHubCombinedCommitStatus fixture = CommitsCatalogFixtures.combinedCommitStatus();

        assertThat(GitHubCombinedCommitStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void commitComparison_shouldEqualItsBuilderCopy() {
        final GitHubCommitComparison fixture = CommitsCatalogFixtures.commitComparison();

        assertThat(GitHubCommitComparisonBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void commitStatus_shouldEqualItsBuilderCopy() {
        final GitHubCommitStatus fixture = CommitsCatalogFixtures.commitStatus();

        assertThat(GitHubCommitStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createCommitCommentPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateCommitCommentPayload fixture = CommitsCatalogFixtures.createCommitCommentPayload();

        assertThat(GitHubCreateCommitCommentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createCommitStatusPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateCommitStatusPayload fixture = CommitsCatalogFixtures.createCommitStatusPayload();

        assertThat(GitHubCreateCommitStatusPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listCommitsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListCommitsFilter fixture = CommitsCatalogFixtures.listCommitsFilter();

        assertThat(GitHubListCommitsFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void simpleCommitStatus_shouldEqualItsBuilderCopy() {
        final GitHubSimpleCommitStatus fixture = CommitsCatalogFixtures.simpleCommitStatus();

        assertThat(GitHubSimpleCommitStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateCommitCommentPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateCommitCommentPayload fixture = CommitsCatalogFixtures.updateCommitCommentPayload();

        assertThat(GitHubUpdateCommitCommentPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
