package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreatePublicSshKeyPayloadBuilder {

    private String title;
    private String key;

    private GitHubCreatePublicSshKeyPayloadBuilder() {}

    public static GitHubCreatePublicSshKeyPayloadBuilder builder() {
        return new GitHubCreatePublicSshKeyPayloadBuilder();
    }

    public static GitHubCreatePublicSshKeyPayloadBuilder builder(final GitHubCreatePublicSshKeyPayload from) {
        return new GitHubCreatePublicSshKeyPayloadBuilder()
                .title(from.title())
                .key(from.key());
    }

    public GitHubCreatePublicSshKeyPayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubCreatePublicSshKeyPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubCreatePublicSshKeyPayload build() {
        return new GitHubCreatePublicSshKeyPayload(title, key);
    }
}
