package io.github.piotr_janczukowicz.github.api.metrics;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitHubMetricsCommunityApi extends GitHubResourceApi {
    private static final PathTemplate GET_COMMUNITY_PROFILE_METRICS =
            PathTemplate.of("/repos/{owner}/{repo}/community/profile");

    public GitHubMetricsCommunityApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get community profile metrics ({@code GET /repos/{owner}/{repo}/community/profile}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCommunityProfile getCommunityProfileMetrics(final String owner, final String repo) throws IOException {
        requireFlavor("repos/get-community-profile-metrics", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        return caller.fetch(get(GET_COMMUNITY_PROFILE_METRICS, owner, repo), GitHubCommunityProfile.class);
    }
}
