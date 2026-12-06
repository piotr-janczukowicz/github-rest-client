package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteEventBuilder {

    private String ref;
    private String refType;
    private String fullRef;
    private String pusherType;

    private GitHubDeleteEventBuilder() {}

    public static GitHubDeleteEventBuilder builder() {
        return new GitHubDeleteEventBuilder();
    }

    public static GitHubDeleteEventBuilder builder(final GitHubDeleteEvent from) {
        return new GitHubDeleteEventBuilder()
                .ref(from.ref())
                .refType(from.refType())
                .fullRef(from.fullRef())
                .pusherType(from.pusherType());
    }

    public GitHubDeleteEventBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubDeleteEventBuilder refType(final String refType) {
        this.refType = refType;
        return this;
    }

    public GitHubDeleteEventBuilder fullRef(final String fullRef) {
        this.fullRef = fullRef;
        return this;
    }

    public GitHubDeleteEventBuilder pusherType(final String pusherType) {
        this.pusherType = pusherType;
        return this;
    }

    public GitHubDeleteEvent build() {
        return new GitHubDeleteEvent(ref, refType, fullRef, pusherType);
    }
}
