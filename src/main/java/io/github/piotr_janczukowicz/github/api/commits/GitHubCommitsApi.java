package io.github.piotr_janczukowicz.github.api.commits;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubCommitsApi {

    private final LazyValue<GitHubCommitApi> commit;
    private final LazyValue<GitHubCommitsCommentsApi> comments;
    private final LazyValue<GitHubCommitsStatusesApi> statuses;

    public GitHubCommitsApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.commit = new LazyValue<>(() -> new GitHubCommitApi(caller));
        this.comments = new LazyValue<>(() -> new GitHubCommitsCommentsApi(caller));
        this.statuses = new LazyValue<>(() -> new GitHubCommitsStatusesApi(caller));
    }

    public GitHubCommitApi commit() {
        return commit.get();
    }

    public GitHubCommitsCommentsApi comments() {
        return comments.get();
    }

    public GitHubCommitsStatusesApi statuses() {
        return statuses.get();
    }
}
