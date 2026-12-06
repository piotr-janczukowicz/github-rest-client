package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;

public final class GitDatabaseCatalogFixtures {

    private GitDatabaseCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubBlob blob() {
        return GitHubBlobBuilder.builder()
                .content("content")
                .encoding("encoding")
                .url("url")
                .sha("sha")
                .size(3_000_000_000L)
                .nodeId("node_id")
                .highlightedContent("highlighted_content")
                .build();
    }

    public static GitHubCreateBlobPayload createBlobPayload() {
        return GitHubCreateBlobPayloadBuilder.builder()
                .content("content")
                .encoding("encoding")
                .build();
    }

    public static GitHubCreateCommitAuthor createCommitAuthor() {
        return GitHubCreateCommitAuthorBuilder.builder()
                .name("name")
                .email("email")
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubCreateCommitCommitter createCommitCommitter() {
        return GitHubCreateCommitCommitterBuilder.builder()
                .name("name")
                .email("email")
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubCreateCommitPayload createCommitPayload() {
        return GitHubCreateCommitPayloadBuilder.builder()
                .message("message")
                .tree("tree")
                .parents(List.of("parent"))
                .author(createCommitAuthor())
                .committer(createCommitCommitter())
                .signature("signature")
                .build();
    }

    public static GitHubCreateRefPayload createRefPayload() {
        return GitHubCreateRefPayloadBuilder.builder().ref("ref").sha("sha").build();
    }

    public static GitHubCreateTagPayload createTagPayload() {
        return GitHubCreateTagPayloadBuilder.builder()
                .tag("tag")
                .message("message")
                .object("object")
                .type(GitHubCreateTagType.COMMIT)
                .tagger(createTagTagger())
                .build();
    }

    public static GitHubCreateTagTagger createTagTagger() {
        return GitHubCreateTagTaggerBuilder.builder()
                .name("name")
                .email("email")
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubCreateTreeEntry createTreeEntry() {
        return GitHubCreateTreeEntryBuilder.builder()
                .path("path")
                .mode(GitHubCreateTreeEntryMode.FILE)
                .type(GitHubCreateTreeEntryType.BLOB)
                .sha(OptionalNull.of("sha"))
                .content("content")
                .build();
    }

    public static GitHubCreateTreePayload createTreePayload() {
        return GitHubCreateTreePayloadBuilder.builder()
                .tree(List.of(createTreeEntry()))
                .baseTree("base_tree")
                .build();
    }

    public static GitHubGetTreeFilter getTreeFilter() {
        return GitHubGetTreeFilterBuilder.builder().recursive("recursive").build();
    }

    public static GitHubGitCommit gitCommit() {
        return GitHubGitCommitBuilder.builder()
                .sha("7638417db6d59f3c431d3e1f261cc637155684cd")
                .nodeId("node_id")
                .url("url")
                .author(gitCommitUser())
                .committer(gitCommitUser())
                .message("Fix #42")
                .tree(gitCommitTree())
                .parents(List.of(gitCommitParent()))
                .verification(gitCommitVerification())
                .htmlUrl("html_url")
                .build();
    }

    public static GitHubGitCommitParent gitCommitParent() {
        return GitHubGitCommitParentBuilder.builder()
                .sha("7638417db6d59f3c431d3e1f261cc637155684cd")
                .url("url")
                .htmlUrl("html_url")
                .build();
    }

    public static GitHubGitCommitTree gitCommitTree() {
        return GitHubGitCommitTreeBuilder.builder()
                .sha("7638417db6d59f3c431d3e1f261cc637155684cd")
                .url("url")
                .build();
    }

    public static GitHubGitCommitUser gitCommitUser() {
        return GitHubGitCommitUserBuilder.builder()
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .email("monalisa.octocat@example.com")
                .name("Monalisa Octocat")
                .build();
    }

    public static GitHubGitCommitVerification gitCommitVerification() {
        return GitHubGitCommitVerificationBuilder.builder()
                .verified(true)
                .reason("reason")
                .signature("signature")
                .payload("payload")
                .verifiedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubGitRef gitRef() {
        return GitHubGitRefBuilder.builder()
                .ref("ref")
                .nodeId("node_id")
                .url("url")
                .object(gitRefObject())
                .build();
    }

    public static GitHubGitRefObject gitRefObject() {
        return GitHubGitRefObjectBuilder.builder()
                .type("type")
                .sha("7638417db6d59f3c431d3e1f261cc637155684cd")
                .url("url")
                .build();
    }

    public static GitHubGitTag gitTag() {
        return GitHubGitTagBuilder.builder()
                .nodeId("MDM6VGFnOTQwYmQzMzYyNDhlZmFlMGY5ZWU1YmM3YjJkNWM5ODU4ODdiMTZhYw==")
                .tag("v0.0.1")
                .sha("940bd336248efae0f9ee5bc7b2d5c985887b16ac")
                .url("https://api.github.com/repositories/42/git/tags/940bd336248efae0f9ee5bc7b2d5c985887b16ac")
                .message("Initial public release")
                .tagger(gitTagTagger())
                .object(gitTagObject())
                .verification(CommonCatalogFixtures.verification())
                .build();
    }

    public static GitHubGitTagObject gitTagObject() {
        return GitHubGitTagObjectBuilder.builder()
                .sha("sha")
                .type("type")
                .url("url")
                .build();
    }

    public static GitHubGitTagTagger gitTagTagger() {
        return GitHubGitTagTaggerBuilder.builder()
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .email("email")
                .name("name")
                .build();
    }

    public static GitHubGitTree gitTree() {
        return GitHubGitTreeBuilder.builder()
                .sha("sha")
                .url("url")
                .truncated(true)
                .tree(List.of(gitTreeEntry()))
                .build();
    }

    public static GitHubGitTreeEntry gitTreeEntry() {
        return GitHubGitTreeEntryBuilder.builder()
                .path("test/file.rb")
                .mode("040000")
                .type("tree")
                .sha("23f6827669e43831def8a7ad935069c8bd418261")
                .size(3_000_000_000L)
                .url(
                        "https://api.github.com/repos/owner-482f3203ecf01f67e9deb18e/BBB_Private_Repo/git/blobs/23f6827669e43831def8a7ad935069c8bd418261")
                .build();
    }

    public static GitHubShortBlob shortBlob() {
        return GitHubShortBlobBuilder.builder().url("url").sha("sha").build();
    }

    public static GitHubUpdateRefPayload updateRefPayload() {
        return GitHubUpdateRefPayloadBuilder.builder().sha("sha").force(true).build();
    }
}
