package io.github.piotr_janczukowicz.github.api.agenttasks;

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
import io.github.piotr_janczukowicz.github.pagination.GitHubTaskCounts;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;
import java.util.Set;

public final class GitHubAgentTasksApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_TASKS_FOR_REPO = PathTemplate.of("/agents/repos/{owner}/{repo}/tasks");
    private static final PathTemplate GET_TASK_BY_REPO_AND_ID =
            PathTemplate.of("/agents/repos/{owner}/{repo}/tasks/{task_id}");
    private static final PathTemplate LIST_TASKS = PathTemplate.of("/agents/tasks");
    private static final PathTemplate GET_TASK_BY_ID = PathTemplate.of("/agents/tasks/{task_id}");
    private static final GitHubListSpec<GitHubListTasksForRepoTask> LIST_TASKS_FOR_REPO_RESPONSE_SPEC =
            GitHubListSpec.wrappedTask(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubListTasksForRepoResponse.class,
                    GitHubListTasksForRepoResponse::tasks,
                    w -> new GitHubTaskCounts(w.totalActiveCount(), w.totalArchivedCount()));
    private static final GitHubListSpec<GitHubListTasksTask> LIST_TASKS_RESPONSE_SPEC = GitHubListSpec.wrappedTask(
            Set.of(GitHubPageRequestKind.PAGE),
            GitHubListTasksResponse.class,
            GitHubListTasksResponse::tasks,
            w -> new GitHubTaskCounts(w.totalActiveCount(), w.totalArchivedCount()));

    public GitHubAgentTasksApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List tasks for repo ({@code GET /agents/repos/{owner}/{repo}/tasks}).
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
    public GitHubPage<GitHubListTasksForRepoTask> listTasksForRepo(final String owner, final String repo)
            throws IOException {
        return listTasksForRepo(owner, repo, GitHubListTasksForRepoFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List tasks for repo ({@code GET /agents/repos/{owner}/{repo}/tasks}).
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
    public GitHubPage<GitHubListTasksForRepoTask> listTasksForRepo(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listTasksForRepo(owner, repo, GitHubListTasksForRepoFilter.empty(), request);
    }

    /**
     * List tasks for repo ({@code GET /agents/repos/{owner}/{repo}/tasks}).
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
    public GitHubPage<GitHubListTasksForRepoTask> listTasksForRepo(
            final String owner, final String repo, final GitHubListTasksForRepoFilter filter) throws IOException {
        return listTasksForRepo(owner, repo, filter, GitHubPageRequest.byPage());
    }

    /**
     * List tasks for repo ({@code GET /agents/repos/{owner}/{repo}/tasks}).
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
    public GitHubPage<GitHubListTasksForRepoTask> listTasksForRepo(
            final String owner,
            final String repo,
            final GitHubListTasksForRepoFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("agent-tasks/list-tasks-for-repo", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return listValues(
                LIST_TASKS_FOR_REPO, filter.toQueryValues(), request, LIST_TASKS_FOR_REPO_RESPONSE_SPEC, owner, repo);
    }

    /**
     * Create task in repo ({@code POST /agents/repos/{owner}/{repo}/tasks}).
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
    public GitHubCreateTaskInRepoResponse createTaskInRepo(
            final String owner, final String repo, final GitHubCreateTaskInRepoPayload payload) throws IOException {
        requireFlavor("agent-tasks/create-task-in-repo", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(LIST_TASKS_FOR_REPO, owner, repo), payload), GitHubCreateTaskInRepoResponse.class);
    }

    /**
     * Get task by repo and id ({@code GET /agents/repos/{owner}/{repo}/tasks/{task_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param taskId the task id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code taskId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubGetTaskByRepoAndIdResponse> getTaskByRepoAndId(
            final String owner, final String repo, final String taskId) throws IOException {
        requireFlavor("agent-tasks/get-task-by-repo-and-id", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(taskId, "taskId");
        return caller.find(get(GET_TASK_BY_REPO_AND_ID, owner, repo, taskId), GitHubGetTaskByRepoAndIdResponse.class);
    }

    /**
     * List tasks ({@code GET /agents/tasks}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubListTasksTask> listTasks() throws IOException {
        return listTasks(GitHubListTasksFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List tasks ({@code GET /agents/tasks}).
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
    public GitHubPage<GitHubListTasksTask> listTasks(final GitHubPageRequest request) throws IOException {
        return listTasks(GitHubListTasksFilter.empty(), request);
    }

    /**
     * List tasks ({@code GET /agents/tasks}).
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
    public GitHubPage<GitHubListTasksTask> listTasks(final GitHubListTasksFilter filter) throws IOException {
        return listTasks(filter, GitHubPageRequest.byPage());
    }

    /**
     * List tasks ({@code GET /agents/tasks}).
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
    public GitHubPage<GitHubListTasksTask> listTasks(
            final GitHubListTasksFilter filter, final GitHubPageRequest request) throws IOException {
        requireFlavor("agent-tasks/list-tasks", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(LIST_TASKS, filter.toQueryParameters(), request, LIST_TASKS_RESPONSE_SPEC);
    }

    /**
     * Get task by id ({@code GET /agents/tasks/{task_id}}).
     *
     * @param taskId the task id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code taskId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubGetTaskByIdResponse> getTaskById(final String taskId) throws IOException {
        requireFlavor("agent-tasks/get-task-by-id", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(taskId, "taskId");
        return caller.find(get(GET_TASK_BY_ID, taskId), GitHubGetTaskByIdResponse.class);
    }
}
