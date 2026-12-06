package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateTagPayloadBuilder {

    private String tag;
    private String message;
    private String object;
    private GitHubCreateTagType type;
    private GitHubCreateTagTagger tagger;

    private GitHubCreateTagPayloadBuilder() {}

    public static GitHubCreateTagPayloadBuilder builder() {
        return new GitHubCreateTagPayloadBuilder();
    }

    public static GitHubCreateTagPayloadBuilder builder(final GitHubCreateTagPayload from) {
        return new GitHubCreateTagPayloadBuilder()
                .tag(from.tag())
                .message(from.message())
                .object(from.object())
                .type(from.type())
                .tagger(from.tagger());
    }

    public GitHubCreateTagPayloadBuilder tag(final String tag) {
        this.tag = tag;
        return this;
    }

    public GitHubCreateTagPayloadBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubCreateTagPayloadBuilder object(final String object) {
        this.object = object;
        return this;
    }

    public GitHubCreateTagPayloadBuilder type(final GitHubCreateTagType type) {
        this.type = type;
        return this;
    }

    public GitHubCreateTagPayloadBuilder tagger(final GitHubCreateTagTagger tagger) {
        this.tagger = tagger;
        return this;
    }

    public GitHubCreateTagPayload build() {
        return new GitHubCreateTagPayload(tag, message, object, type, tagger);
    }
}
