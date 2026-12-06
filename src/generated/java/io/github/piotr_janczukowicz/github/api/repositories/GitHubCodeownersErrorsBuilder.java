package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCodeownersErrorsBuilder {

    private List<GitHubCodeownersError> errors;

    private GitHubCodeownersErrorsBuilder() {}

    public static GitHubCodeownersErrorsBuilder builder() {
        return new GitHubCodeownersErrorsBuilder();
    }

    public static GitHubCodeownersErrorsBuilder builder(final GitHubCodeownersErrors from) {
        return new GitHubCodeownersErrorsBuilder()
                .errors(from.errors());
    }

    public GitHubCodeownersErrorsBuilder errors(final List<GitHubCodeownersError> errors) {
        this.errors = errors;
        return this;
    }

    public GitHubCodeownersErrors build() {
        return new GitHubCodeownersErrors(errors);
    }
}
