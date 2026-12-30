package io.github.piotr_janczukowicz.github.api.markdown;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitHubMarkdownApi extends GitHubResourceApi {
    private static final PathTemplate RENDER = PathTemplate.of("/markdown");
    private static final PathTemplate RENDER_RAW = PathTemplate.of("/markdown/raw");

    public GitHubMarkdownApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Render ({@code POST /markdown}).
     *
     * @param payload the request body
     * @return the text of the body
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public String render(final GitHubRenderMarkdownPayload payload) throws IOException {
        requireNonNull(payload, "payload");
        return fetchText(caller.json(post(RENDER).withHeader("Accept", "text/html, */*;q=0.1"), payload));
    }

    /**
     * Render raw ({@code POST /markdown/raw}).
     *
     * @param text the text to send as the request body
     * @param contentType the content type of the text
     * @return the text of the body
     * @throws NullPointerException if {@code text} or {@code contentType} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public String renderRaw(final String text, final GitHubRenderRawContentType contentType) throws IOException {
        requireNonNull(text, "text");
        requireNonNull(contentType, "contentType");
        return fetchText(caller.text(
                post(RENDER_RAW).withHeader("Accept", "text/html, */*;q=0.1"), text, contentType.mediaType()));
    }
}
