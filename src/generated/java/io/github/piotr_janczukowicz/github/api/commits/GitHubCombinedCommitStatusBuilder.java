package io.github.piotr_janczukowicz.github.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import java.util.List;

@Generated
public final class GitHubCombinedCommitStatusBuilder {

    private GitHubCombinedCommitStatusState state;
    private List<GitHubSimpleCommitStatus> statuses;
    private String sha;
    private int totalCount;
    private GitHubMinimalRepository repository;
    private String commitUrl;
    private String url;

    private GitHubCombinedCommitStatusBuilder() {}

    public static GitHubCombinedCommitStatusBuilder builder() {
        return new GitHubCombinedCommitStatusBuilder();
    }

    public static GitHubCombinedCommitStatusBuilder builder(final GitHubCombinedCommitStatus from) {
        return new GitHubCombinedCommitStatusBuilder()
                .state(from.state())
                .statuses(from.statuses())
                .sha(from.sha())
                .totalCount(from.totalCount())
                .repository(from.repository())
                .commitUrl(from.commitUrl())
                .url(from.url());
    }

    public GitHubCombinedCommitStatusBuilder state(final GitHubCombinedCommitStatusState state) {
        this.state = state;
        return this;
    }

    public GitHubCombinedCommitStatusBuilder statuses(final List<GitHubSimpleCommitStatus> statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitHubCombinedCommitStatusBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubCombinedCommitStatusBuilder totalCount(final int totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    public GitHubCombinedCommitStatusBuilder repository(final GitHubMinimalRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubCombinedCommitStatusBuilder commitUrl(final String commitUrl) {
        this.commitUrl = commitUrl;
        return this;
    }

    public GitHubCombinedCommitStatusBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCombinedCommitStatus build() {
        return new GitHubCombinedCommitStatus(state, statuses, sha, totalCount, repository, commitUrl, url);
    }
}
