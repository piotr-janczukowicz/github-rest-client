package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteBudgetBuilder {

    private String message;
    private String id;

    private GitHubDeleteBudgetBuilder() {}

    public static GitHubDeleteBudgetBuilder builder() {
        return new GitHubDeleteBudgetBuilder();
    }

    public static GitHubDeleteBudgetBuilder builder(final GitHubDeleteBudget from) {
        return new GitHubDeleteBudgetBuilder()
                .message(from.message())
                .id(from.id());
    }

    public GitHubDeleteBudgetBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubDeleteBudgetBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubDeleteBudget build() {
        return new GitHubDeleteBudget(message, id);
    }
}
