package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCheckRunOutputBuilder {

    private String title;
    private String summary;
    private String text;
    private int annotationsCount;
    private String annotationsUrl;

    private GitHubCheckRunOutputBuilder() {}

    public static GitHubCheckRunOutputBuilder builder() {
        return new GitHubCheckRunOutputBuilder();
    }

    public static GitHubCheckRunOutputBuilder builder(final GitHubCheckRunOutput from) {
        return new GitHubCheckRunOutputBuilder()
                .title(from.title())
                .summary(from.summary())
                .text(from.text())
                .annotationsCount(from.annotationsCount())
                .annotationsUrl(from.annotationsUrl());
    }

    public GitHubCheckRunOutputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubCheckRunOutputBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitHubCheckRunOutputBuilder text(final String text) {
        this.text = text;
        return this;
    }

    public GitHubCheckRunOutputBuilder annotationsCount(final int annotationsCount) {
        this.annotationsCount = annotationsCount;
        return this;
    }

    public GitHubCheckRunOutputBuilder annotationsUrl(final String annotationsUrl) {
        this.annotationsUrl = annotationsUrl;
        return this;
    }

    public GitHubCheckRunOutput build() {
        return new GitHubCheckRunOutput(title, summary, text, annotationsCount, annotationsUrl);
    }
}
