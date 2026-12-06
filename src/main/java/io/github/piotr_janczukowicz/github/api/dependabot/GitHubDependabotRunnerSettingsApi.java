package io.github.piotr_janczukowicz.github.api.dependabot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitHubDependabotRunnerSettingsApi extends GitHubResourceApi {
    private static final PathTemplate GET_REPOSITORY_RUNNER_SETTINGS =
            PathTemplate.of("/repos/{owner}/{repo}/dependabot/runner-settings");

    public GitHubDependabotRunnerSettingsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get repository runner settings ({@code GET /repos/{owner}/{repo}/dependabot/runner-settings}).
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
    public GitHubDependabotRunnerSettings getRepositoryRunnerSettings(final String owner, final String repo)
            throws IOException {
        requireFlavor("dependabot/get-repository-runner-settings", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        return caller.fetch(get(GET_REPOSITORY_RUNNER_SETTINGS, owner, repo), GitHubDependabotRunnerSettings.class);
    }

    /**
     * Set repository runner settings ({@code PUT /repos/{owner}/{repo}/dependabot/runner-settings}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @SuppressWarnings("PMD.LinguisticNaming")
    public GitHubDependabotRunnerSettings setRepositoryRunnerSettings(
            final String owner, final String repo, final GitHubSetRepositoryRunnerSettingsPayload payload)
            throws IOException {
        requireFlavor("dependabot/set-repository-runner-settings", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(GET_REPOSITORY_RUNNER_SETTINGS, owner, repo), payload),
                GitHubDependabotRunnerSettings.class);
    }
}
