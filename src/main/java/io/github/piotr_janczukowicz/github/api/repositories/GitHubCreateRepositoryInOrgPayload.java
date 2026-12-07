package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.github.api.common.GitHubMergeCommitMessage;
import io.github.piotr_janczukowicz.github.api.common.GitHubMergeCommitTitle;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.github.api.common.GitHubSquashMergeCommitMessage;
import io.github.piotr_janczukowicz.github.api.common.GitHubSquashMergeCommitTitle;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCreateRepositoryInOrgPayload(
        String name,
        @Nullable String description,
        @Nullable String homepage,
        @JsonProperty("private") @Nullable Boolean isPrivate,
        @Nullable GitHubRepositoryVisibility visibility,
        @Nullable Boolean hasIssues,
        @Nullable Boolean hasProjects,
        @Nullable Boolean hasWiki,
        @Nullable Boolean hasDownloads,
        @Nullable Boolean isTemplate,
        @Nullable Long teamId,
        @Nullable Boolean autoInit,
        @Nullable String gitignoreTemplate,
        @Nullable String licenseTemplate,
        @Nullable Boolean allowSquashMerge,
        @Nullable Boolean allowMergeCommit,
        @Nullable Boolean allowRebaseMerge,
        @Nullable Boolean allowAutoMerge,
        @Nullable Boolean deleteBranchOnMerge,
        @Deprecated @Nullable Boolean useSquashPrTitleAsDefault,
        @Nullable GitHubSquashMergeCommitTitle squashMergeCommitTitle,
        @Nullable GitHubSquashMergeCommitMessage squashMergeCommitMessage,
        @Nullable GitHubMergeCommitTitle mergeCommitTitle,
        @Nullable GitHubMergeCommitMessage mergeCommitMessage,
        @Nullable GitHubCreateRepositoryInOrgHashAlgorithm hashAlgorithm,
        @Nullable Map<String, Object> customProperties) {
    public GitHubCreateRepositoryInOrgPayload {
        requireNonNull(name, "name");
        customProperties = MapUtils.deepCopy(customProperties);
        if (squashMergeCommitMessage != null && squashMergeCommitTitle == null) {
            throw new IllegalArgumentException(
                    "squashMergeCommitTitle is required when squashMergeCommitMessage is given");
        }
        if (mergeCommitMessage != null && mergeCommitTitle == null) {
            throw new IllegalArgumentException("mergeCommitTitle is required when mergeCommitMessage is given");
        }
    }
}
