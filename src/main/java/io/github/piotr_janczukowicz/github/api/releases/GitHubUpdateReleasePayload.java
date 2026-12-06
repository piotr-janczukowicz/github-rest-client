package io.github.piotr_janczukowicz.github.api.releases;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubUpdateReleasePayload(
        @Nullable String tagName,
        @Nullable String targetCommitish,
        @Nullable String name,
        @Nullable String body,
        @Nullable Boolean draft,
        @Nullable Boolean prerelease,
        @Nullable GitHubReleaseMakeLatest makeLatest,
        @Nullable String discussionCategoryName) {}
