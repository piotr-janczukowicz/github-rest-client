package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteActionsCacheByKeyFilterBuilder {

    private String key;
    private String ref;

    private GitHubDeleteActionsCacheByKeyFilterBuilder() {}

    public static GitHubDeleteActionsCacheByKeyFilterBuilder builder() {
        return new GitHubDeleteActionsCacheByKeyFilterBuilder();
    }

    public static GitHubDeleteActionsCacheByKeyFilterBuilder builder(final GitHubDeleteActionsCacheByKeyFilter from) {
        return new GitHubDeleteActionsCacheByKeyFilterBuilder()
                .key(from.key())
                .ref(from.ref());
    }

    public GitHubDeleteActionsCacheByKeyFilterBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubDeleteActionsCacheByKeyFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubDeleteActionsCacheByKeyFilter build() {
        return new GitHubDeleteActionsCacheByKeyFilter(key, ref);
    }
}
