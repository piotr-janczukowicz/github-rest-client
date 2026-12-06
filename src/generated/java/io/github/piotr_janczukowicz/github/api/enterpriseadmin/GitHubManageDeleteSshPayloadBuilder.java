package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageDeleteSshPayloadBuilder {

    private String key;

    private GitHubManageDeleteSshPayloadBuilder() {}

    public static GitHubManageDeleteSshPayloadBuilder builder() {
        return new GitHubManageDeleteSshPayloadBuilder();
    }

    public static GitHubManageDeleteSshPayloadBuilder builder(final GitHubManageDeleteSshPayload from) {
        return new GitHubManageDeleteSshPayloadBuilder()
                .key(from.key());
    }

    public GitHubManageDeleteSshPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubManageDeleteSshPayload build() {
        return new GitHubManageDeleteSshPayload(key);
    }
}
