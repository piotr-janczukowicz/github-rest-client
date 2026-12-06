package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUserContextBuilder {

    private List<GitHubUserContextItem> contexts;

    private GitHubUserContextBuilder() {}

    public static GitHubUserContextBuilder builder() {
        return new GitHubUserContextBuilder();
    }

    public static GitHubUserContextBuilder builder(final GitHubUserContext from) {
        return new GitHubUserContextBuilder()
                .contexts(from.contexts());
    }

    public GitHubUserContextBuilder contexts(final List<GitHubUserContextItem> contexts) {
        this.contexts = contexts;
        return this;
    }

    public GitHubUserContext build() {
        return new GitHubUserContext(contexts);
    }
}
