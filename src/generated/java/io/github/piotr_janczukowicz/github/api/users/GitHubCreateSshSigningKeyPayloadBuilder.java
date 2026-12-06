package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateSshSigningKeyPayloadBuilder {

    private String title;
    private String key;

    private GitHubCreateSshSigningKeyPayloadBuilder() {}

    public static GitHubCreateSshSigningKeyPayloadBuilder builder() {
        return new GitHubCreateSshSigningKeyPayloadBuilder();
    }

    public static GitHubCreateSshSigningKeyPayloadBuilder builder(final GitHubCreateSshSigningKeyPayload from) {
        return new GitHubCreateSshSigningKeyPayloadBuilder()
                .title(from.title())
                .key(from.key());
    }

    public GitHubCreateSshSigningKeyPayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubCreateSshSigningKeyPayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitHubCreateSshSigningKeyPayload build() {
        return new GitHubCreateSshSigningKeyPayload(title, key);
    }
}
