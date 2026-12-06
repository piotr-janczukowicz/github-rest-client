package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubCodeSearchResultItemBuilder {

    private String name;
    private String path;
    private String sha;
    private String url;
    private String gitUrl;
    private String htmlUrl;
    private GitHubMinimalRepository repository;
    private double score;
    private Long fileSize;
    private String language;
    private Instant lastModifiedAt;
    private List<String> lineNumbers;
    private List<GitHubSearchTextMatchItem> textMatches;

    private GitHubCodeSearchResultItemBuilder() {}

    public static GitHubCodeSearchResultItemBuilder builder() {
        return new GitHubCodeSearchResultItemBuilder();
    }

    public static GitHubCodeSearchResultItemBuilder builder(final GitHubCodeSearchResultItem from) {
        return new GitHubCodeSearchResultItemBuilder()
                .name(from.name())
                .path(from.path())
                .sha(from.sha())
                .url(from.url())
                .gitUrl(from.gitUrl())
                .htmlUrl(from.htmlUrl())
                .repository(from.repository())
                .score(from.score())
                .fileSize(from.fileSize())
                .language(from.language())
                .lastModifiedAt(from.lastModifiedAt())
                .lineNumbers(from.lineNumbers())
                .textMatches(from.textMatches());
    }

    public GitHubCodeSearchResultItemBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCodeSearchResultItemBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubCodeSearchResultItemBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubCodeSearchResultItemBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCodeSearchResultItemBuilder gitUrl(final String gitUrl) {
        this.gitUrl = gitUrl;
        return this;
    }

    public GitHubCodeSearchResultItemBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCodeSearchResultItemBuilder repository(final GitHubMinimalRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubCodeSearchResultItemBuilder score(final double score) {
        this.score = score;
        return this;
    }

    public GitHubCodeSearchResultItemBuilder fileSize(final Long fileSize) {
        this.fileSize = fileSize;
        return this;
    }

    public GitHubCodeSearchResultItemBuilder language(final String language) {
        this.language = language;
        return this;
    }

    public GitHubCodeSearchResultItemBuilder lastModifiedAt(final Instant lastModifiedAt) {
        this.lastModifiedAt = lastModifiedAt;
        return this;
    }

    public GitHubCodeSearchResultItemBuilder lineNumbers(final List<String> lineNumbers) {
        this.lineNumbers = lineNumbers;
        return this;
    }

    public GitHubCodeSearchResultItemBuilder textMatches(final List<GitHubSearchTextMatchItem> textMatches) {
        this.textMatches = textMatches;
        return this;
    }

    public GitHubCodeSearchResultItem build() {
        return new GitHubCodeSearchResultItem(name, path, sha, url, gitUrl, htmlUrl, repository, score, fileSize, language, lastModifiedAt, lineNumbers, textMatches);
    }
}
