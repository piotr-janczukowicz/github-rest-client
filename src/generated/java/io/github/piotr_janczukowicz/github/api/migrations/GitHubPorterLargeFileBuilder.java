package io.github.piotr_janczukowicz.github.api.migrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPorterLargeFileBuilder {

    private String refName;
    private String path;
    private String oid;
    private long size;

    private GitHubPorterLargeFileBuilder() {}

    public static GitHubPorterLargeFileBuilder builder() {
        return new GitHubPorterLargeFileBuilder();
    }

    public static GitHubPorterLargeFileBuilder builder(final GitHubPorterLargeFile from) {
        return new GitHubPorterLargeFileBuilder()
                .refName(from.refName())
                .path(from.path())
                .oid(from.oid())
                .size(from.size());
    }

    public GitHubPorterLargeFileBuilder refName(final String refName) {
        this.refName = refName;
        return this;
    }

    public GitHubPorterLargeFileBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubPorterLargeFileBuilder oid(final String oid) {
        this.oid = oid;
        return this;
    }

    public GitHubPorterLargeFileBuilder size(final long size) {
        this.size = size;
        return this;
    }

    public GitHubPorterLargeFile build() {
        return new GitHubPorterLargeFile(refName, path, oid, size);
    }
}
