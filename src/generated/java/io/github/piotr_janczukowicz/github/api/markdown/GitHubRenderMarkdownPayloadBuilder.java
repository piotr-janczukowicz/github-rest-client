package io.github.piotr_janczukowicz.github.api.markdown;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRenderMarkdownPayloadBuilder {

    private String text;
    private GitHubMarkdownMode mode;
    private String context;

    private GitHubRenderMarkdownPayloadBuilder() {}

    public static GitHubRenderMarkdownPayloadBuilder builder() {
        return new GitHubRenderMarkdownPayloadBuilder();
    }

    public static GitHubRenderMarkdownPayloadBuilder builder(final GitHubRenderMarkdownPayload from) {
        return new GitHubRenderMarkdownPayloadBuilder()
                .text(from.text())
                .mode(from.mode())
                .context(from.context());
    }

    public GitHubRenderMarkdownPayloadBuilder text(final String text) {
        this.text = text;
        return this;
    }

    public GitHubRenderMarkdownPayloadBuilder mode(final GitHubMarkdownMode mode) {
        this.mode = mode;
        return this;
    }

    public GitHubRenderMarkdownPayloadBuilder context(final String context) {
        this.context = context;
        return this;
    }

    public GitHubRenderMarkdownPayload build() {
        return new GitHubRenderMarkdownPayload(text, mode, context);
    }
}
