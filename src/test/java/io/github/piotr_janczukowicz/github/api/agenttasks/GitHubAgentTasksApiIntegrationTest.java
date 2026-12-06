package io.github.piotr_janczukowicz.github.api.agenttasks;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubAgentTasksApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubAgentTasksApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubAgentTasksApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listTasksForRepo_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/agents/repos/owner/repo/tasks",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubListTasksForRepoResponse.class, "list-tasks-for-repo-response.json"))
                        .header("Link", "<" + base + "/agents/repos/owner/repo/tasks?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubListTasksForRepoResponse.class, "list-tasks-for-repo-response.json")));

        final List<GitHubListTasksForRepoTask> items =
                call(api -> api.listTasksForRepo("owner", "repo").all());

        final List<GitHubListTasksForRepoTask> once =
                AgentTasksCatalogFixtures.listTasksForRepoResponse().tasks();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/agents/repos/owner/repo/tasks", 2);
    }

    @Test
    void createTaskInRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/agents/repos/owner/repo/tasks",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCreateTaskInRepoResponse.class, "create-task-in-repo-response.json")));

        final GitHubCreateTaskInRepoResponse result =
                call(api -> api.createTaskInRepo("owner", "repo", AgentTasksCatalogFixtures.createTaskInRepoPayload()));

        assertThat(result).isEqualTo(AgentTasksCatalogFixtures.createTaskInRepoResponse());
        HTTP.verifyRequested(POST, "/agents/repos/owner/repo/tasks");
        HTTP.verifyBody(
                POST,
                "/agents/repos/owner/repo/tasks",
                GitHubApiStubSupport.json(AgentTasksCatalogFixtures.createTaskInRepoPayload()));
        HTTP.verifyHeader(POST, "/agents/repos/owner/repo/tasks", "Content-Type", "application/json");
    }

    @Test
    void createTaskInRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/agents/repos/owner/repo/tasks", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAgentTasksApi, Object> request =
                api -> api.createTaskInRepo("owner", "repo", AgentTasksCatalogFixtures.createTaskInRepoPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/agents/repos/owner/repo/tasks");
    }

    @Test
    void getTaskByRepoAndId_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/agents/repos/owner/repo/tasks/task_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubGetTaskByRepoAndIdResponse.class, "get-task-by-repo-and-id-response.json")));

        final Optional<GitHubGetTaskByRepoAndIdResponse> result =
                call(api -> api.getTaskByRepoAndId("owner", "repo", "task_id"));

        assertThat(result).contains(AgentTasksCatalogFixtures.getTaskByRepoAndIdResponse());
        HTTP.verifyRequested(GET, "/agents/repos/owner/repo/tasks/task_id");
        HTTP.verifyAbsentBody(GET, "/agents/repos/owner/repo/tasks/task_id");
    }

    @Test
    void getTaskByRepoAndId_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/agents/repos/owner/repo/tasks/task_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubGetTaskByRepoAndIdResponse> result =
                call(api -> api.getTaskByRepoAndId("owner", "repo", "task_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/agents/repos/owner/repo/tasks/task_id");
    }

    @Test
    void listTasks_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/agents/tasks",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubListTasksResponse.class, "list-tasks-response.json"))
                        .header("Link", "<" + base + "/agents/tasks?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubListTasksResponse.class, "list-tasks-response.json")));

        final List<GitHubListTasksTask> items = call(api -> api.listTasks().all());

        final List<GitHubListTasksTask> once =
                AgentTasksCatalogFixtures.listTasksResponse().tasks();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/agents/tasks", 2);
    }

    @Test
    void getTaskById_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/agents/tasks/task_id",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubGetTaskByIdResponse.class, "get-task-by-id-response.json")));

        final Optional<GitHubGetTaskByIdResponse> result = call(api -> api.getTaskById("task_id"));

        assertThat(result).contains(AgentTasksCatalogFixtures.getTaskByIdResponse());
        HTTP.verifyRequested(GET, "/agents/tasks/task_id");
        HTTP.verifyAbsentBody(GET, "/agents/tasks/task_id");
    }

    @Test
    void getTaskById_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/agents/tasks/task_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubGetTaskByIdResponse> result = call(api -> api.getTaskById("task_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/agents/tasks/task_id");
    }
}
