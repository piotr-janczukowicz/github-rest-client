package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestMinimalRef;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubPullRequestStackPullRequest(
        long id,
        int number,
        String url,
        GitHubPullRequestMinimalRef head,
        GitHubPullRequestMinimalRef base,
        String nodeId,
        String title,
        GitHubPullRequestStackState state,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant mergedAt,
        boolean draft,
        String htmlUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser user) {
    public GitHubPullRequestStackPullRequest {
        requireNonNull(url, "url");
        requireNonNull(head, "head");
        requireNonNull(base, "base");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(title, "title");
        requireNonNull(state, "state");
        requireNonNull(htmlUrl, "htmlUrl");
    }
}
