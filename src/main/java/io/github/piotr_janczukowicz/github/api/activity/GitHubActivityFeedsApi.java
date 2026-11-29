package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitHubActivityFeedsApi extends GitHubResourceApi {
    private static final PathTemplate GET_FEEDS = PathTemplate.of("/feeds");

    public GitHubActivityFeedsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get feeds ({@code GET /feeds}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubFeed getFeeds() throws IOException {
        return caller.fetch(get(GET_FEEDS), GitHubFeed.class);
    }
}
