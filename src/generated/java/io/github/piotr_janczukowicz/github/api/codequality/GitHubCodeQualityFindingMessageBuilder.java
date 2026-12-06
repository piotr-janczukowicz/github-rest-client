package io.github.piotr_janczukowicz.github.api.codequality;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeQualityFindingMessageBuilder {

    private String text;
    private String markdown;

    private GitHubCodeQualityFindingMessageBuilder() {}

    public static GitHubCodeQualityFindingMessageBuilder builder() {
        return new GitHubCodeQualityFindingMessageBuilder();
    }

    public static GitHubCodeQualityFindingMessageBuilder builder(final GitHubCodeQualityFindingMessage from) {
        return new GitHubCodeQualityFindingMessageBuilder()
                .text(from.text())
                .markdown(from.markdown());
    }

    public GitHubCodeQualityFindingMessageBuilder text(final String text) {
        this.text = text;
        return this;
    }

    public GitHubCodeQualityFindingMessageBuilder markdown(final String markdown) {
        this.markdown = markdown;
        return this;
    }

    public GitHubCodeQualityFindingMessage build() {
        return new GitHubCodeQualityFindingMessage(text, markdown);
    }
}
