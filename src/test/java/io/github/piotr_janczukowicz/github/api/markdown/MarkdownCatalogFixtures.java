package io.github.piotr_janczukowicz.github.api.markdown;

public final class MarkdownCatalogFixtures {

    private MarkdownCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubRenderMarkdownPayload renderMarkdownPayload() {
        return GitHubRenderMarkdownPayloadBuilder.builder()
                .text("text")
                .mode(GitHubMarkdownMode.MARKDOWN)
                .context("context")
                .build();
    }
}
