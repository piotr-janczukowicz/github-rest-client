package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGitRefBuilder {

    private String ref;
    private String nodeId;
    private String url;
    private GitHubGitRefObject object;

    private GitHubGitRefBuilder() {}

    public static GitHubGitRefBuilder builder() {
        return new GitHubGitRefBuilder();
    }

    public static GitHubGitRefBuilder builder(final GitHubGitRef from) {
        return new GitHubGitRefBuilder()
                .ref(from.ref())
                .nodeId(from.nodeId())
                .url(from.url())
                .object(from.object());
    }

    public GitHubGitRefBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubGitRefBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubGitRefBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubGitRefBuilder object(final GitHubGitRefObject object) {
        this.object = object;
        return this;
    }

    public GitHubGitRef build() {
        return new GitHubGitRef(ref, nodeId, url, object);
    }
}
