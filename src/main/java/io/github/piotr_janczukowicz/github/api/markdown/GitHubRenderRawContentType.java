package io.github.piotr_janczukowicz.github.api.markdown;

/** The content types {@code POST /markdown/raw} accepts for its body. */
public enum GitHubRenderRawContentType {
    /** {@code text/plain}. */
    TEXT_PLAIN("text/plain"),
    /** {@code text/x-markdown}. */
    TEXT_X_MARKDOWN("text/x-markdown");

    private final String mediaType;

    GitHubRenderRawContentType(final String mediaType) {
        this.mediaType = mediaType;
    }

    /**
     * The media type sent as {@code Content-Type}.
     *
     * @return the media type
     */
    public String mediaType() {
        return mediaType;
    }
}
