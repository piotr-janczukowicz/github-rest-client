package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubOidcCustomSubRepoBuilder {

    private boolean useDefault;
    private List<String> includeClaimKeys;
    private Boolean useImmutableSubject;
    private String subClaimPrefix;

    private GitHubOidcCustomSubRepoBuilder() {}

    public static GitHubOidcCustomSubRepoBuilder builder() {
        return new GitHubOidcCustomSubRepoBuilder();
    }

    public static GitHubOidcCustomSubRepoBuilder builder(final GitHubOidcCustomSubRepo from) {
        return new GitHubOidcCustomSubRepoBuilder()
                .useDefault(from.useDefault())
                .includeClaimKeys(from.includeClaimKeys())
                .useImmutableSubject(from.useImmutableSubject())
                .subClaimPrefix(from.subClaimPrefix());
    }

    public GitHubOidcCustomSubRepoBuilder useDefault(final boolean useDefault) {
        this.useDefault = useDefault;
        return this;
    }

    public GitHubOidcCustomSubRepoBuilder includeClaimKeys(final List<String> includeClaimKeys) {
        this.includeClaimKeys = includeClaimKeys;
        return this;
    }

    public GitHubOidcCustomSubRepoBuilder useImmutableSubject(final Boolean useImmutableSubject) {
        this.useImmutableSubject = useImmutableSubject;
        return this;
    }

    public GitHubOidcCustomSubRepoBuilder subClaimPrefix(final String subClaimPrefix) {
        this.subClaimPrefix = subClaimPrefix;
        return this;
    }

    public GitHubOidcCustomSubRepo build() {
        return new GitHubOidcCustomSubRepo(useDefault, includeClaimKeys, useImmutableSubject, subClaimPrefix);
    }
}
