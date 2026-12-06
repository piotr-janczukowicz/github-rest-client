package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateTreePayloadBuilder {

    private List<GitHubCreateTreeEntry> tree;
    private String baseTree;

    private GitHubCreateTreePayloadBuilder() {}

    public static GitHubCreateTreePayloadBuilder builder() {
        return new GitHubCreateTreePayloadBuilder();
    }

    public static GitHubCreateTreePayloadBuilder builder(final GitHubCreateTreePayload from) {
        return new GitHubCreateTreePayloadBuilder()
                .tree(from.tree())
                .baseTree(from.baseTree());
    }

    public GitHubCreateTreePayloadBuilder tree(final List<GitHubCreateTreeEntry> tree) {
        this.tree = tree;
        return this;
    }

    public GitHubCreateTreePayloadBuilder baseTree(final String baseTree) {
        this.baseTree = baseTree;
        return this;
    }

    public GitHubCreateTreePayload build() {
        return new GitHubCreateTreePayload(tree, baseTree);
    }
}
