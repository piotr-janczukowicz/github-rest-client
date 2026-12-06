package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageSetSshPayloadBuilder {

    private String key;

    private GitHubManageSetSshPayloadBuilder() {}

    public static GitHubManageSetSshPayloadBuilder builder() {
        return new GitHubManageSetSshPayloadBuilder();
    }

    public static GitHubManageSetSshPayloadBuilder builder(final GitHubManageSetSshPayload from) {
        return new GitHubManageSetSshPayloadBuilder()
                .key(from.key());
    }

    public GitHubManageSetSshPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubManageSetSshPayload build() {
        return new GitHubManageSetSshPayload(key);
    }
}
