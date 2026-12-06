package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubCreateTreeEntryBuilder {

    private String path;
    private GitHubCreateTreeEntryMode mode;
    private GitHubCreateTreeEntryType type;
    private OptionalNull<String> sha;
    private String content;

    private GitHubCreateTreeEntryBuilder() {}

    public static GitHubCreateTreeEntryBuilder builder() {
        return new GitHubCreateTreeEntryBuilder();
    }

    public static GitHubCreateTreeEntryBuilder builder(final GitHubCreateTreeEntry from) {
        return new GitHubCreateTreeEntryBuilder()
                .path(from.path())
                .mode(from.mode())
                .type(from.type())
                .sha(from.sha())
                .content(from.content());
    }

    public GitHubCreateTreeEntryBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubCreateTreeEntryBuilder mode(final GitHubCreateTreeEntryMode mode) {
        this.mode = mode;
        return this;
    }

    public GitHubCreateTreeEntryBuilder type(final GitHubCreateTreeEntryType type) {
        this.type = type;
        return this;
    }

    public GitHubCreateTreeEntryBuilder sha(final OptionalNull<String> sha) {
        this.sha = sha;
        return this;
    }

    public GitHubCreateTreeEntryBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitHubCreateTreeEntry build() {
        return new GitHubCreateTreeEntry(path, mode, type, sha, content);
    }
}
