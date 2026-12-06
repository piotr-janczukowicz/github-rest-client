package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateGpgKeyPayloadBuilder {

    private String name;
    private String armoredPublicKey;

    private GitHubCreateGpgKeyPayloadBuilder() {}

    public static GitHubCreateGpgKeyPayloadBuilder builder() {
        return new GitHubCreateGpgKeyPayloadBuilder();
    }

    public static GitHubCreateGpgKeyPayloadBuilder builder(final GitHubCreateGpgKeyPayload from) {
        return new GitHubCreateGpgKeyPayloadBuilder()
                .name(from.name())
                .armoredPublicKey(from.armoredPublicKey());
    }

    public GitHubCreateGpgKeyPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateGpgKeyPayloadBuilder armoredPublicKey(final String armoredPublicKey) {
        this.armoredPublicKey = armoredPublicKey;
        return this;
    }

    public GitHubCreateGpgKeyPayload build() {
        return new GitHubCreateGpgKeyPayload(name, armoredPublicKey);
    }
}
