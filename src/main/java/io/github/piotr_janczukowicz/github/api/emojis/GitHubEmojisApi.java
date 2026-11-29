package io.github.piotr_janczukowicz.github.api.emojis;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Map;

public final class GitHubEmojisApi extends GitHubResourceApi {
    private static final PathTemplate GET = PathTemplate.of("/emojis");
    private static final JsonType<Map<String, String>> STRING_MAP_TYPE = JsonTypes.mapOf(String.class);

    public GitHubEmojisApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get ({@code GET /emojis}).
     *
     * @return the values by name
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Map<String, String> get() throws IOException {
        return caller.fetch(get(GET), STRING_MAP_TYPE);
    }
}
