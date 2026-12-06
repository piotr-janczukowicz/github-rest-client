package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAttestationDigestItemBuilder {

    private Long repositoryId;
    private String bundleUrl;

    private GitHubAttestationDigestItemBuilder() {}

    public static GitHubAttestationDigestItemBuilder builder() {
        return new GitHubAttestationDigestItemBuilder();
    }

    public static GitHubAttestationDigestItemBuilder builder(final GitHubAttestationDigestItem from) {
        return new GitHubAttestationDigestItemBuilder()
                .repositoryId(from.repositoryId())
                .bundleUrl(from.bundleUrl());
    }

    public GitHubAttestationDigestItemBuilder repositoryId(final Long repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubAttestationDigestItemBuilder bundleUrl(final String bundleUrl) {
        this.bundleUrl = bundleUrl;
        return this;
    }

    public GitHubAttestationDigestItem build() {
        return new GitHubAttestationDigestItem(repositoryId, bundleUrl);
    }
}
