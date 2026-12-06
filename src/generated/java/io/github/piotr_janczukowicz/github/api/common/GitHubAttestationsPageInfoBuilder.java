package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAttestationsPageInfoBuilder {

    private Boolean hasNext;
    private Boolean hasPrevious;
    private String next;
    private String previous;

    private GitHubAttestationsPageInfoBuilder() {}

    public static GitHubAttestationsPageInfoBuilder builder() {
        return new GitHubAttestationsPageInfoBuilder();
    }

    public static GitHubAttestationsPageInfoBuilder builder(final GitHubAttestationsPageInfo from) {
        return new GitHubAttestationsPageInfoBuilder()
                .hasNext(from.hasNext())
                .hasPrevious(from.hasPrevious())
                .next(from.next())
                .previous(from.previous());
    }

    public GitHubAttestationsPageInfoBuilder hasNext(final Boolean hasNext) {
        this.hasNext = hasNext;
        return this;
    }

    public GitHubAttestationsPageInfoBuilder hasPrevious(final Boolean hasPrevious) {
        this.hasPrevious = hasPrevious;
        return this;
    }

    public GitHubAttestationsPageInfoBuilder next(final String next) {
        this.next = next;
        return this;
    }

    public GitHubAttestationsPageInfoBuilder previous(final String previous) {
        this.previous = previous;
        return this;
    }

    public GitHubAttestationsPageInfo build() {
        return new GitHubAttestationsPageInfo(hasNext, hasPrevious, next, previous);
    }
}
