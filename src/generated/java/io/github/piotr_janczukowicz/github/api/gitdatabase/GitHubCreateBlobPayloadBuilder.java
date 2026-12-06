package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateBlobPayloadBuilder {

    private String content;
    private String encoding;

    private GitHubCreateBlobPayloadBuilder() {}

    public static GitHubCreateBlobPayloadBuilder builder() {
        return new GitHubCreateBlobPayloadBuilder();
    }

    public static GitHubCreateBlobPayloadBuilder builder(final GitHubCreateBlobPayload from) {
        return new GitHubCreateBlobPayloadBuilder()
                .content(from.content())
                .encoding(from.encoding());
    }

    public GitHubCreateBlobPayloadBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitHubCreateBlobPayloadBuilder encoding(final String encoding) {
        this.encoding = encoding;
        return this;
    }

    public GitHubCreateBlobPayload build() {
        return new GitHubCreateBlobPayload(content, encoding);
    }
}
