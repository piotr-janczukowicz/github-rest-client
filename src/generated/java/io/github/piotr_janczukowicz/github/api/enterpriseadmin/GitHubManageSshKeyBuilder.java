package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageSshKeyBuilder {

    private String key;
    private String fingerprint;

    private GitHubManageSshKeyBuilder() {}

    public static GitHubManageSshKeyBuilder builder() {
        return new GitHubManageSshKeyBuilder();
    }

    public static GitHubManageSshKeyBuilder builder(final GitHubManageSshKey from) {
        return new GitHubManageSshKeyBuilder()
                .key(from.key())
                .fingerprint(from.fingerprint());
    }

    public GitHubManageSshKeyBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubManageSshKeyBuilder fingerprint(final String fingerprint) {
        this.fingerprint = fingerprint;
        return this;
    }

    public GitHubManageSshKey build() {
        return new GitHubManageSshKey(key, fingerprint);
    }
}
