package io.github.piotr_janczukowicz.github.api.interactions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubInteractionsApi {

    private final LazyValue<GitHubInteractionsOrgsApi> orgs;
    private final LazyValue<GitHubInteractionsReposApi> repos;
    private final LazyValue<GitHubInteractionsUserApi> user;

    public GitHubInteractionsApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.orgs = new LazyValue<>(() -> new GitHubInteractionsOrgsApi(caller));
        this.repos = new LazyValue<>(() -> new GitHubInteractionsReposApi(caller));
        this.user = new LazyValue<>(() -> new GitHubInteractionsUserApi(caller));
    }

    public GitHubInteractionsOrgsApi orgs() {
        return orgs.get();
    }

    public GitHubInteractionsReposApi repos() {
        return repos.get();
    }

    public GitHubInteractionsUserApi user() {
        return user.get();
    }
}
