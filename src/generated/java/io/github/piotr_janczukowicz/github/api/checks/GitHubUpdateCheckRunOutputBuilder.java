package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateCheckRunOutputBuilder {

    private String title;
    private String summary;
    private String text;
    private List<GitHubUpdateCheckRunAnnotation> annotations;
    private List<GitHubUpdateCheckRunImage> images;

    private GitHubUpdateCheckRunOutputBuilder() {}

    public static GitHubUpdateCheckRunOutputBuilder builder() {
        return new GitHubUpdateCheckRunOutputBuilder();
    }

    public static GitHubUpdateCheckRunOutputBuilder builder(final GitHubUpdateCheckRunOutput from) {
        return new GitHubUpdateCheckRunOutputBuilder()
                .title(from.title())
                .summary(from.summary())
                .text(from.text())
                .annotations(from.annotations())
                .images(from.images());
    }

    public GitHubUpdateCheckRunOutputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubUpdateCheckRunOutputBuilder summary(final String summary) {
        this.summary = summary;
        return this;
    }

    public GitHubUpdateCheckRunOutputBuilder text(final String text) {
        this.text = text;
        return this;
    }

    public GitHubUpdateCheckRunOutputBuilder annotations(final List<GitHubUpdateCheckRunAnnotation> annotations) {
        this.annotations = annotations;
        return this;
    }

    public GitHubUpdateCheckRunOutputBuilder images(final List<GitHubUpdateCheckRunImage> images) {
        this.images = images;
        return this;
    }

    public GitHubUpdateCheckRunOutput build() {
        return new GitHubUpdateCheckRunOutput(title, summary, text, annotations, images);
    }
}
