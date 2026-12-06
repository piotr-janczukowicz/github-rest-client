package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateCheckRunImageBuilder {

    private String alt;
    private String imageUrl;
    private String caption;

    private GitHubCreateCheckRunImageBuilder() {}

    public static GitHubCreateCheckRunImageBuilder builder() {
        return new GitHubCreateCheckRunImageBuilder();
    }

    public static GitHubCreateCheckRunImageBuilder builder(final GitHubCreateCheckRunImage from) {
        return new GitHubCreateCheckRunImageBuilder()
                .alt(from.alt())
                .imageUrl(from.imageUrl())
                .caption(from.caption());
    }

    public GitHubCreateCheckRunImageBuilder alt(final String alt) {
        this.alt = alt;
        return this;
    }

    public GitHubCreateCheckRunImageBuilder imageUrl(final String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }

    public GitHubCreateCheckRunImageBuilder caption(final String caption) {
        this.caption = caption;
        return this;
    }

    public GitHubCreateCheckRunImage build() {
        return new GitHubCreateCheckRunImage(alt, imageUrl, caption);
    }
}
