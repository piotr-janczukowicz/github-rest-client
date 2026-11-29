package io.github.piotr_janczukowicz.github.api.migrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubMigrationsApi {

    private final LazyValue<GitHubMigrationsOrgsApi> orgs;
    private final LazyValue<GitHubMigrationsSourceImportsApi> sourceImports;
    private final LazyValue<GitHubMigrationsUsersApi> users;

    public GitHubMigrationsApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.orgs = new LazyValue<>(() -> new GitHubMigrationsOrgsApi(caller));
        this.sourceImports = new LazyValue<>(() -> new GitHubMigrationsSourceImportsApi(caller));
        this.users = new LazyValue<>(() -> new GitHubMigrationsUsersApi(caller));
    }

    public GitHubMigrationsOrgsApi orgs() {
        return orgs.get();
    }

    public GitHubMigrationsSourceImportsApi sourceImports() {
        return sourceImports.get();
    }

    public GitHubMigrationsUsersApi users() {
        return users.get();
    }
}
