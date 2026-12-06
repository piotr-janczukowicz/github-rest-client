package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssue;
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
class GitHubIssuesSubIssuesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubIssuesSubIssuesApi api() {
        return new GitHubIssuesSubIssuesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubIssuesSubIssuesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getParent_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubIssuesSubIssuesApi otherFlavor =
                new GitHubIssuesSubIssuesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getParent("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getParent_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubIssuesSubIssuesApi otherFlavor =
                new GitHubIssuesSubIssuesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getParent("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getParent_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitHubIssue.class, "issue.json")));

        final Optional<GitHubIssue> result = api().getParent("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.issue());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/issues/3000000000/parent");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getParent_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubIssue> result = api().getParent("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getParent_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubIssuesSubIssuesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getParent(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeSubIssue_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubIssuesSubIssuesApi otherFlavor =
                new GitHubIssuesSubIssuesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removeSubIssue(
                "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.removeSubIssuePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void removeSubIssue_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubIssuesSubIssuesApi otherFlavor =
                new GitHubIssuesSubIssuesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removeSubIssue(
                "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.removeSubIssuePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void removeSubIssue_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitHubIssue.class, "issue.json")));

        final GitHubIssue result =
                api().removeSubIssue("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.removeSubIssuePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.issue());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/issues/3000000000/sub_issue");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"sub_issue_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void removeSubIssue_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().removeSubIssue("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.removeSubIssuePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void removeSubIssue_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubIssuesSubIssuesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.removeSubIssue("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeSubIssue_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubIssuesSubIssuesApi api = api();
        final GitHubRemoveSubIssuePayload payload = IssuesCatalogFixtures.removeSubIssuePayload();

        final Throwable thrown = catchThrowable(() -> api.removeSubIssue(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSubIssues_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubIssuesSubIssuesApi otherFlavor =
                new GitHubIssuesSubIssuesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listSubIssues("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listSubIssues_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubIssuesSubIssuesApi otherFlavor =
                new GitHubIssuesSubIssuesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listSubIssues("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listSubIssues_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubIssue.class, "issue.json") + "]"));

        final GitHubPage<GitHubIssue> page = api().listSubIssues("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.issue());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/issues/3000000000/sub_issues");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listSubIssues_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubIssue.class, "issue.json") + "]"));

        final GitHubPage<GitHubIssue> page =
                api().listSubIssues("owner", "repo", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.issue());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/issues/3000000000/sub_issues");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listSubIssues_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubIssuesSubIssuesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSubIssues("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSubIssues_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubIssuesSubIssuesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listSubIssues("owner", "repo", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listSubIssues_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubIssuesSubIssuesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSubIssues(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addSubIssue_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubIssuesSubIssuesApi otherFlavor =
                new GitHubIssuesSubIssuesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.addSubIssue("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.addSubIssuePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void addSubIssue_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubIssuesSubIssuesApi otherFlavor =
                new GitHubIssuesSubIssuesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.addSubIssue("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.addSubIssuePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void addSubIssue_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitHubIssue.class, "issue.json")));

        final GitHubIssue result =
                api().addSubIssue("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.addSubIssuePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.issue());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/issues/3000000000/sub_issues");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"sub_issue_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void addSubIssue_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().addSubIssue("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.addSubIssuePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void addSubIssue_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubIssuesSubIssuesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.addSubIssue("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addSubIssue_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubIssuesSubIssuesApi api = api();
        final GitHubAddSubIssuePayload payload = IssuesCatalogFixtures.addSubIssuePayload();

        final Throwable thrown = catchThrowable(() -> api.addSubIssue(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void reprioritizeSubIssue_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubIssuesSubIssuesApi otherFlavor =
                new GitHubIssuesSubIssuesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.reprioritizeSubIssue(
                "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.reprioritizeSubIssuePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void reprioritizeSubIssue_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubIssuesSubIssuesApi otherFlavor =
                new GitHubIssuesSubIssuesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.reprioritizeSubIssue(
                "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.reprioritizeSubIssuePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void reprioritizeSubIssue_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, FileUtils.readString(GitHubIssue.class, "issue.json")));

        final GitHubIssue result = api().reprioritizeSubIssue(
                        "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.reprioritizeSubIssuePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.issue());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/issues/3000000000/sub_issues/priority");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"sub_issue_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void reprioritizeSubIssue_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().reprioritizeSubIssue(
                        "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.reprioritizeSubIssuePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void reprioritizeSubIssue_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubIssuesSubIssuesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.reprioritizeSubIssue("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void reprioritizeSubIssue_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubIssuesSubIssuesApi api = api();
        final GitHubReprioritizeSubIssuePayload payload = IssuesCatalogFixtures.reprioritizeSubIssuePayload();

        final Throwable thrown = catchThrowable(() -> api.reprioritizeSubIssue(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
