package io.github.piotr_janczukowicz.github.api.ratelimit;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;

public final class GitHubRateLimitApi extends GitHubResourceApi {
    private static final PathTemplate GET = PathTemplate.of("/rate_limit");

    public GitHubRateLimitApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get ({@code GET /rate_limit}).
     *
     * @return the resource, or empty when GitHub answers 404
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubRateLimitOverview> get() throws IOException {
        return caller.find(get(GET), GitHubRateLimitOverview.class);
    }
}
