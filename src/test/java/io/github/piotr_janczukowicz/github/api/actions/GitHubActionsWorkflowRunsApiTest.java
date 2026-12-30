package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubDeployment;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.HttpStreamResponse;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.ByteArrayOutputStream;
import java.net.URI;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;

@UnitTest
class GitHubActionsWorkflowRunsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubActionsWorkflowRunsApi api() {
        return new GitHubActionsWorkflowRunsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubActionsWorkflowRunsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void reRunJobForWorkflowRun_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().reRunJobForWorkflowRun(
                        "owner", "repo", 3_000_000_000L, ActionsCatalogFixtures.reRunJobForWorkflowRunPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/actions/jobs/3000000000/rerun");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"enable_debug_logging\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void reRunJobForWorkflowRun_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().reRunJobForWorkflowRun(
                        "owner", "repo", 3_000_000_000L, ActionsCatalogFixtures.reRunJobForWorkflowRunPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void reRunJobForWorkflowRun_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.reRunJobForWorkflowRun("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void reRunJobForWorkflowRun_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();
        final GitHubReRunJobForWorkflowRunPayload payload = ActionsCatalogFixtures.reRunJobForWorkflowRunPayload();

        final Throwable thrown =
                catchThrowable(() -> api.reRunJobForWorkflowRun(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void reRunJobForWorkflowRunWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().reRunJobForWorkflowRun("owner", "repo", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/actions/jobs/3000000000/rerun");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void reRunJobForWorkflowRunWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().reRunJobForWorkflowRun("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void reRunJobForWorkflowRunWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.reRunJobForWorkflowRun(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkflowRunsForRepo_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubWorkflowRuns.class, "workflow-runs.json")));

        final GitHubPage<GitHubWorkflowRun> page = api().listWorkflowRunsForRepo("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.workflowRuns().workflowRuns());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/actions/runs");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listWorkflowRunsForRepo_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubWorkflowRuns.class, "workflow-runs.json")));

        final GitHubPage<GitHubWorkflowRun> page =
                api().listWorkflowRunsForRepo("owner", "repo", ActionsCatalogFixtures.listWorkflowRunsForRepoFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.workflowRuns().workflowRuns());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/actions/runs");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("actor", "actor");
        });
    }

    @Test
    void listWorkflowRunsForRepo_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubWorkflowRuns.class, "workflow-runs.json")));

        final GitHubPage<GitHubWorkflowRun> page =
                api().listWorkflowRunsForRepo("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.workflowRuns().workflowRuns());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/actions/runs");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listWorkflowRunsForRepo_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubWorkflowRuns.class, "workflow-runs.json")));

        final GitHubPage<GitHubWorkflowRun> page = api().listWorkflowRunsForRepo(
                        "owner",
                        "repo",
                        ActionsCatalogFixtures.listWorkflowRunsForRepoFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.workflowRuns().workflowRuns());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/actions/runs");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("actor", "actor");
        });
    }

    @Test
    void listWorkflowRunsForRepo_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listWorkflowRunsForRepo("owner", "repo", (GitHubListWorkflowRunsForRepoFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkflowRunsForRepo_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listWorkflowRunsForRepo("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkflowRunsForRepo_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listWorkflowRunsForRepo("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listWorkflowRunsForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkflowRunsForRepo(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getWorkflowRun_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubWorkflowRun.class, "workflow-run.json")));

        final Optional<GitHubWorkflowRun> result = api().getWorkflowRun("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.workflowRun());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/runs/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getWorkflowRun_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubWorkflowRun> result = api().getWorkflowRun("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void getWorkflowRun_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubWorkflowRun.class, "workflow-run.json")));

        api().getWorkflowRun("owner", "repo", 3_000_000_000L, ActionsCatalogFixtures.getWorkflowRunFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("exclude_pull_requests", "true");
    }

    @Test
    void getWorkflowRun_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getWorkflowRun("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getWorkflowRun_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getWorkflowRun(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteWorkflowRun_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteWorkflowRun("owner", "repo", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/actions/runs/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteWorkflowRun_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteWorkflowRun("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteWorkflowRun_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteWorkflowRun(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getReviewsForRun_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubEnvironmentApprovals.class, "environment-approvals.json")
                                + "]"));

        final List<GitHubEnvironmentApprovals> result = api().getReviewsForRun("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(ActionsCatalogFixtures.environmentApprovals());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/runs/3000000000/approvals");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getReviewsForRun_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getReviewsForRun(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void approveWorkflowRun_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsWorkflowRunsApi otherFlavor =
                new GitHubActionsWorkflowRunsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.approveWorkflowRun("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void approveWorkflowRun_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsWorkflowRunsApi otherFlavor =
                new GitHubActionsWorkflowRunsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.approveWorkflowRun("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void approveWorkflowRun_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().approveWorkflowRun("owner", "repo", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/actions/runs/3000000000/approve");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void approveWorkflowRun_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().approveWorkflowRun("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void approveWorkflowRun_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.approveWorkflowRun(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getWorkflowRunAttempt_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubWorkflowRun.class, "workflow-run.json")));

        final Optional<GitHubWorkflowRun> result =
                api().getWorkflowRunAttempt("owner", "repo", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.workflowRun());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/runs/3000000000/attempts/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getWorkflowRunAttempt_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubWorkflowRun> result =
                api().getWorkflowRunAttempt("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void getWorkflowRunAttempt_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubWorkflowRun.class, "workflow-run.json")));

        api().getWorkflowRunAttempt(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        3_000_000_000L,
                        ActionsCatalogFixtures.getWorkflowRunAttemptFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("exclude_pull_requests", "true");
    }

    @Test
    void getWorkflowRunAttempt_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getWorkflowRunAttempt("owner", "repo", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getWorkflowRunAttempt_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getWorkflowRunAttempt(value, "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void downloadWorkflowRunAttemptLogs_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(302, null, "Location", "https://github.example.test/files/1"));

        final URI location = api().downloadWorkflowRunAttemptLogs("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        assertThat(location).hasToString("https://github.example.test/files/1");
    }

    @Test
    void downloadWorkflowRunAttemptLogs_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written = api().downloadWorkflowRunAttemptLogs("owner", "repo", 3_000_000_000L, 3_000_000_000L, out);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).isEqualTo(3L);
            softly.assertThat(out).hasToString("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("*/*");
        });
    }

    @Test
    void downloadWorkflowRunAttemptLogs_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory)
            throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written =
                api().downloadWorkflowRunAttemptLogs("owner", "repo", 3_000_000_000L, 3_000_000_000L, target);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).hasContent("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("*/*");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void downloadWorkflowRunAttemptLogs_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.downloadWorkflowRunAttemptLogs(value, "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void cancelWorkflowRun_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().cancelWorkflowRun("owner", "repo", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/actions/runs/3000000000/cancel");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void cancelWorkflowRun_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().cancelWorkflowRun("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void cancelWorkflowRun_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.cancelWorkflowRun(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void reviewCustomGatesForRun_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().reviewCustomGatesForRun(
                        "owner", "repo", 3_000_000_000L, ActionsCatalogFixtures.reviewCustomGatesForRunPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/actions/runs/3000000000/deployment_protection_rule");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"environment_name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void reviewCustomGatesForRun_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().reviewCustomGatesForRun(
                        "owner", "repo", 3_000_000_000L, ActionsCatalogFixtures.reviewCustomGatesForRunPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void reviewCustomGatesForRun_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.reviewCustomGatesForRun("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void reviewCustomGatesForRun_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();
        final GitHubReviewCustomGatesForRunPayload payload = ActionsCatalogFixtures.reviewCustomGatesForRunPayload();

        final Throwable thrown =
                catchThrowable(() -> api.reviewCustomGatesForRun(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void forceCancelWorkflowRun_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().forceCancelWorkflowRun("owner", "repo", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/actions/runs/3000000000/force-cancel");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void forceCancelWorkflowRun_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().forceCancelWorkflowRun("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void forceCancelWorkflowRun_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.forceCancelWorkflowRun(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void downloadWorkflowRunLogs_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(302, null, "Location", "https://github.example.test/files/1"));

        final URI location = api().downloadWorkflowRunLogs("owner", "repo", 3_000_000_000L);

        assertThat(location).hasToString("https://github.example.test/files/1");
    }

    @Test
    void downloadWorkflowRunLogs_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written = api().downloadWorkflowRunLogs("owner", "repo", 3_000_000_000L, out);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).isEqualTo(3L);
            softly.assertThat(out).hasToString("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("*/*");
        });
    }

    @Test
    void downloadWorkflowRunLogs_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory)
            throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written = api().downloadWorkflowRunLogs("owner", "repo", 3_000_000_000L, target);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).hasContent("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("*/*");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void downloadWorkflowRunLogs_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.downloadWorkflowRunLogs(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteWorkflowRunLogs_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteWorkflowRunLogs("owner", "repo", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/actions/runs/3000000000/logs");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteWorkflowRunLogs_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteWorkflowRunLogs("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteWorkflowRunLogs_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteWorkflowRunLogs(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPendingDeploymentsForRun_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubPendingDeployment.class, "pending-deployment.json") + "]"));

        final List<GitHubPendingDeployment> result = api().getPendingDeploymentsForRun("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(ActionsCatalogFixtures.pendingDeployment());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/runs/3000000000/pending_deployments");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPendingDeploymentsForRun_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPendingDeploymentsForRun(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void reviewPendingDeploymentsForRun_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubDeployment.class, "deployment.json") + "]"));

        final List<GitHubDeployment> result = api().reviewPendingDeploymentsForRun(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        ActionsCatalogFixtures.reviewPendingDeploymentsForRunPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.deployment());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/actions/runs/3000000000/pending_deployments");
        });
    }

    @Test
    void reviewPendingDeploymentsForRun_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.reviewPendingDeploymentsForRun("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void reviewPendingDeploymentsForRun_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();
        final GitHubReviewPendingDeploymentsForRunPayload payload =
                ActionsCatalogFixtures.reviewPendingDeploymentsForRunPayload();

        final Throwable thrown =
                catchThrowable(() -> api.reviewPendingDeploymentsForRun(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void reRunWorkflow_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().reRunWorkflow("owner", "repo", 3_000_000_000L, ActionsCatalogFixtures.reRunWorkflowPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/actions/runs/3000000000/rerun");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"enable_debug_logging\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void reRunWorkflow_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().reRunWorkflow("owner", "repo", 3_000_000_000L, ActionsCatalogFixtures.reRunWorkflowPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void reRunWorkflow_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.reRunWorkflow("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void reRunWorkflow_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();
        final GitHubReRunWorkflowPayload payload = ActionsCatalogFixtures.reRunWorkflowPayload();

        final Throwable thrown = catchThrowable(() -> api.reRunWorkflow(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void reRunWorkflowWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().reRunWorkflow("owner", "repo", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/actions/runs/3000000000/rerun");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void reRunWorkflowWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().reRunWorkflow("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void reRunWorkflowWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.reRunWorkflow(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void reRunWorkflowFailedJobs_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().reRunWorkflowFailedJobs(
                        "owner", "repo", 3_000_000_000L, ActionsCatalogFixtures.reRunWorkflowFailedJobsPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/actions/runs/3000000000/rerun-failed-jobs");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"enable_debug_logging\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void reRunWorkflowFailedJobs_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().reRunWorkflowFailedJobs(
                        "owner", "repo", 3_000_000_000L, ActionsCatalogFixtures.reRunWorkflowFailedJobsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void reRunWorkflowFailedJobs_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.reRunWorkflowFailedJobs("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void reRunWorkflowFailedJobs_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();
        final GitHubReRunWorkflowFailedJobsPayload payload = ActionsCatalogFixtures.reRunWorkflowFailedJobsPayload();

        final Throwable thrown =
                catchThrowable(() -> api.reRunWorkflowFailedJobs(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void reRunWorkflowFailedJobsWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().reRunWorkflowFailedJobs("owner", "repo", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/actions/runs/3000000000/rerun-failed-jobs");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void reRunWorkflowFailedJobsWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().reRunWorkflowFailedJobs("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void reRunWorkflowFailedJobsWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.reRunWorkflowFailedJobs(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getWorkflowRunUsage_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsWorkflowRunsApi otherFlavor =
                new GitHubActionsWorkflowRunsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getWorkflowRunUsage("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getWorkflowRunUsage_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsWorkflowRunsApi otherFlavor =
                new GitHubActionsWorkflowRunsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getWorkflowRunUsage("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getWorkflowRunUsage_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubWorkflowRunUsage.class, "workflow-run-usage.json")));

        final Optional<GitHubWorkflowRunUsage> result = api().getWorkflowRunUsage("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.workflowRunUsage());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/runs/3000000000/timing");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getWorkflowRunUsage_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubWorkflowRunUsage> result = api().getWorkflowRunUsage("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getWorkflowRunUsage_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getWorkflowRunUsage(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkflowRuns_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubWorkflowRuns.class, "workflow-runs.json")));

        final GitHubPage<GitHubWorkflowRun> page = api().listWorkflowRuns("owner", "repo", "workflow_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.workflowRuns().workflowRuns());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/workflows/workflow_id/runs");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listWorkflowRuns_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubWorkflowRuns.class, "workflow-runs.json")));

        final GitHubPage<GitHubWorkflowRun> page =
                api().listWorkflowRuns("owner", "repo", "workflow_id", ActionsCatalogFixtures.listWorkflowRunsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.workflowRuns().workflowRuns());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/workflows/workflow_id/runs");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("actor", "actor");
        });
    }

    @Test
    void listWorkflowRuns_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubWorkflowRuns.class, "workflow-runs.json")));

        final GitHubPage<GitHubWorkflowRun> page =
                api().listWorkflowRuns("owner", "repo", "workflow_id", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.workflowRuns().workflowRuns());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/workflows/workflow_id/runs");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listWorkflowRuns_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubWorkflowRuns.class, "workflow-runs.json")));

        final GitHubPage<GitHubWorkflowRun> page = api().listWorkflowRuns(
                        "owner",
                        "repo",
                        "workflow_id",
                        ActionsCatalogFixtures.listWorkflowRunsFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.workflowRuns().workflowRuns());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/workflows/workflow_id/runs");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("actor", "actor");
        });
    }

    @Test
    void listWorkflowRuns_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listWorkflowRuns("owner", "repo", "workflow_id", (GitHubListWorkflowRunsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkflowRuns_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listWorkflowRuns("owner", "repo", "workflow_id", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listWorkflowRuns_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listWorkflowRuns("owner", "repo", "workflow_id", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listWorkflowRuns_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowRunsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listWorkflowRuns(value, "repo", "workflow_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
