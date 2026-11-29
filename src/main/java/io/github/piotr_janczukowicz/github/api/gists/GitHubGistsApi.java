package io.github.piotr_janczukowicz.github.api.gists;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubGistsApi {

    private final LazyValue<GitHubGistApi> gist;
    private final LazyValue<GitHubGistsCommentsApi> comments;

    public GitHubGistsApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.gist = new LazyValue<>(() -> new GitHubGistApi(caller));
        this.comments = new LazyValue<>(() -> new GitHubGistsCommentsApi(caller));
    }

    public GitHubGistApi gist() {
        return gist.get();
    }

    public GitHubGistsCommentsApi comments() {
        return comments.get();
    }
}
