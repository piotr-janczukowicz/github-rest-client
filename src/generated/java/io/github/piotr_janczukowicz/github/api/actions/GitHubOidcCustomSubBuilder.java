package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubOidcCustomSubBuilder {

    private List<String> includeClaimKeys;
    private Boolean useImmutableSubject;

    private GitHubOidcCustomSubBuilder() {}

    public static GitHubOidcCustomSubBuilder builder() {
        return new GitHubOidcCustomSubBuilder();
    }

    public static GitHubOidcCustomSubBuilder builder(final GitHubOidcCustomSub from) {
        return new GitHubOidcCustomSubBuilder()
                .includeClaimKeys(from.includeClaimKeys())
                .useImmutableSubject(from.useImmutableSubject());
    }

    public GitHubOidcCustomSubBuilder includeClaimKeys(final List<String> includeClaimKeys) {
        this.includeClaimKeys = includeClaimKeys;
        return this;
    }

    public GitHubOidcCustomSubBuilder useImmutableSubject(final Boolean useImmutableSubject) {
        this.useImmutableSubject = useImmutableSubject;
        return this;
    }

    public GitHubOidcCustomSub build() {
        return new GitHubOidcCustomSub(includeClaimKeys, useImmutableSubject);
    }
}
