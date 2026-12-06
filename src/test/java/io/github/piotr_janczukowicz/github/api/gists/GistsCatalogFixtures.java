package io.github.piotr_janczukowicz.github.api.gists;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.Map;

public final class GistsCatalogFixtures {

    private GistsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubCreateCommentPayload createCommentPayload() {
        return GitHubCreateCommentPayloadBuilder.builder()
                .body("Body of the attachment")
                .build();
    }

    public static GitHubCreateGistFile createGistFile() {
        return GitHubCreateGistFileBuilder.builder().content("content").build();
    }

    public static GitHubCreateGistPayload createGistPayload() {
        return GitHubCreateGistPayloadBuilder.builder()
                .description("Example Ruby script")
                .files(Map.of("key", createGistFile()))
                .isPublic(GitHubCreateGistPublic.of(true))
                .build();
    }

    public static GitHubGistComment gistComment() {
        return GitHubGistCommentBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDExOkdpc3RDb21tZW50MQ==")
                .url("https://api.github.com/gists/a6db0bec360bb87e9418/comments/1")
                .body("Body of the attachment")
                .user(CommonCatalogFixtures.simpleUser())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .authorAssociation(GitHubAuthorAssociation.COLLABORATOR)
                .build();
    }

    public static GitHubGistCommit gistCommit() {
        return GitHubGistCommitBuilder.builder()
                .url("https://api.github.com/gists/aa5a315d61ae9438b18d/57a7f021a713b1c5a6a199b54cc514735d2d462f")
                .version("57a7f021a713b1c5a6a199b54cc514735d2d462f")
                .user(CommonCatalogFixtures.simpleUser())
                .changeStatus(gistCommitChangeStatus())
                .committedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubGistCommitChangeStatus gistCommitChangeStatus() {
        return GitHubGistCommitChangeStatusBuilder.builder()
                .total(1)
                .additions(1)
                .deletions(1)
                .build();
    }

    public static GitHubGistSimple gistSimple() {
        return GitHubGistSimpleBuilder.builder()
                .forkOf(gistSimpleForkOf())
                .url("url")
                .forksUrl("forks_url")
                .commitsUrl("commits_url")
                .id("id")
                .nodeId("node_id")
                .gitPullUrl("git_pull_url")
                .gitPushUrl("git_push_url")
                .htmlUrl("html_url")
                .files(Map.of("key", gistSimpleFile()))
                .isPublic(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("description")
                .comments(1)
                .commentsEnabled(true)
                .user("user")
                .commentsUrl("comments_url")
                .owner(CommonCatalogFixtures.simpleUser())
                .truncated(true)
                .build();
    }

    public static GitHubGistSimpleFile gistSimpleFile() {
        return GitHubGistSimpleFileBuilder.builder()
                .filename("filename")
                .type("type")
                .language("language")
                .rawUrl("raw_url")
                .size(3_000_000_000L)
                .truncated(true)
                .content("content")
                .encoding("encoding")
                .build();
    }

    public static GitHubGistSimpleForkOf gistSimpleForkOf() {
        return GitHubGistSimpleForkOfBuilder.builder()
                .url("url")
                .forksUrl("forks_url")
                .commitsUrl("commits_url")
                .id("id")
                .nodeId("node_id")
                .gitPullUrl("git_pull_url")
                .gitPushUrl("git_push_url")
                .htmlUrl("html_url")
                .files(Map.of("key", gistSimpleForkOfFile()))
                .isPublic(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("description")
                .comments(1)
                .commentsEnabled(true)
                .user(CommonCatalogFixtures.simpleUser())
                .commentsUrl("comments_url")
                .owner(CommonCatalogFixtures.simpleUser())
                .truncated(true)
                .build();
    }

    public static GitHubGistSimpleForkOfFile gistSimpleForkOfFile() {
        return GitHubGistSimpleForkOfFileBuilder.builder()
                .filename("filename")
                .type("type")
                .language("language")
                .rawUrl("raw_url")
                .size(3_000_000_000L)
                .build();
    }

    public static GitHubListGistsFilter listGistsFilter() {
        return GitHubListGistsFilterBuilder.builder()
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubListGistsForUserFilter listGistsForUserFilter() {
        return GitHubListGistsForUserFilterBuilder.builder()
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubListPublicGistsFilter listPublicGistsFilter() {
        return GitHubListPublicGistsFilterBuilder.builder()
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubListStarredFilter listStarredFilter() {
        return GitHubListStarredFilterBuilder.builder()
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubUpdateCommentPayload updateCommentPayload() {
        return GitHubUpdateCommentPayloadBuilder.builder()
                .body("Body of the attachment")
                .build();
    }

    public static GitHubUpdateGistFile updateGistFile() {
        return GitHubUpdateGistFileBuilder.builder()
                .content("content")
                .filename(OptionalNull.of("filename"))
                .build();
    }

    public static GitHubUpdateGistPayload updateGistPayload() {
        return GitHubUpdateGistPayloadBuilder.builder()
                .description("Example Ruby script")
                .files(Map.of("key", updateGistFile()))
                .build();
    }
}
