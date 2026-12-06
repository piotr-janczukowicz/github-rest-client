package io.github.piotr_janczukowicz.github.api.issues;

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
class GitHubIssuesArtifactsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubIssuesArtifactsApi api() {
        return new GitHubIssuesArtifactsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubIssuesArtifactsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listIssueArtifacts_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubIssuesArtifactsApi otherFlavor =
                new GitHubIssuesArtifactsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listIssueArtifacts("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listIssueArtifacts_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubIssuesArtifactsApi otherFlavor =
                new GitHubIssuesArtifactsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listIssueArtifacts("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listIssueArtifacts_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubIssueArtifact.class, "issue-artifact.json") + "]"));

        final GitHubPage<GitHubIssueArtifact> page = api().listIssueArtifacts("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(IssuesCatalogFixtures.issueArtifact());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/issues/3000000000/artifacts");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listIssueArtifacts_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubIssueArtifact.class, "issue-artifact.json") + "]"));

        final GitHubPage<GitHubIssueArtifact> page = api().listIssueArtifacts(
                        "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.listIssueArtifactsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(IssuesCatalogFixtures.issueArtifact());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/issues/3000000000/artifacts");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("type", "generic");
        });
    }

    @Test
    void listIssueArtifacts_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubIssueArtifact.class, "issue-artifact.json") + "]"));

        final GitHubPage<GitHubIssueArtifact> page =
                api().listIssueArtifacts("owner", "repo", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(IssuesCatalogFixtures.issueArtifact());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/issues/3000000000/artifacts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listIssueArtifacts_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubIssueArtifact.class, "issue-artifact.json") + "]"));

        final GitHubPage<GitHubIssueArtifact> page = api().listIssueArtifacts(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        IssuesCatalogFixtures.listIssueArtifactsFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(IssuesCatalogFixtures.issueArtifact());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/issues/3000000000/artifacts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("type", "generic");
        });
    }

    @Test
    void listIssueArtifacts_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubIssuesArtifactsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listIssueArtifacts("owner", "repo", 3_000_000_000L, (GitHubListIssueArtifactsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listIssueArtifacts_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubIssuesArtifactsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listIssueArtifacts("owner", "repo", 3_000_000_000L, (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listIssueArtifacts_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubIssuesArtifactsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listIssueArtifacts("owner", "repo", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listIssueArtifacts_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubIssuesArtifactsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listIssueArtifacts(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createIssueArtifact_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubIssuesArtifactsApi otherFlavor =
                new GitHubIssuesArtifactsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createIssueArtifact(
                "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.createIssueArtifactPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createIssueArtifact_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubIssuesArtifactsApi otherFlavor =
                new GitHubIssuesArtifactsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createIssueArtifact(
                "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.createIssueArtifactPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createIssueArtifact_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubIssueArtifact.class, "issue-artifact.json")));

        final GitHubIssueArtifact result = api().createIssueArtifact(
                        "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.createIssueArtifactPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(IssuesCatalogFixtures.issueArtifact());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/issues/3000000000/artifacts");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createIssueArtifact_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createIssueArtifact(
                        "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.createIssueArtifactPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createIssueArtifact_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubIssuesArtifactsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createIssueArtifact("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createIssueArtifact_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubIssuesArtifactsApi api = api();
        final GitHubCreateIssueArtifactPayload payload = IssuesCatalogFixtures.createIssueArtifactPayload();

        final Throwable thrown = catchThrowable(() -> api.createIssueArtifact(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getIssueArtifact_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubIssuesArtifactsApi otherFlavor =
                new GitHubIssuesArtifactsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getIssueArtifact("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getIssueArtifact_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubIssuesArtifactsApi otherFlavor =
                new GitHubIssuesArtifactsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getIssueArtifact("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getIssueArtifact_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubGetIssueArtifactResponse.class, "issue-artifact.json")));

        final Optional<GitHubGetIssueArtifactResponse> result =
                api().getIssueArtifact("owner", "repo", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(IssuesCatalogFixtures.issueArtifact());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/issues/3000000000/artifacts/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getIssueArtifact_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGetIssueArtifactResponse> result =
                api().getIssueArtifact("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void getIssueArtifact_shouldSendThePageRequest_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubGetIssueArtifactResponse.class, "issue-artifact.json")));

        api().getIssueArtifact("owner", "repo", 3_000_000_000L, 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("page", "2");
    }

    @Test
    void getIssueArtifact_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubIssuesArtifactsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getIssueArtifact("owner", "repo", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getIssueArtifact_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubIssuesArtifactsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.getIssueArtifact("owner", "repo", 3_000_000_000L, 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getIssueArtifact_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubIssuesArtifactsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getIssueArtifact(value, "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateIssueArtifact_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubIssuesArtifactsApi otherFlavor =
                new GitHubIssuesArtifactsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateIssueArtifact(
                "owner", "repo", 3_000_000_000L, 3_000_000_000L, IssuesCatalogFixtures.updateIssueArtifactPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateIssueArtifact_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubIssuesArtifactsApi otherFlavor =
                new GitHubIssuesArtifactsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateIssueArtifact(
                "owner", "repo", 3_000_000_000L, 3_000_000_000L, IssuesCatalogFixtures.updateIssueArtifactPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateIssueArtifact_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubIssueArtifact.class, "issue-artifact.json")));

        final GitHubIssueArtifact result = api().updateIssueArtifact(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        3_000_000_000L,
                        IssuesCatalogFixtures.updateIssueArtifactPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(IssuesCatalogFixtures.issueArtifact());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/issues/3000000000/artifacts/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateIssueArtifact_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateIssueArtifact(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        3_000_000_000L,
                        IssuesCatalogFixtures.updateIssueArtifactPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateIssueArtifact_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubIssuesArtifactsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateIssueArtifact("owner", "repo", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateIssueArtifact_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubIssuesArtifactsApi api = api();
        final GitHubUpdateIssueArtifactPayload payload = IssuesCatalogFixtures.updateIssueArtifactPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateIssueArtifact(value, "repo", 3_000_000_000L, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteIssueArtifact_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubIssuesArtifactsApi otherFlavor =
                new GitHubIssuesArtifactsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteIssueArtifact("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteIssueArtifact_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubIssuesArtifactsApi otherFlavor =
                new GitHubIssuesArtifactsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteIssueArtifact("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteIssueArtifact_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteIssueArtifact("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/issues/3000000000/artifacts/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteIssueArtifact_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteIssueArtifact("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteIssueArtifact_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubIssuesArtifactsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteIssueArtifact(value, "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
