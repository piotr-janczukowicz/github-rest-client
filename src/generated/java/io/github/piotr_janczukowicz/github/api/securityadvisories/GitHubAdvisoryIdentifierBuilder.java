package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAdvisoryIdentifierBuilder {

    private GitHubAdvisoryIdentifierType type;
    private String value;

    private GitHubAdvisoryIdentifierBuilder() {}

    public static GitHubAdvisoryIdentifierBuilder builder() {
        return new GitHubAdvisoryIdentifierBuilder();
    }

    public static GitHubAdvisoryIdentifierBuilder builder(final GitHubAdvisoryIdentifier from) {
        return new GitHubAdvisoryIdentifierBuilder()
                .type(from.type())
                .value(from.value());
    }

    public GitHubAdvisoryIdentifierBuilder type(final GitHubAdvisoryIdentifierType type) {
        this.type = type;
        return this;
    }

    public GitHubAdvisoryIdentifierBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubAdvisoryIdentifier build() {
        return new GitHubAdvisoryIdentifier(type, value);
    }
}
