package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssue;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubIssuesIssueDependenciesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubIssuesIssueDependenciesApi api() {
        return new GitHubIssuesIssueDependenciesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubIssuesIssueDependenciesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listDependenciesBlockedBy_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubIssue.class, "issue.json") + "]"));

        final GitHubPage<GitHubIssue> page = api().listDependenciesBlockedBy("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.issue());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/issues/3000000000/dependencies/blocked_by");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listDependenciesBlockedBy_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubIssue.class, "issue.json") + "]"));

        final GitHubPage<GitHubIssue> page =
                api().listDependenciesBlockedBy("owner", "repo", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.issue());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/issues/3000000000/dependencies/blocked_by");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listDependenciesBlockedBy_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubIssuesIssueDependenciesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listDependenciesBlockedBy("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDependenciesBlockedBy_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubIssuesIssueDependenciesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listDependenciesBlockedBy("owner", "repo", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("unsupported pagination request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listDependenciesBlockedBy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubIssuesIssueDependenciesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listDependenciesBlockedBy(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addBlockedByDependency_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitHubIssue.class, "issue.json")));

        final GitHubIssue result = api().addBlockedByDependency(
                        "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.addBlockedByDependencyPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.issue());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/issues/3000000000/dependencies/blocked_by");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"issue_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void addBlockedByDependency_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().addBlockedByDependency(
                        "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.addBlockedByDependencyPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void addBlockedByDependency_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubIssuesIssueDependenciesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.addBlockedByDependency("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addBlockedByDependency_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubIssuesIssueDependenciesApi api = api();
        final GitHubAddBlockedByDependencyPayload payload = IssuesCatalogFixtures.addBlockedByDependencyPayload();

        final Throwable thrown =
                catchThrowable(() -> api.addBlockedByDependency(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeDependencyBlockedBy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitHubIssue.class, "issue.json")));

        final GitHubIssue result = api().removeDependencyBlockedBy("owner", "repo", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.issue());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/issues/3000000000/dependencies/blocked_by/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeDependencyBlockedBy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().removeDependencyBlockedBy("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeDependencyBlockedBy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubIssuesIssueDependenciesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.removeDependencyBlockedBy(value, "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDependenciesBlocking_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubIssue.class, "issue.json") + "]"));

        final GitHubPage<GitHubIssue> page = api().listDependenciesBlocking("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.issue());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/issues/3000000000/dependencies/blocking");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listDependenciesBlocking_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubIssue.class, "issue.json") + "]"));

        final GitHubPage<GitHubIssue> page =
                api().listDependenciesBlocking("owner", "repo", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.issue());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/issues/3000000000/dependencies/blocking");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listDependenciesBlocking_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubIssuesIssueDependenciesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listDependenciesBlocking("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDependenciesBlocking_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubIssuesIssueDependenciesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listDependenciesBlocking("owner", "repo", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("unsupported pagination request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listDependenciesBlocking_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubIssuesIssueDependenciesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listDependenciesBlocking(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
