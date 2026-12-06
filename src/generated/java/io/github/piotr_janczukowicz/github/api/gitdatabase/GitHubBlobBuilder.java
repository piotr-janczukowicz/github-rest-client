package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBlobBuilder {

    private String content;
    private String encoding;
    private String url;
    private String sha;
    private Long size;
    private String nodeId;
    private String highlightedContent;

    private GitHubBlobBuilder() {}

    public static GitHubBlobBuilder builder() {
        return new GitHubBlobBuilder();
    }

    public static GitHubBlobBuilder builder(final GitHubBlob from) {
        return new GitHubBlobBuilder()
                .content(from.content())
                .encoding(from.encoding())
                .url(from.url())
                .sha(from.sha())
                .size(from.size())
                .nodeId(from.nodeId())
                .highlightedContent(from.highlightedContent());
    }

    public GitHubBlobBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitHubBlobBuilder encoding(final String encoding) {
        this.encoding = encoding;
        return this;
    }

    public GitHubBlobBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubBlobBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubBlobBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitHubBlobBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubBlobBuilder highlightedContent(final String highlightedContent) {
        this.highlightedContent = highlightedContent;
        return this;
    }

    public GitHubBlob build() {
        return new GitHubBlob(content, encoding, url, sha, size, nodeId, highlightedContent);
    }
}
