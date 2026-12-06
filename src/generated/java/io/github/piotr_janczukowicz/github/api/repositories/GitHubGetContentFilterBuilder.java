package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetContentFilterBuilder {

    private String ref;

    private GitHubGetContentFilterBuilder() {}

    public static GitHubGetContentFilterBuilder builder() {
        return new GitHubGetContentFilterBuilder();
    }

    public static GitHubGetContentFilterBuilder builder(final GitHubGetContentFilter from) {
        return new GitHubGetContentFilterBuilder()
                .ref(from.ref());
    }

    public GitHubGetContentFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubGetContentFilter build() {
        return new GitHubGetContentFilter(ref);
    }
}
