package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateRefPayloadBuilder {

    private String sha;
    private Boolean force;

    private GitHubUpdateRefPayloadBuilder() {}

    public static GitHubUpdateRefPayloadBuilder builder() {
        return new GitHubUpdateRefPayloadBuilder();
    }

    public static GitHubUpdateRefPayloadBuilder builder(final GitHubUpdateRefPayload from) {
        return new GitHubUpdateRefPayloadBuilder()
                .sha(from.sha())
                .force(from.force());
    }

    public GitHubUpdateRefPayloadBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubUpdateRefPayloadBuilder force(final Boolean force) {
        this.force = force;
        return this;
    }

    public GitHubUpdateRefPayload build() {
        return new GitHubUpdateRefPayload(sha, force);
    }
}
