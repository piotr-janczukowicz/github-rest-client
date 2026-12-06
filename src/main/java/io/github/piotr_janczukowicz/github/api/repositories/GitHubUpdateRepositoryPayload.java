package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.github.api.common.GitHubMergeCommitMessage;
import io.github.piotr_janczukowicz.github.api.common.GitHubMergeCommitTitle;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestCreationPolicy;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.github.api.common.GitHubSquashMergeCommitMessage;
import io.github.piotr_janczukowicz.github.api.common.GitHubSquashMergeCommitTitle;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubUpdateRepositoryPayload(
        @Nullable String name,
        @Nullable String description,
        @Nullable String homepage,
        @JsonProperty("private") @Nullable Boolean isPrivate,
        @Nullable GitHubRepositoryVisibility visibility,
        @Nullable OptionalNull<GitHubUpdateRepositorySecurityAndAnalysis> securityAndAnalysis,
        @Nullable Boolean hasIssues,
        @Nullable Boolean hasProjects,
        @Nullable Boolean hasWiki,
        @Nullable Boolean hasPullRequests,
        @Nullable GitHubPullRequestCreationPolicy pullRequestCreationPolicy,
        @Nullable Boolean isTemplate,
        @Nullable String defaultBranch,
        @Nullable Boolean allowSquashMerge,
        @Nullable Boolean allowMergeCommit,
        @Nullable Boolean allowRebaseMerge,
        @Nullable Boolean allowAutoMerge,
        @Nullable Boolean deleteBranchOnMerge,
        @Nullable Boolean allowUpdateBranch,
        @Deprecated @Nullable Boolean useSquashPrTitleAsDefault,
        @Nullable GitHubSquashMergeCommitTitle squashMergeCommitTitle,
        @Nullable GitHubSquashMergeCommitMessage squashMergeCommitMessage,
        @Nullable GitHubMergeCommitTitle mergeCommitTitle,
        @Nullable GitHubMergeCommitMessage mergeCommitMessage,
        @Nullable Boolean archived,
        @Nullable Boolean allowForking,
        @Nullable Boolean webCommitSignoffRequired) {}
