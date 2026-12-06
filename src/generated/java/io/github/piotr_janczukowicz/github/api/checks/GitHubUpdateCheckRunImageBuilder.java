package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateCheckRunImageBuilder {

    private String alt;
    private String imageUrl;
    private String caption;

    private GitHubUpdateCheckRunImageBuilder() {}

    public static GitHubUpdateCheckRunImageBuilder builder() {
        return new GitHubUpdateCheckRunImageBuilder();
    }

    public static GitHubUpdateCheckRunImageBuilder builder(final GitHubUpdateCheckRunImage from) {
        return new GitHubUpdateCheckRunImageBuilder()
                .alt(from.alt())
                .imageUrl(from.imageUrl())
                .caption(from.caption());
    }

    public GitHubUpdateCheckRunImageBuilder alt(final String alt) {
        this.alt = alt;
        return this;
    }

    public GitHubUpdateCheckRunImageBuilder imageUrl(final String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }

    public GitHubUpdateCheckRunImageBuilder caption(final String caption) {
        this.caption = caption;
        return this;
    }

    public GitHubUpdateCheckRunImage build() {
        return new GitHubUpdateCheckRunImage(alt, imageUrl, caption);
    }
}
