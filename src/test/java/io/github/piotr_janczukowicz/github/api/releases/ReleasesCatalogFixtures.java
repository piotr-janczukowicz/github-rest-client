package io.github.piotr_janczukowicz.github.api.releases;

public final class ReleasesCatalogFixtures {

    private ReleasesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubCreateReleasePayload createReleasePayload() {
        return GitHubCreateReleasePayloadBuilder.builder()
                .tagName("tag_name")
                .targetCommitish("target_commitish")
                .name("name")
                .body("body")
                .draft(true)
                .prerelease(true)
                .discussionCategoryName("discussion_category_name")
                .generateReleaseNotes(true)
                .makeLatest(GitHubReleaseMakeLatest.TRUE)
                .build();
    }

    public static GitHubGenerateReleaseNotesPayload generateReleaseNotesPayload() {
        return GitHubGenerateReleaseNotesPayloadBuilder.builder()
                .tagName("tag_name")
                .targetCommitish("target_commitish")
                .previousTagName("previous_tag_name")
                .configurationFilePath("configuration_file_path")
                .build();
    }

    public static GitHubReleaseNotesContent releaseNotesContent() {
        return GitHubReleaseNotesContentBuilder.builder()
                .name("Release v1.0.0 is now available!")
                .body("body")
                .build();
    }

    public static GitHubUpdateReleaseAssetPayload updateReleaseAssetPayload() {
        return GitHubUpdateReleaseAssetPayloadBuilder.builder()
                .name("name")
                .label("label")
                .state("\"uploaded\"")
                .build();
    }

    public static GitHubUpdateReleasePayload updateReleasePayload() {
        return GitHubUpdateReleasePayloadBuilder.builder()
                .tagName("tag_name")
                .targetCommitish("target_commitish")
                .name("name")
                .body("body")
                .draft(true)
                .prerelease(true)
                .makeLatest(GitHubReleaseMakeLatest.TRUE)
                .discussionCategoryName("discussion_category_name")
                .build();
    }

    public static GitHubUploadReleaseAssetFilter uploadReleaseAssetFilter() {
        return GitHubUploadReleaseAssetFilterBuilder.builder()
                .name("name")
                .label("label")
                .build();
    }
}
