package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubVerification;

@Generated
public final class GitHubGitTagBuilder {

    private String nodeId;
    private String tag;
    private String sha;
    private String url;
    private String message;
    private GitHubGitTagTagger tagger;
    private GitHubGitTagObject object;
    private GitHubVerification verification;

    private GitHubGitTagBuilder() {}

    public static GitHubGitTagBuilder builder() {
        return new GitHubGitTagBuilder();
    }

    public static GitHubGitTagBuilder builder(final GitHubGitTag from) {
        return new GitHubGitTagBuilder()
                .nodeId(from.nodeId())
                .tag(from.tag())
                .sha(from.sha())
                .url(from.url())
                .message(from.message())
                .tagger(from.tagger())
                .object(from.object())
                .verification(from.verification());
    }

    public GitHubGitTagBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubGitTagBuilder tag(final String tag) {
        this.tag = tag;
        return this;
    }

    public GitHubGitTagBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubGitTagBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubGitTagBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubGitTagBuilder tagger(final GitHubGitTagTagger tagger) {
        this.tagger = tagger;
        return this;
    }

    public GitHubGitTagBuilder object(final GitHubGitTagObject object) {
        this.object = object;
        return this;
    }

    public GitHubGitTagBuilder verification(final GitHubVerification verification) {
        this.verification = verification;
        return this;
    }

    public GitHubGitTag build() {
        return new GitHubGitTag(nodeId, tag, sha, url, message, tagger, object, verification);
    }
}
