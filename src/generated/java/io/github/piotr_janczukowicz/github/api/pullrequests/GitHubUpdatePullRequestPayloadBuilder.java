package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestUpdateState;

@Generated
public final class GitHubUpdatePullRequestPayloadBuilder {

    private String title;
    private String body;
    private GitHubPullRequestUpdateState state;
    private String base;
    private Boolean maintainerCanModify;

    private GitHubUpdatePullRequestPayloadBuilder() {}

    public static GitHubUpdatePullRequestPayloadBuilder builder() {
        return new GitHubUpdatePullRequestPayloadBuilder();
    }

    public static GitHubUpdatePullRequestPayloadBuilder builder(final GitHubUpdatePullRequestPayload from) {
        return new GitHubUpdatePullRequestPayloadBuilder()
                .title(from.title())
                .body(from.body())
                .state(from.state())
                .base(from.base())
                .maintainerCanModify(from.maintainerCanModify());
    }

    public GitHubUpdatePullRequestPayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubUpdatePullRequestPayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubUpdatePullRequestPayloadBuilder state(final GitHubPullRequestUpdateState state) {
        this.state = state;
        return this;
    }

    public GitHubUpdatePullRequestPayloadBuilder base(final String base) {
        this.base = base;
        return this;
    }

    public GitHubUpdatePullRequestPayloadBuilder maintainerCanModify(final Boolean maintainerCanModify) {
        this.maintainerCanModify = maintainerCanModify;
        return this;
    }

    public GitHubUpdatePullRequestPayload build() {
        return new GitHubUpdatePullRequestPayload(title, body, state, base, maintainerCanModify);
    }
}
