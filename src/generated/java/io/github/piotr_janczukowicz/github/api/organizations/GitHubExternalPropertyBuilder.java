package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubExternalPropertyBuilder {

    private String propertyName;

    private GitHubExternalPropertyBuilder() {}

    public static GitHubExternalPropertyBuilder builder() {
        return new GitHubExternalPropertyBuilder();
    }

    public static GitHubExternalPropertyBuilder builder(final GitHubExternalProperty from) {
        return new GitHubExternalPropertyBuilder()
                .propertyName(from.propertyName());
    }

    public GitHubExternalPropertyBuilder propertyName(final String propertyName) {
        this.propertyName = propertyName;
        return this;
    }

    public GitHubExternalProperty build() {
        return new GitHubExternalProperty(propertyName);
    }
}
