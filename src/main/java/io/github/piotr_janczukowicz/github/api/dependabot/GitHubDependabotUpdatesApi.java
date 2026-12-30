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
import java.util.Optional;

public final class GitHubDependabotUpdatesApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate TRIGGER_VERSION_UPDATE =
            PathTemplate.of("/repos/{owner}/{repo}/dependabot/updates");
    private static final PathTemplate TRIGGER_MULTI_ECOSYSTEM_GROUP_UPDATE =
            PathTemplate.of("/repos/{owner}/{repo}/dependabot/updates/multi-ecosystem-groups/{group_name}");
    private static final PathTemplate GET_UPDATE_JOB =
            PathTemplate.of("/repos/{owner}/{repo}/dependabot/updates/{update_job_id}");

    public GitHubDependabotUpdatesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Trigger version update ({@code POST /repos/{owner}/{repo}/dependabot/updates}).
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
    public GitHubDependabotUpdateJob triggerVersionUpdate(
            final String owner, final String repo, final GitHubTriggerVersionUpdatePayload payload) throws IOException {
        requireFlavor("dependabot/trigger-version-update", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(TRIGGER_VERSION_UPDATE, owner, repo), payload), GitHubDependabotUpdateJob.class);
    }

    /**
     * Trigger multi ecosystem group update ({@code POST
     * /repos/{owner}/{repo}/dependabot/updates/multi-ecosystem-groups/{group_name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param groupName the group name
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code groupName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubDependabotMultiEcosystemGroupUpdate triggerMultiEcosystemGroupUpdate(
            final String owner, final String repo, final String groupName) throws IOException {
        requireFlavor("dependabot/trigger-multi-ecosystem-group-update", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(groupName, "groupName");
        return caller.fetch(
                post(TRIGGER_MULTI_ECOSYSTEM_GROUP_UPDATE, owner, repo, groupName),
                GitHubDependabotMultiEcosystemGroupUpdate.class);
    }

    /**
     * Get update job ({@code GET /repos/{owner}/{repo}/dependabot/updates/{update_job_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param updateJobId the update job id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubDependabotUpdateJob> getUpdateJob(
            final String owner, final String repo, final long updateJobId) throws IOException {
        requireFlavor("dependabot/get-update-job", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_UPDATE_JOB, owner, repo, updateJobId), GitHubDependabotUpdateJob.class);
    }
}
