package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.github.api.common.GitHubMergeCommitMessage;
import io.github.piotr_janczukowicz.github.api.common.GitHubMergeCommitTitle;
import io.github.piotr_janczukowicz.github.api.common.GitHubSquashMergeCommitMessage;
import io.github.piotr_janczukowicz.github.api.common.GitHubSquashMergeCommitTitle;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCreateRepositoryForAuthenticatedUserPayload(
        String name,
        @Nullable String description,
        @Nullable String homepage,
        @JsonProperty("private") @Nullable Boolean isPrivate,
        @Nullable Boolean hasIssues,
        @Nullable Boolean hasProjects,
        @Nullable Boolean hasWiki,
        @Nullable Boolean hasDiscussions,
        @Nullable Long teamId,
        @Nullable Boolean autoInit,
        @Nullable String gitignoreTemplate,
        @Nullable String licenseTemplate,
        @Nullable Boolean allowSquashMerge,
        @Nullable Boolean allowMergeCommit,
        @Nullable Boolean allowRebaseMerge,
        @Nullable Boolean allowAutoMerge,
        @Nullable Boolean deleteBranchOnMerge,
        @Nullable GitHubSquashMergeCommitTitle squashMergeCommitTitle,
        @Nullable GitHubSquashMergeCommitMessage squashMergeCommitMessage,
        @Nullable GitHubMergeCommitTitle mergeCommitTitle,
        @Nullable GitHubMergeCommitMessage mergeCommitMessage,
        @Nullable Boolean hasDownloads,
        @Nullable Boolean isTemplate,
        @Nullable GitHubCreateRepositoryForAuthenticatedUserHashAlgorithm hashAlgorithm) {
    public GitHubCreateRepositoryForAuthenticatedUserPayload {
        requireNonNull(name, "name");
        if (squashMergeCommitMessage != null && squashMergeCommitTitle == null) {
            throw new IllegalArgumentException(
                    "squashMergeCommitTitle is required when squashMergeCommitMessage is given");
        }
        if (mergeCommitMessage != null && mergeCommitTitle == null) {
            throw new IllegalArgumentException("mergeCommitTitle is required when mergeCommitMessage is given");
        }
    }
}
