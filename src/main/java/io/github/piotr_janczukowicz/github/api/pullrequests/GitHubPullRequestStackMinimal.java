package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubPullRequestStackMinimal(
        long id,
        int number,
        String nodeId,
        String url,
        GitHubPullRequestStackRefBase base,
        boolean open,
        Instant createdAt,
        List<GitHubPullRequestStackMinimalPullRequest> pullRequests) {
    public GitHubPullRequestStackMinimal {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(url, "url");
        requireNonNull(base, "base");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(pullRequests, "pullRequests");
    }
}
