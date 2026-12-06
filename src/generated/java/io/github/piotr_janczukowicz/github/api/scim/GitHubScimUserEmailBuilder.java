package io.github.piotr_janczukowicz.github.api.scim;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubScimUserEmailBuilder {

    private String value;
    private Boolean primary;
    private String type;

    private GitHubScimUserEmailBuilder() {}

    public static GitHubScimUserEmailBuilder builder() {
        return new GitHubScimUserEmailBuilder();
    }

    public static GitHubScimUserEmailBuilder builder(final GitHubScimUserEmail from) {
        return new GitHubScimUserEmailBuilder()
                .value(from.value())
                .primary(from.primary())
                .type(from.type());
    }

    public GitHubScimUserEmailBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubScimUserEmailBuilder primary(final Boolean primary) {
        this.primary = primary;
        return this;
    }

    public GitHubScimUserEmailBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubScimUserEmail build() {
        return new GitHubScimUserEmail(value, primary, type);
    }
}
