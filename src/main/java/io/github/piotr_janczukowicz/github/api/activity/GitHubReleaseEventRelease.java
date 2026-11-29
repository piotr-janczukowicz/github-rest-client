package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubReactionRollup;
import io.github.piotr_janczukowicz.github.api.common.GitHubReleaseAsset;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubReleaseEventRelease(
        String url,
        String htmlUrl,
        String assetsUrl,
        String uploadUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String tarballUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String zipballUrl,
        long id,
        String nodeId,
        String tagName,
        String targetCommitish,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String name,
        @Nullable String body,
        boolean draft,
        boolean prerelease,
        @Nullable Boolean immutable,
        Instant createdAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant publishedAt,
        @Nullable Instant updatedAt,
        GitHubSimpleUser author,
        List<GitHubReleaseAsset> assets,
        @Nullable String bodyHtml,
        @Nullable String bodyText,
        @Nullable Integer mentionsCount,
        @Nullable String discussionUrl,
        @Nullable GitHubReactionRollup reactions,
        @Nullable Boolean isShortDescriptionHtmlTruncated,
        @Nullable String shortDescriptionHtml) {
    public GitHubReleaseEventRelease {
        requireNonNull(url, "url");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(assetsUrl, "assetsUrl");
        requireNonNull(uploadUrl, "uploadUrl");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(tagName, "tagName");
        requireNonNull(targetCommitish, "targetCommitish");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(author, "author");
        requireNonNull(assets, "assets");
    }
}
