package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGpgKeyEmailBuilder {

    private String email;
    private Boolean verified;

    private GitHubGpgKeyEmailBuilder() {}

    public static GitHubGpgKeyEmailBuilder builder() {
        return new GitHubGpgKeyEmailBuilder();
    }

    public static GitHubGpgKeyEmailBuilder builder(final GitHubGpgKeyEmail from) {
        return new GitHubGpgKeyEmailBuilder()
                .email(from.email())
                .verified(from.verified());
    }

    public GitHubGpgKeyEmailBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubGpgKeyEmailBuilder verified(final Boolean verified) {
        this.verified = verified;
        return this;
    }

    public GitHubGpgKeyEmail build() {
        return new GitHubGpgKeyEmail(email, verified);
    }
}
