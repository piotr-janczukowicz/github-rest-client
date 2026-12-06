package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKind;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public final class GitHubActionsConcurrencyGroupsApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_CONCURRENCY_GROUPS_FOR_REPOSITORY =
            PathTemplate.of("/repos/{owner}/{repo}/actions/concurrency_groups");
    private static final PathTemplate GET_CONCURRENCY_GROUP_FOR_REPOSITORY =
            PathTemplate.of("/repos/{owner}/{repo}/actions/concurrency_groups/{concurrency_group_name}");
    private static final PathTemplate LIST_CONCURRENCY_GROUPS_FOR_WORKFLOW_RUN =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runs/{run_id}/concurrency_groups");
    private static final GitHubListSpec<GitHubConcurrencyGroupListEntry> CONCURRENCY_GROUP_LIST_CURSOR_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.CURSOR),
                    GitHubConcurrencyGroupList.class,
                    GitHubConcurrencyGroupList::concurrencyGroups,
                    GitHubConcurrencyGroupList::totalCount);
    private static final GitHubListSpec<GitHubConcurrencyGroupRunListEntry> CONCURRENCY_GROUP_RUN_LIST_CURSOR_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.CURSOR),
                    GitHubConcurrencyGroupRunList.class,
                    GitHubConcurrencyGroupRunList::concurrencyGroups,
                    GitHubConcurrencyGroupRunList::totalCount);

    public GitHubActionsConcurrencyGroupsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List concurrency groups for repository ({@code GET /repos/{owner}/{repo}/actions/concurrency_groups}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubConcurrencyGroupListEntry> listConcurrencyGroupsForRepository(
            final String owner, final String repo) throws IOException {
        return listConcurrencyGroupsForRepository(owner, repo, GitHubPageRequest.byCursor());
    }

    /**
     * List concurrency groups for repository ({@code GET /repos/{owner}/{repo}/actions/concurrency_groups}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubConcurrencyGroupListEntry> listConcurrencyGroupsForRepository(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireFlavor("actions/list-concurrency-groups-for-repository", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, "request");
        return list(
                LIST_CONCURRENCY_GROUPS_FOR_REPOSITORY,
                Map.of(),
                request,
                CONCURRENCY_GROUP_LIST_CURSOR_SPEC,
                owner,
                repo);
    }

    /**
     * Get concurrency group for repository ({@code GET
     * /repos/{owner}/{repo}/actions/concurrency_groups/{concurrency_group_name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param concurrencyGroupName the concurrency group name
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code concurrencyGroupName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubConcurrencyGroup> getConcurrencyGroupForRepository(
            final String owner, final String repo, final String concurrencyGroupName) throws IOException {
        return getConcurrencyGroupForRepository(
                owner, repo, concurrencyGroupName, GitHubGetConcurrencyGroupForRepositoryFilter.empty());
    }

    /**
     * Get concurrency group for repository ({@code GET
     * /repos/{owner}/{repo}/actions/concurrency_groups/{concurrency_group_name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param concurrencyGroupName the concurrency group name
     * @param filter the optional query parameters
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code concurrencyGroupName} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubConcurrencyGroup> getConcurrencyGroupForRepository(
            final String owner,
            final String repo,
            final String concurrencyGroupName,
            final GitHubGetConcurrencyGroupForRepositoryFilter filter)
            throws IOException {
        requireFlavor("actions/get-concurrency-group-for-repository", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(concurrencyGroupName, "concurrencyGroupName");
        requireNonNull(filter, "filter");
        return caller.find(
                get(GET_CONCURRENCY_GROUP_FOR_REPOSITORY, owner, repo, concurrencyGroupName)
                        .withQuery(filter.toQueryParameters()),
                GitHubConcurrencyGroup.class);
    }

    /**
     * List concurrency groups for workflow run ({@code GET
     * /repos/{owner}/{repo}/actions/runs/{run_id}/concurrency_groups}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubConcurrencyGroupRunListEntry> listConcurrencyGroupsForWorkflowRun(
            final String owner, final String repo, final long runId) throws IOException {
        return listConcurrencyGroupsForWorkflowRun(owner, repo, runId, GitHubPageRequest.byCursor());
    }

    /**
     * List concurrency groups for workflow run ({@code GET
     * /repos/{owner}/{repo}/actions/runs/{run_id}/concurrency_groups}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runId the run id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubConcurrencyGroupRunListEntry> listConcurrencyGroupsForWorkflowRun(
            final String owner, final String repo, final long runId, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("actions/list-concurrency-groups-for-workflow-run", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, "request");
        return list(
                LIST_CONCURRENCY_GROUPS_FOR_WORKFLOW_RUN,
                Map.of(),
                request,
                CONCURRENCY_GROUP_RUN_LIST_CURSOR_SPEC,
                owner,
                repo,
                runId);
    }
}
