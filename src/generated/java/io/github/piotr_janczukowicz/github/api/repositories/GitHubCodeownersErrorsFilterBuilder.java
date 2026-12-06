package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeownersErrorsFilterBuilder {

    private String ref;

    private GitHubCodeownersErrorsFilterBuilder() {}

    public static GitHubCodeownersErrorsFilterBuilder builder() {
        return new GitHubCodeownersErrorsFilterBuilder();
    }

    public static GitHubCodeownersErrorsFilterBuilder builder(final GitHubCodeownersErrorsFilter from) {
        return new GitHubCodeownersErrorsFilterBuilder()
                .ref(from.ref());
    }

    public GitHubCodeownersErrorsFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubCodeownersErrorsFilter build() {
        return new GitHubCodeownersErrorsFilter(ref);
    }
}
