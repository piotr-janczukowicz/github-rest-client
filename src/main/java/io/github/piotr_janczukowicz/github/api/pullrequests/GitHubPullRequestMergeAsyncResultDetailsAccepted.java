package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubPullRequestMergeAsyncResultDetailsAccepted(
        String message,
        String uuid,
        GitHubPullRequestMergeAsyncMethod mergeMethod,
        GitHubPullRequestMergeAsyncAction mergeAction,
        String expectedHeadSha,
        @Nullable Boolean bypassRules)
        implements GitHubPullRequestMergeAsyncResultDetails {
    public GitHubPullRequestMergeAsyncResultDetailsAccepted {
        requireNonNull(message, "message");
        requireNonNull(uuid, "uuid");
        requireNonNull(mergeMethod, "mergeMethod");
        requireNonNull(mergeAction, "mergeAction");
        requireNonNull(expectedHeadSha, "expectedHeadSha");
    }
}
