package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserEmailBuilder {

    private String value;
    private String type;
    private boolean primary;

    private GitHubUserEmailBuilder() {}

    public static GitHubUserEmailBuilder builder() {
        return new GitHubUserEmailBuilder();
    }

    public static GitHubUserEmailBuilder builder(final GitHubUserEmail from) {
        return new GitHubUserEmailBuilder()
                .value(from.value())
                .type(from.type())
                .primary(from.primary());
    }

    public GitHubUserEmailBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubUserEmailBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubUserEmailBuilder primary(final boolean primary) {
        this.primary = primary;
        return this;
    }

    public GitHubUserEmail build() {
        return new GitHubUserEmail(value, type, primary);
    }
}
