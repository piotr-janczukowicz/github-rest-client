package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.pagination.GitHubCursorRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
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
class GitHubActionsConcurrencyGroupsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubActionsConcurrencyGroupsApi api() {
        return new GitHubActionsConcurrencyGroupsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubActionsConcurrencyGroupsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listConcurrencyGroupsForRepository_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsConcurrencyGroupsApi otherFlavor =
                new GitHubActionsConcurrencyGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listConcurrencyGroupsForRepository("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listConcurrencyGroupsForRepository_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsConcurrencyGroupsApi otherFlavor =
                new GitHubActionsConcurrencyGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listConcurrencyGroupsForRepository("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listConcurrencyGroupsForRepository_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubConcurrencyGroupList.class, "concurrency-group-list.json")));

        final GitHubPage<GitHubConcurrencyGroupListEntry> page =
                api().listConcurrencyGroupsForRepository("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.concurrencyGroupList().concurrencyGroups());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/concurrency_groups");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listConcurrencyGroupsForRepository_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubConcurrencyGroupList.class, "concurrency-group-list.json")));

        final GitHubPage<GitHubConcurrencyGroupListEntry> page =
                api().listConcurrencyGroupsForRepository("owner", "repo", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.concurrencyGroupList().concurrencyGroups());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/concurrency_groups");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listConcurrencyGroupsForRepository_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsConcurrencyGroupsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listConcurrencyGroupsForRepository("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listConcurrencyGroupsForRepository_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsConcurrencyGroupsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listConcurrencyGroupsForRepository("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listConcurrencyGroupsForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsConcurrencyGroupsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listConcurrencyGroupsForRepository(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getConcurrencyGroupForRepository_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsConcurrencyGroupsApi otherFlavor =
                new GitHubActionsConcurrencyGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.getConcurrencyGroupForRepository("owner", "repo", "concurrency_group_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getConcurrencyGroupForRepository_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsConcurrencyGroupsApi otherFlavor =
                new GitHubActionsConcurrencyGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.getConcurrencyGroupForRepository("owner", "repo", "concurrency_group_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getConcurrencyGroupForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubConcurrencyGroup.class, "concurrency-group.json")));

        final Optional<GitHubConcurrencyGroup> result =
                api().getConcurrencyGroupForRepository("owner", "repo", "concurrency_group_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.concurrencyGroup());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/concurrency_groups/concurrency_group_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getConcurrencyGroupForRepository_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubConcurrencyGroup> result =
                api().getConcurrencyGroupForRepository("owner", "repo", "concurrency_group_name");

        assertThat(result).isEmpty();
    }

    @Test
    void getConcurrencyGroupForRepository_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubConcurrencyGroup.class, "concurrency-group.json")));

        api().getConcurrencyGroupForRepository(
                        "owner",
                        "repo",
                        "concurrency_group_name",
                        ActionsCatalogFixtures.getConcurrencyGroupForRepositoryFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("ahead_of_run", "1");
    }

    @Test
    void getConcurrencyGroupForRepository_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubActionsConcurrencyGroupsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getConcurrencyGroupForRepository("owner", "repo", "concurrency_group_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getConcurrencyGroupForRepository_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsConcurrencyGroupsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getConcurrencyGroupForRepository(value, "repo", "concurrency_group_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listConcurrencyGroupsForWorkflowRun_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsConcurrencyGroupsApi otherFlavor =
                new GitHubActionsConcurrencyGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listConcurrencyGroupsForWorkflowRun("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listConcurrencyGroupsForWorkflowRun_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsConcurrencyGroupsApi otherFlavor =
                new GitHubActionsConcurrencyGroupsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listConcurrencyGroupsForWorkflowRun("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listConcurrencyGroupsForWorkflowRun_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubConcurrencyGroupRunList.class, "concurrency-group-run-list.json")));

        final GitHubPage<GitHubConcurrencyGroupRunListEntry> page =
                api().listConcurrencyGroupsForWorkflowRun("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.concurrencyGroupRunList().concurrencyGroups());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/runs/3000000000/concurrency_groups");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listConcurrencyGroupsForWorkflowRun_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubConcurrencyGroupRunList.class, "concurrency-group-run-list.json")));

        final GitHubPage<GitHubConcurrencyGroupRunListEntry> page = api().listConcurrencyGroupsForWorkflowRun(
                        "owner", "repo", 3_000_000_000L, GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.concurrencyGroupRunList().concurrencyGroups());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/runs/3000000000/concurrency_groups");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listConcurrencyGroupsForWorkflowRun_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsConcurrencyGroupsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listConcurrencyGroupsForWorkflowRun("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listConcurrencyGroupsForWorkflowRun_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsConcurrencyGroupsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown =
                catchThrowable(() -> api.listConcurrencyGroupsForWorkflowRun("owner", "repo", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listConcurrencyGroupsForWorkflowRun_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsConcurrencyGroupsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listConcurrencyGroupsForWorkflowRun(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
