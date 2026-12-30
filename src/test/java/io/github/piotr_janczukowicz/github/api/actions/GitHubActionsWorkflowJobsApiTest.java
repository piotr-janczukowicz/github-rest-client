package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GhesVersion;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;

@UnitTest
class GitHubActionsWorkflowJobsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubActionsWorkflowJobsApi api() {
        return new GitHubActionsWorkflowJobsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubActionsWorkflowJobsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getJobForWorkflowRun_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitHubJob.class, "job.json")));

        final Optional<GitHubJob> result = api().getJobForWorkflowRun("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.job());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/jobs/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getJobForWorkflowRun_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubJob> result = api().getJobForWorkflowRun("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getJobForWorkflowRun_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowJobsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getJobForWorkflowRun(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void downloadJobLogsForWorkflowRun_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(302, null, "Location", "https://github.example.test/files/1"));

        final URI location = api().downloadJobLogsForWorkflowRun("owner", "repo", 3_000_000_000L);

        assertThat(location).hasToString("https://github.example.test/files/1");
    }

    @Test
    void downloadJobLogsForWorkflowRun_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written = api().downloadJobLogsForWorkflowRun("owner", "repo", 3_000_000_000L, out);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).isEqualTo(3L);
            softly.assertThat(out).hasToString("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("*/*");
        });
    }

    @Test
    void downloadJobLogsForWorkflowRun_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory)
            throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written = api().downloadJobLogsForWorkflowRun("owner", "repo", 3_000_000_000L, target);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).hasContent("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("*/*");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void downloadJobLogsForWorkflowRun_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowJobsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.downloadJobLogsForWorkflowRun(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void downloadStepLogsForWorkflowRunJob_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubActionsWorkflowJobsApi oldGhes =
                new GitHubActionsWorkflowJobsApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(
                () -> oldGhes.downloadStepLogsForWorkflowRunJob("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void downloadStepLogsForWorkflowRunJob_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubActionsWorkflowJobsApi oldGhes =
                new GitHubActionsWorkflowJobsApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(
                () -> oldGhes.downloadStepLogsForWorkflowRunJob("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void downloadStepLogsForWorkflowRunJob_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(302, null, "Location", "https://github.example.test/files/1"));

        final URI location = api().downloadStepLogsForWorkflowRunJob("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        assertThat(location).hasToString("https://github.example.test/files/1");
    }

    @Test
    void downloadStepLogsForWorkflowRunJob_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        final long written =
                api().downloadStepLogsForWorkflowRunJob("owner", "repo", 3_000_000_000L, 3_000_000_000L, out);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).isEqualTo(3L);
            softly.assertThat(out).hasToString("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("*/*");
        });
    }

    @Test
    void downloadStepLogsForWorkflowRunJob_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory)
            throws Exception {
        when(transport.stream(any())).thenReturn(HttpStreamResponse.buffered(response(200, "abc")));
        final Path target = directory.resolve("download.bin");

        final Path written =
                api().downloadStepLogsForWorkflowRunJob("owner", "repo", 3_000_000_000L, 3_000_000_000L, target);

        final ArgumentCaptor<HttpRequest> captured = ArgumentCaptor.forClass(HttpRequest.class);
        verify(transport).stream(captured.capture());

        assertSoftly(softly -> {
            softly.assertThat(written).hasContent("abc");
            softly.assertThat(captured.getValue().headers().get("Accept")).contains("*/*");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void downloadStepLogsForWorkflowRunJob_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowJobsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.downloadStepLogsForWorkflowRunJob(value, "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listJobsForWorkflowRunAttempt_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitHubJobs.class, "jobs.json")));

        final GitHubPage<GitHubJob> page =
                api().listJobsForWorkflowRunAttempt("owner", "repo", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.jobs().jobs());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/runs/3000000000/attempts/3000000000/jobs");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listJobsForWorkflowRunAttempt_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitHubJobs.class, "jobs.json")));

        final GitHubPage<GitHubJob> page = api().listJobsForWorkflowRunAttempt(
                        "owner", "repo", 3_000_000_000L, 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.jobs().jobs());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/runs/3000000000/attempts/3000000000/jobs");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listJobsForWorkflowRunAttempt_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsWorkflowJobsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listJobsForWorkflowRunAttempt("owner", "repo", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listJobsForWorkflowRunAttempt_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsWorkflowJobsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(
                () -> api.listJobsForWorkflowRunAttempt("owner", "repo", 3_000_000_000L, 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listJobsForWorkflowRunAttempt_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowJobsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listJobsForWorkflowRunAttempt(value, "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listJobsForWorkflowRun_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitHubJobs.class, "jobs.json")));

        final GitHubPage<GitHubJob> page = api().listJobsForWorkflowRun("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.jobs().jobs());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/runs/3000000000/jobs");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listJobsForWorkflowRun_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitHubJobs.class, "jobs.json")));

        final GitHubPage<GitHubJob> page = api().listJobsForWorkflowRun(
                        "owner", "repo", 3_000_000_000L, ActionsCatalogFixtures.listJobsForWorkflowRunFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.jobs().jobs());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/runs/3000000000/jobs");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("filter", "latest");
        });
    }

    @Test
    void listJobsForWorkflowRun_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitHubJobs.class, "jobs.json")));

        final GitHubPage<GitHubJob> page =
                api().listJobsForWorkflowRun("owner", "repo", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.jobs().jobs());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/runs/3000000000/jobs");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listJobsForWorkflowRun_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitHubJobs.class, "jobs.json")));

        final GitHubPage<GitHubJob> page = api().listJobsForWorkflowRun(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        ActionsCatalogFixtures.listJobsForWorkflowRunFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.jobs().jobs());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/runs/3000000000/jobs");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("filter", "latest");
        });
    }

    @Test
    void listJobsForWorkflowRun_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubActionsWorkflowJobsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listJobsForWorkflowRun("owner", "repo", 3_000_000_000L, (GitHubListJobsForWorkflowRunFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listJobsForWorkflowRun_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsWorkflowJobsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listJobsForWorkflowRun("owner", "repo", 3_000_000_000L, (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listJobsForWorkflowRun_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsWorkflowJobsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listJobsForWorkflowRun("owner", "repo", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listJobsForWorkflowRun_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowJobsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listJobsForWorkflowRun(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
