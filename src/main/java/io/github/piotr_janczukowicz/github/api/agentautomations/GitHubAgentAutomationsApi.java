package io.github.piotr_janczukowicz.github.api.agentautomations;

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
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public final class GitHubAgentAutomationsApi extends GitHubResourceApi {
    private static final String PARAM_AUTOMATIONID = "automationId";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate LIST_AUTOMATIONS = PathTemplate.of("/agents/automations");
    private static final PathTemplate LIST_REPO_AUTOMATIONS =
            PathTemplate.of("/agents/repos/{owner}/{repo}/automations");
    private static final PathTemplate LIST_AVAILABLE_REPO_AUTOMATION_TOOLS =
            PathTemplate.of("/agents/repos/{owner}/{repo}/automations/available-tools");
    private static final PathTemplate LIST_AVAILABLE_REPO_AUTOMATION_TRIGGERS =
            PathTemplate.of("/agents/repos/{owner}/{repo}/automations/available-triggers");
    private static final PathTemplate GET_REPO_AUTOMATION =
            PathTemplate.of("/agents/repos/{owner}/{repo}/automations/{automation_id}");
    private static final PathTemplate LIST_AUTOMATION_REVISIONS =
            PathTemplate.of("/agents/repos/{owner}/{repo}/automations/{automation_id}/revisions");
    private static final PathTemplate GET_AUTOMATION_REVISION =
            PathTemplate.of("/agents/repos/{owner}/{repo}/automations/{automation_id}/revisions/{revision_id}");
    private static final PathTemplate LIST_REPO_AUTOMATION_TASKS =
            PathTemplate.of("/agents/repos/{owner}/{repo}/automations/{automation_id}/tasks");
    private static final JsonType<List<GitHubListAutomationsItem>> LIST_AUTOMATIONS_ITEM_LIST_TYPE =
            JsonTypes.listOf(GitHubListAutomationsItem.class);
    private static final JsonType<List<GitHubListAvailableRepoAutomationTriggersItem>>
            LIST_AVAILABLE_REPO_AUTOMATION_TRIGGERS_ITEM_LIST_TYPE =
                    JsonTypes.listOf(GitHubListAvailableRepoAutomationTriggersItem.class);
    private static final GitHubListSpec<GitHubListAutomationsItem> LIST_AUTOMATIONS_ITEM_SPEC =
            GitHubListSpec.pages(LIST_AUTOMATIONS_ITEM_LIST_TYPE);
    private static final GitHubListSpec<GitHubListRepoAutomationsAutomation> LIST_REPO_AUTOMATIONS_RESPONSE_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubListRepoAutomationsResponse.class,
                    GitHubListRepoAutomationsResponse::automations,
                    GitHubListRepoAutomationsResponse::totalCount);
    private static final GitHubListSpec<GitHubListAutomationRevisionsRevision>
            LIST_AUTOMATION_REVISIONS_RESPONSE_DELIVERY_CURSOR_SPEC = GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.DELIVERY_CURSOR),
                    GitHubListAutomationRevisionsResponse.class,
                    GitHubListAutomationRevisionsResponse::revisions,
                    null);
    private static final GitHubListSpec<GitHubListRepoAutomationTasksTask> LIST_REPO_AUTOMATION_TASKS_RESPONSE_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubListRepoAutomationTasksResponse.class,
                    GitHubListRepoAutomationTasksResponse::tasks,
                    null);

    public GitHubAgentAutomationsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List automations ({@code GET /agents/automations}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubListAutomationsItem> listAutomations() throws IOException {
        return listAutomations(GitHubListAutomationsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List automations ({@code GET /agents/automations}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubListAutomationsItem> listAutomations(final GitHubPageRequest request) throws IOException {
        return listAutomations(GitHubListAutomationsFilter.empty(), request);
    }

    /**
     * List automations ({@code GET /agents/automations}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubListAutomationsItem> listAutomations(final GitHubListAutomationsFilter filter)
            throws IOException {
        return listAutomations(filter, GitHubPageRequest.byPage());
    }

    /**
     * List automations ({@code GET /agents/automations}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubListAutomationsItem> listAutomations(
            final GitHubListAutomationsFilter filter, final GitHubPageRequest request) throws IOException {
        requireFlavor("agent-automations/list-automations", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_AUTOMATIONS, filter.toQueryParameters(), request, LIST_AUTOMATIONS_ITEM_SPEC);
    }

    /**
     * List repo automations ({@code GET /agents/repos/{owner}/{repo}/automations}).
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
    public GitHubPage<GitHubListRepoAutomationsAutomation> listRepoAutomations(final String owner, final String repo)
            throws IOException {
        return listRepoAutomations(owner, repo, GitHubListRepoAutomationsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List repo automations ({@code GET /agents/repos/{owner}/{repo}/automations}).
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
    public GitHubPage<GitHubListRepoAutomationsAutomation> listRepoAutomations(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listRepoAutomations(owner, repo, GitHubListRepoAutomationsFilter.empty(), request);
    }

    /**
     * List repo automations ({@code GET /agents/repos/{owner}/{repo}/automations}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubListRepoAutomationsAutomation> listRepoAutomations(
            final String owner, final String repo, final GitHubListRepoAutomationsFilter filter) throws IOException {
        return listRepoAutomations(owner, repo, filter, GitHubPageRequest.byPage());
    }

    /**
     * List repo automations ({@code GET /agents/repos/{owner}/{repo}/automations}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubListRepoAutomationsAutomation> listRepoAutomations(
            final String owner,
            final String repo,
            final GitHubListRepoAutomationsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("agent-automations/list-repo-automations", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_REPO_AUTOMATIONS,
                filter.toQueryParameters(),
                request,
                LIST_REPO_AUTOMATIONS_RESPONSE_SPEC,
                owner,
                repo);
    }

    /**
     * Create repo automation ({@code POST /agents/repos/{owner}/{repo}/automations}).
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
    public GitHubCreateRepoAutomationResponse createRepoAutomation(
            final String owner, final String repo, final GitHubCreateRepoAutomationPayload payload) throws IOException {
        requireFlavor("agent-automations/create-repo-automation", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_REPO_AUTOMATIONS, owner, repo), payload),
                GitHubCreateRepoAutomationResponse.class);
    }

    /**
     * List available repo automation tools ({@code GET /agents/repos/{owner}/{repo}/automations/available-tools}).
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
    public GitHubListAvailableRepoAutomationToolsResponse listAvailableRepoAutomationTools(
            final String owner, final String repo) throws IOException {
        requireFlavor("agent-automations/list-available-repo-automation-tools", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(
                get(LIST_AVAILABLE_REPO_AUTOMATION_TOOLS, owner, repo),
                GitHubListAvailableRepoAutomationToolsResponse.class);
    }

    /**
     * List available repo automation triggers ({@code GET
     * /agents/repos/{owner}/{repo}/automations/available-triggers}).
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
    public List<GitHubListAvailableRepoAutomationTriggersItem> listAvailableRepoAutomationTriggers(
            final String owner, final String repo) throws IOException {
        requireFlavor(
                "agent-automations/list-available-repo-automation-triggers", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(
                get(LIST_AVAILABLE_REPO_AUTOMATION_TRIGGERS, owner, repo),
                LIST_AVAILABLE_REPO_AUTOMATION_TRIGGERS_ITEM_LIST_TYPE);
    }

    /**
     * Get repo automation ({@code GET /agents/repos/{owner}/{repo}/automations/{automation_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param automationId the automation id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code automationId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubGetRepoAutomationResponse> getRepoAutomation(
            final String owner, final String repo, final String automationId) throws IOException {
        requireFlavor("agent-automations/get-repo-automation", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(automationId, PARAM_AUTOMATIONID);
        return caller.find(get(GET_REPO_AUTOMATION, owner, repo, automationId), GitHubGetRepoAutomationResponse.class);
    }

    /**
     * Edit repo automation ({@code PATCH /agents/repos/{owner}/{repo}/automations/{automation_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param automationId the automation id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code automationId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubEditRepoAutomationResponse editRepoAutomation(
            final String owner,
            final String repo,
            final String automationId,
            final GitHubEditRepoAutomationPayload payload)
            throws IOException {
        requireFlavor("agent-automations/edit-repo-automation", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(automationId, PARAM_AUTOMATIONID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_REPO_AUTOMATION, owner, repo, automationId), payload),
                GitHubEditRepoAutomationResponse.class);
    }

    /**
     * Delete repo automation ({@code DELETE /agents/repos/{owner}/{repo}/automations/{automation_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param automationId the automation id
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code automationId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteRepoAutomation(final String owner, final String repo, final String automationId)
            throws IOException {
        requireFlavor("agent-automations/delete-repo-automation", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(automationId, PARAM_AUTOMATIONID);
        caller.send(delete(GET_REPO_AUTOMATION, owner, repo, automationId));
    }

    /**
     * List automation revisions ({@code GET /agents/repos/{owner}/{repo}/automations/{automation_id}/revisions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param automationId the automation id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code automationId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubListAutomationRevisionsRevision> listAutomationRevisions(
            final String owner, final String repo, final String automationId) throws IOException {
        return listAutomationRevisions(owner, repo, automationId, GitHubPageRequest.byDeliveryCursor());
    }

    /**
     * List automation revisions ({@code GET /agents/repos/{owner}/{repo}/automations/{automation_id}/revisions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param automationId the automation id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code automationId} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubListAutomationRevisionsRevision> listAutomationRevisions(
            final String owner, final String repo, final String automationId, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("agent-automations/list-automation-revisions", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(automationId, PARAM_AUTOMATIONID);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_AUTOMATION_REVISIONS,
                Map.of(),
                request,
                LIST_AUTOMATION_REVISIONS_RESPONSE_DELIVERY_CURSOR_SPEC,
                owner,
                repo,
                automationId);
    }

    /**
     * Get automation revision ({@code GET
     * /agents/repos/{owner}/{repo}/automations/{automation_id}/revisions/{revision_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param automationId the automation id
     * @param revisionId the revision id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo}, {@code automationId} or {@code revisionId} is
     *     blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubGetAutomationRevisionResponse> getAutomationRevision(
            final String owner, final String repo, final String automationId, final String revisionId)
            throws IOException {
        requireFlavor("agent-automations/get-automation-revision", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(automationId, PARAM_AUTOMATIONID);
        requireNotBlank(revisionId, "revisionId");
        return caller.find(
                get(GET_AUTOMATION_REVISION, owner, repo, automationId, revisionId),
                GitHubGetAutomationRevisionResponse.class);
    }

    /**
     * List repo automation tasks ({@code GET /agents/repos/{owner}/{repo}/automations/{automation_id}/tasks}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param automationId the automation id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code automationId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubListRepoAutomationTasksTask> listRepoAutomationTasks(
            final String owner, final String repo, final String automationId) throws IOException {
        return listRepoAutomationTasks(
                owner, repo, automationId, GitHubListRepoAutomationTasksFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List repo automation tasks ({@code GET /agents/repos/{owner}/{repo}/automations/{automation_id}/tasks}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param automationId the automation id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code automationId} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubListRepoAutomationTasksTask> listRepoAutomationTasks(
            final String owner, final String repo, final String automationId, final GitHubPageRequest request)
            throws IOException {
        return listRepoAutomationTasks(owner, repo, automationId, GitHubListRepoAutomationTasksFilter.empty(), request);
    }

    /**
     * List repo automation tasks ({@code GET /agents/repos/{owner}/{repo}/automations/{automation_id}/tasks}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param automationId the automation id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code automationId} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubListRepoAutomationTasksTask> listRepoAutomationTasks(
            final String owner,
            final String repo,
            final String automationId,
            final GitHubListRepoAutomationTasksFilter filter)
            throws IOException {
        return listRepoAutomationTasks(owner, repo, automationId, filter, GitHubPageRequest.byPage());
    }

    /**
     * List repo automation tasks ({@code GET /agents/repos/{owner}/{repo}/automations/{automation_id}/tasks}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param automationId the automation id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code automationId} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubListRepoAutomationTasksTask> listRepoAutomationTasks(
            final String owner,
            final String repo,
            final String automationId,
            final GitHubListRepoAutomationTasksFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("agent-automations/list-repo-automation-tasks", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(automationId, PARAM_AUTOMATIONID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_REPO_AUTOMATION_TASKS,
                filter.toQueryParameters(),
                request,
                LIST_REPO_AUTOMATION_TASKS_RESPONSE_SPEC,
                owner,
                repo,
                automationId);
    }

    /**
     * Create repo automation task ({@code POST /agents/repos/{owner}/{repo}/automations/{automation_id}/tasks}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param automationId the automation id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code automationId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCreateRepoAutomationTaskResponse createRepoAutomationTask(
            final String owner,
            final String repo,
            final String automationId,
            final GitHubCreateRepoAutomationTaskPayload payload)
            throws IOException {
        requireFlavor("agent-automations/create-repo-automation-task", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(automationId, PARAM_AUTOMATIONID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_REPO_AUTOMATION_TASKS, owner, repo, automationId), payload),
                GitHubCreateRepoAutomationTaskResponse.class);
    }
}
