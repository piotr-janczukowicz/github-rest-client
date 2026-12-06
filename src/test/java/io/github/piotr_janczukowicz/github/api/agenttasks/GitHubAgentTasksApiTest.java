package io.github.piotr_janczukowicz.github.api.agenttasks;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubAgentTasksApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubAgentTasksApi api() {
        return new GitHubAgentTasksApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubAgentTasksApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listTasksForRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentTasksApi otherFlavor =
                new GitHubAgentTasksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listTasksForRepo("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listTasksForRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentTasksApi otherFlavor =
                new GitHubAgentTasksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listTasksForRepo("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listTasksForRepo_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListTasksForRepoResponse.class, "list-tasks-for-repo-response.json")));

        final GitHubPage<GitHubListTasksForRepoTask> page = api().listTasksForRepo("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            AgentTasksCatalogFixtures.listTasksForRepoResponse().tasks());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /agents/repos/owner/repo/tasks");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listTasksForRepo_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListTasksForRepoResponse.class, "list-tasks-for-repo-response.json")));

        final GitHubPage<GitHubListTasksForRepoTask> page =
                api().listTasksForRepo("owner", "repo", AgentTasksCatalogFixtures.listTasksForRepoFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            AgentTasksCatalogFixtures.listTasksForRepoResponse().tasks());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /agents/repos/owner/repo/tasks");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "updated_at");
        });
    }

    @Test
    void listTasksForRepo_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListTasksForRepoResponse.class, "list-tasks-for-repo-response.json")));

        final GitHubPage<GitHubListTasksForRepoTask> page =
                api().listTasksForRepo("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            AgentTasksCatalogFixtures.listTasksForRepoResponse().tasks());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /agents/repos/owner/repo/tasks");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listTasksForRepo_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListTasksForRepoResponse.class, "list-tasks-for-repo-response.json")));

        final GitHubPage<GitHubListTasksForRepoTask> page = api().listTasksForRepo(
                        "owner",
                        "repo",
                        AgentTasksCatalogFixtures.listTasksForRepoFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            AgentTasksCatalogFixtures.listTasksForRepoResponse().tasks());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /agents/repos/owner/repo/tasks");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "updated_at");
        });
    }

    @Test
    void listTasksForRepo_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubAgentTasksApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listTasksForRepo("owner", "repo", (GitHubListTasksForRepoFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listTasksForRepo_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubAgentTasksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listTasksForRepo("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listTasksForRepo_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubAgentTasksApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listTasksForRepo("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listTasksForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentTasksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listTasksForRepo(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createTaskInRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentTasksApi otherFlavor =
                new GitHubAgentTasksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.createTaskInRepo("owner", "repo", AgentTasksCatalogFixtures.createTaskInRepoPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createTaskInRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentTasksApi otherFlavor =
                new GitHubAgentTasksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.createTaskInRepo("owner", "repo", AgentTasksCatalogFixtures.createTaskInRepoPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createTaskInRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCreateTaskInRepoResponse.class, "create-task-in-repo-response.json")));

        final GitHubCreateTaskInRepoResponse result =
                api().createTaskInRepo("owner", "repo", AgentTasksCatalogFixtures.createTaskInRepoPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(AgentTasksCatalogFixtures.createTaskInRepoResponse());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /agents/repos/owner/repo/tasks");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"prompt\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createTaskInRepo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createTaskInRepo("owner", "repo", AgentTasksCatalogFixtures.createTaskInRepoPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createTaskInRepo_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubAgentTasksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createTaskInRepo("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createTaskInRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentTasksApi api = api();
        final GitHubCreateTaskInRepoPayload payload = AgentTasksCatalogFixtures.createTaskInRepoPayload();

        final Throwable thrown = catchThrowable(() -> api.createTaskInRepo(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getTaskByRepoAndId_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentTasksApi otherFlavor =
                new GitHubAgentTasksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getTaskByRepoAndId("owner", "repo", "task_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getTaskByRepoAndId_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentTasksApi otherFlavor =
                new GitHubAgentTasksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getTaskByRepoAndId("owner", "repo", "task_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getTaskByRepoAndId_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubGetTaskByRepoAndIdResponse.class, "get-task-by-repo-and-id-response.json")));

        final Optional<GitHubGetTaskByRepoAndIdResponse> result = api().getTaskByRepoAndId("owner", "repo", "task_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(AgentTasksCatalogFixtures.getTaskByRepoAndIdResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /agents/repos/owner/repo/tasks/task_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getTaskByRepoAndId_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGetTaskByRepoAndIdResponse> result = api().getTaskByRepoAndId("owner", "repo", "task_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getTaskByRepoAndId_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentTasksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getTaskByRepoAndId(value, "repo", "task_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listTasks_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentTasksApi otherFlavor =
                new GitHubAgentTasksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::listTasks);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listTasks_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentTasksApi otherFlavor =
                new GitHubAgentTasksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::listTasks);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listTasks_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubListTasksResponse.class, "list-tasks-response.json")));

        final GitHubPage<GitHubListTasksTask> page = api().listTasks();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            AgentTasksCatalogFixtures.listTasksResponse().tasks());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /agents/tasks");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listTasks_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubListTasksResponse.class, "list-tasks-response.json")));

        final GitHubPage<GitHubListTasksTask> page = api().listTasks(AgentTasksCatalogFixtures.listTasksFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            AgentTasksCatalogFixtures.listTasksResponse().tasks());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /agents/tasks");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "updated_at");
        });
    }

    @Test
    void listTasks_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubListTasksResponse.class, "list-tasks-response.json")));

        final GitHubPage<GitHubListTasksTask> page = api().listTasks(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            AgentTasksCatalogFixtures.listTasksResponse().tasks());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /agents/tasks");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listTasks_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubListTasksResponse.class, "list-tasks-response.json")));

        final GitHubPage<GitHubListTasksTask> page =
                api().listTasks(AgentTasksCatalogFixtures.listTasksFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            AgentTasksCatalogFixtures.listTasksResponse().tasks());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /agents/tasks");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "updated_at");
        });
    }

    @Test
    void listTasks_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubAgentTasksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listTasks((GitHubListTasksFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listTasks_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubAgentTasksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listTasks((GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listTasks_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubAgentTasksApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listTasks(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getTaskById_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentTasksApi otherFlavor =
                new GitHubAgentTasksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getTaskById("task_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getTaskById_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentTasksApi otherFlavor =
                new GitHubAgentTasksApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getTaskById("task_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getTaskById_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubGetTaskByIdResponse.class, "get-task-by-id-response.json")));

        final Optional<GitHubGetTaskByIdResponse> result = api().getTaskById("task_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(AgentTasksCatalogFixtures.getTaskByIdResponse());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /agents/tasks/task_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getTaskById_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGetTaskByIdResponse> result = api().getTaskById("task_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getTaskById_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentTasksApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getTaskById(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("taskId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
