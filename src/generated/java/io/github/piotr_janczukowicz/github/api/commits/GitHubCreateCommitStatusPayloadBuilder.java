package io.github.piotr_janczukowicz.github.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubCreateCommitStatusPayloadBuilder {

    private GitHubCommitStatusState state;
    private OptionalNull<String> targetUrl;
    private OptionalNull<String> description;
    private String context;

    private GitHubCreateCommitStatusPayloadBuilder() {}

    public static GitHubCreateCommitStatusPayloadBuilder builder() {
        return new GitHubCreateCommitStatusPayloadBuilder();
    }

    public static GitHubCreateCommitStatusPayloadBuilder builder(final GitHubCreateCommitStatusPayload from) {
        return new GitHubCreateCommitStatusPayloadBuilder()
                .state(from.state())
                .targetUrl(from.targetUrl())
                .description(from.description())
                .context(from.context());
    }

    public GitHubCreateCommitStatusPayloadBuilder state(final GitHubCommitStatusState state) {
        this.state = state;
        return this;
    }

    public GitHubCreateCommitStatusPayloadBuilder targetUrl(final OptionalNull<String> targetUrl) {
        this.targetUrl = targetUrl;
        return this;
    }

    public GitHubCreateCommitStatusPayloadBuilder description(final OptionalNull<String> description) {
        this.description = description;
        return this;
    }

    public GitHubCreateCommitStatusPayloadBuilder context(final String context) {
        this.context = context;
        return this;
    }

    public GitHubCreateCommitStatusPayload build() {
        return new GitHubCreateCommitStatusPayload(state, targetUrl, description, context);
    }
}
