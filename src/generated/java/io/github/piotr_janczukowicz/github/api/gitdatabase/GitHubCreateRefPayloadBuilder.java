package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateRefPayloadBuilder {

    private String ref;
    private String sha;

    private GitHubCreateRefPayloadBuilder() {}

    public static GitHubCreateRefPayloadBuilder builder() {
        return new GitHubCreateRefPayloadBuilder();
    }

    public static GitHubCreateRefPayloadBuilder builder(final GitHubCreateRefPayload from) {
        return new GitHubCreateRefPayloadBuilder()
                .ref(from.ref())
                .sha(from.sha());
    }

    public GitHubCreateRefPayloadBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubCreateRefPayloadBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubCreateRefPayload build() {
        return new GitHubCreateRefPayload(ref, sha);
    }
}
