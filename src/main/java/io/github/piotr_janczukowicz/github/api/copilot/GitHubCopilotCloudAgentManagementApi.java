package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitHubCopilotCloudAgentManagementApi extends GitHubResourceApi {
    private static final PathTemplate GET_COPILOT_CLOUD_AGENT_CONFIGURATION =
            PathTemplate.of("/repos/{owner}/{repo}/copilot/cloud-agent/configuration");

    public GitHubCopilotCloudAgentManagementApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get copilot cloud agent configuration ({@code GET /repos/{owner}/{repo}/copilot/cloud-agent/configuration}).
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
    public GitHubGetCopilotCloudAgentConfigurationResponse getCopilotCloudAgentConfiguration(
            final String owner, final String repo) throws IOException {
        requireFlavor("copilot/get-copilot-cloud-agent-configuration", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        return caller.fetch(
                get(GET_COPILOT_CLOUD_AGENT_CONFIGURATION, owner, repo),
                GitHubGetCopilotCloudAgentConfigurationResponse.class);
    }
}
