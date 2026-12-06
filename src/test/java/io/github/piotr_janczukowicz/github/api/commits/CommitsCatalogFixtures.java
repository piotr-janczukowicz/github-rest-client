package io.github.piotr_janczukowicz.github.api.commits;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;

public final class CommitsCatalogFixtures {

    private CommitsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubBranchShort branchShort() {
        return GitHubBranchShortBuilder.builder()
                .name("name")
                .commit(branchShortCommit())
                .isProtected(true)
                .build();
    }

    public static GitHubBranchShortCommit branchShortCommit() {
        return GitHubBranchShortCommitBuilder.builder().sha("sha").url("url").build();
    }

    public static GitHubCombinedCommitStatus combinedCommitStatus() {
        return GitHubCombinedCommitStatusBuilder.builder()
                .state(GitHubCombinedCommitStatusState.FAILURE)
                .statuses(List.of(simpleCommitStatus()))
                .sha("sha")
                .totalCount(1)
                .repository(CommonCatalogFixtures.minimalRepository())
                .commitUrl("commit_url")
                .url("url")
                .build();
    }

    public static GitHubCommitComparison commitComparison() {
        return GitHubCommitComparisonBuilder.builder()
                .url("https://api.github.com/repos/octocat/Hello-World/compare/master...topic")
                .htmlUrl("https://github.com/octocat/Hello-World/compare/master...topic")
                .permalinkUrl(
                        "https://github.com/octocat/Hello-World/compare/octocat:bbcd538c8e72b8c175046e27cc8f907076331401...octocat:0328041d1152db8ae77652d1618a02e57f745f17")
                .diffUrl("https://github.com/octocat/Hello-World/compare/master...topic.diff")
                .patchUrl("https://github.com/octocat/Hello-World/compare/master...topic.patch")
                .baseCommit(CommonCatalogFixtures.commit())
                .mergeBaseCommit(CommonCatalogFixtures.commit())
                .status(GitHubCommitComparisonStatus.DIVERGED)
                .aheadBy(1)
                .behindBy(1)
                .totalCommits(1)
                .commits(List.of(CommonCatalogFixtures.commit()))
                .files(List.of(CommonCatalogFixtures.diffEntry()))
                .build();
    }

    public static GitHubCommitStatus commitStatus() {
        return GitHubCommitStatusBuilder.builder()
                .url("url")
                .avatarUrl("avatar_url")
                .id(3_000_000_000L)
                .nodeId("node_id")
                .state(GitHubCommitStatusState.ERROR)
                .description("description")
                .targetUrl("target_url")
                .context("context")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .creator(CommonCatalogFixtures.simpleUser())
                .build();
    }

    public static GitHubCreateCommitCommentPayload createCommitCommentPayload() {
        return GitHubCreateCommitCommentPayloadBuilder.builder()
                .body("body")
                .path("path")
                .position(1)
                .line(1)
                .build();
    }

    public static GitHubCreateCommitStatusPayload createCommitStatusPayload() {
        return GitHubCreateCommitStatusPayloadBuilder.builder()
                .state(GitHubCommitStatusState.ERROR)
                .targetUrl(OptionalNull.of("target_url"))
                .description(OptionalNull.of("description"))
                .context("context")
                .build();
    }

    public static GitHubListCommitsFilter listCommitsFilter() {
        return GitHubListCommitsFilterBuilder.builder()
                .sha("sha")
                .path("path")
                .author("author")
                .committer("committer")
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .until(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubSimpleCommitStatus simpleCommitStatus() {
        return GitHubSimpleCommitStatusBuilder.builder()
                .description("description")
                .id(3_000_000_000L)
                .nodeId("node_id")
                .state(GitHubCommitStatusState.ERROR)
                .context("context")
                .targetUrl("target_url")
                .required(true)
                .avatarUrl("avatar_url")
                .url("url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubUpdateCommitCommentPayload updateCommitCommentPayload() {
        return GitHubUpdateCommitCommentPayloadBuilder.builder().body("body").build();
    }
}
