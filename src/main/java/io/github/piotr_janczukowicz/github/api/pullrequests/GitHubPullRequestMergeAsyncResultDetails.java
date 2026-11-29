package io.github.piotr_janczukowicz.github.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonSubTypes({
    @JsonSubTypes.Type(GitHubPullRequestMergeAsyncResultDetailsAccepted.class),
    @JsonSubTypes.Type(GitHubPullRequestMergeAsyncResultDetailsMessage.class),
    @JsonSubTypes.Type(GitHubPullRequestMergeAsyncResultDetailsMerged.class)
})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitHubPullRequestMergeAsyncResultDetailsMessage.class)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public sealed interface GitHubPullRequestMergeAsyncResultDetails
        permits GitHubPullRequestMergeAsyncResultDetailsAccepted,
                GitHubPullRequestMergeAsyncResultDetailsMessage,
                GitHubPullRequestMergeAsyncResultDetailsMerged {}
