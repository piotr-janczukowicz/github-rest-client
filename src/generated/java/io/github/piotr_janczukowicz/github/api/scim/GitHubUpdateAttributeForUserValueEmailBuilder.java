package io.github.piotr_janczukowicz.github.api.scim;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateAttributeForUserValueEmailBuilder {

    private String value;
    private Boolean primary;

    private GitHubUpdateAttributeForUserValueEmailBuilder() {}

    public static GitHubUpdateAttributeForUserValueEmailBuilder builder() {
        return new GitHubUpdateAttributeForUserValueEmailBuilder();
    }

    public static GitHubUpdateAttributeForUserValueEmailBuilder builder(final GitHubUpdateAttributeForUserValueEmail from) {
        return new GitHubUpdateAttributeForUserValueEmailBuilder()
                .value(from.value())
                .primary(from.primary());
    }

    public GitHubUpdateAttributeForUserValueEmailBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubUpdateAttributeForUserValueEmailBuilder primary(final Boolean primary) {
        this.primary = primary;
        return this;
    }

    public GitHubUpdateAttributeForUserValueEmail build() {
        return new GitHubUpdateAttributeForUserValueEmail(value, primary);
    }
}
