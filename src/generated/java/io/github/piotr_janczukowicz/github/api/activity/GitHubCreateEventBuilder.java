package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateEventBuilder {

    private String ref;
    private String refType;
    private String fullRef;
    private String masterBranch;
    private String description;
    private String pusherType;

    private GitHubCreateEventBuilder() {}

    public static GitHubCreateEventBuilder builder() {
        return new GitHubCreateEventBuilder();
    }

    public static GitHubCreateEventBuilder builder(final GitHubCreateEvent from) {
        return new GitHubCreateEventBuilder()
                .ref(from.ref())
                .refType(from.refType())
                .fullRef(from.fullRef())
                .masterBranch(from.masterBranch())
                .description(from.description())
                .pusherType(from.pusherType());
    }

    public GitHubCreateEventBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubCreateEventBuilder refType(final String refType) {
        this.refType = refType;
        return this;
    }

    public GitHubCreateEventBuilder fullRef(final String fullRef) {
        this.fullRef = fullRef;
        return this;
    }

    public GitHubCreateEventBuilder masterBranch(final String masterBranch) {
        this.masterBranch = masterBranch;
        return this;
    }

    public GitHubCreateEventBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateEventBuilder pusherType(final String pusherType) {
        this.pusherType = pusherType;
        return this;
    }

    public GitHubCreateEvent build() {
        return new GitHubCreateEvent(ref, refType, fullRef, masterBranch, description, pusherType);
    }
}
