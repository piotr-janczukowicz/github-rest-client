package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateCheckRunOutputBuilder {

    private String title;
    private String summary;
    private String text;
    private List<GitHubCreateCheckRunAnnotation> annotations;
    private List<GitHubCreateCheckRunImage> images;

    private GitHubCreateCheckRunOutputBuilder() {}

    public static GitHubCreateCheckRunOutputBuilder builder() {
        return new GitHubCreateCheckRunOutputBuilder();
    }

    public static GitHubCreateCheckRunOutputBuilder builder(final GitHubCreateCheckRunOutput from) {
        return new GitHubCreateCheckRunOutputBuilder()
                .title(from.title())
                .summary(from.summary())
                .text(from.text())
                .annotations(from.annotations())
                .images(from.images());
    }

    public GitHubCreateCheckRunOutputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubCreateCheckRunOutputBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitHubCreateCheckRunOutputBuilder text(final String text) {
        this.text = text;
        return this;
    }

    public GitHubCreateCheckRunOutputBuilder annotations(final List<GitHubCreateCheckRunAnnotation> annotations) {
        this.annotations = annotations;
        return this;
    }

    public GitHubCreateCheckRunOutputBuilder images(final List<GitHubCreateCheckRunImage> images) {
        this.images = images;
        return this;
    }

    public GitHubCreateCheckRunOutput build() {
        return new GitHubCreateCheckRunOutput(title, summary, text, annotations, images);
    }
}
