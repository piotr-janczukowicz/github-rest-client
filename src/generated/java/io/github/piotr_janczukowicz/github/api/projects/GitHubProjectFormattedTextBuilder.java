package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectFormattedTextBuilder {

    private String raw;
    private String html;

    private GitHubProjectFormattedTextBuilder() {}

    public static GitHubProjectFormattedTextBuilder builder() {
        return new GitHubProjectFormattedTextBuilder();
    }

    public static GitHubProjectFormattedTextBuilder builder(final GitHubProjectFormattedText from) {
        return new GitHubProjectFormattedTextBuilder()
                .raw(from.raw())
                .html(from.html());
    }

    public GitHubProjectFormattedTextBuilder raw(final String raw) {
        this.raw = raw;
        return this;
    }

    public GitHubProjectFormattedTextBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public GitHubProjectFormattedText build() {
        return new GitHubProjectFormattedText(raw, html);
    }
}
