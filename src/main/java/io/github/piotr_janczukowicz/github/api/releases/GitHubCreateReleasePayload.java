package io.github.piotr_janczukowicz.github.api.releases;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateReleasePayload(
        String tagName,
        @Nullable String targetCommitish,
        @Nullable String name,
        @Nullable String body,
        @Nullable Boolean draft,
        @Nullable Boolean prerelease,
        @Nullable String discussionCategoryName,
        @Nullable Boolean generateReleaseNotes,
        @Nullable GitHubReleaseMakeLatest makeLatest) {
    public GitHubCreateReleasePayload {
        requireNonNull(tagName, "tagName");
    }
}
