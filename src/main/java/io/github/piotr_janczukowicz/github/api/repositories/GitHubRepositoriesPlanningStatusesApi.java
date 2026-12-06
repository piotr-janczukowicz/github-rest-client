package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;

public final class GitHubRepositoriesPlanningStatusesApi extends GitHubResourceApi {
    private static final PathTemplate LIST_PLANNING_STATUSES =
            PathTemplate.of("/repos/{owner}/{repo}/planning-statuses");
    private static final JsonType<List<GitHubPlanningStatus>> PLANNING_STATUS_LIST_TYPE =
            JsonTypes.listOf(GitHubPlanningStatus.class);

    public GitHubRepositoriesPlanningStatusesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List planning statuses ({@code GET /repos/{owner}/{repo}/planning-statuses}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the items
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public List<GitHubPlanningStatus> listPlanningStatuses(final String owner, final String repo) throws IOException {
        requireFlavor("repos/list-planning-statuses", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        return caller.fetch(get(LIST_PLANNING_STATUSES, owner, repo), PLANNING_STATUS_LIST_TYPE);
    }
}
