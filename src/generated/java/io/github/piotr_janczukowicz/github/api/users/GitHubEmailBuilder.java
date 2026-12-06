package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEmailBuilder {

    private String email;
    private boolean primary;
    private boolean verified;
    private String visibility;

    private GitHubEmailBuilder() {}

    public static GitHubEmailBuilder builder() {
        return new GitHubEmailBuilder();
    }

    public static GitHubEmailBuilder builder(final GitHubEmail from) {
        return new GitHubEmailBuilder()
                .email(from.email())
                .primary(from.primary())
                .verified(from.verified())
                .visibility(from.visibility());
    }

    public GitHubEmailBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubEmailBuilder primary(final boolean primary) {
        this.primary = primary;
        return this;
    }

    public GitHubEmailBuilder verified(final boolean verified) {
        this.verified = verified;
        return this;
    }

    public GitHubEmailBuilder visibility(final String visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubEmail build() {
        return new GitHubEmail(email, primary, verified, visibility);
    }
}
