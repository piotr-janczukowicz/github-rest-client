package io.github.piotr_janczukowicz.github.api.branches;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubCommit;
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
class GitHubBranchApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubBranchApi api() {
        return new GitHubBranchApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubBranchApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listBranches_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubShortBranch.class, "short-branch.json") + "]"));

        final GitHubPage<GitHubShortBranch> page = api().listBranches("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(BranchesCatalogFixtures.shortBranch());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/branches");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listBranches_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubShortBranch.class, "short-branch.json") + "]"));

        final GitHubPage<GitHubShortBranch> page =
                api().listBranches("owner", "repo", BranchesCatalogFixtures.listBranchesFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(BranchesCatalogFixtures.shortBranch());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/branches");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("protected", "true");
        });
    }

    @Test
    void listBranches_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubShortBranch.class, "short-branch.json") + "]"));

        final GitHubPage<GitHubShortBranch> page = api().listBranches("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(BranchesCatalogFixtures.shortBranch());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/branches");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listBranches_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubShortBranch.class, "short-branch.json") + "]"));

        final GitHubPage<GitHubShortBranch> page = api().listBranches(
                        "owner", "repo", BranchesCatalogFixtures.listBranchesFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(BranchesCatalogFixtures.shortBranch());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/branches");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("protected", "true");
        });
    }

    @Test
    void listBranches_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubBranchApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listBranches("owner", "repo", (GitHubListBranchesFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listBranches_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubBranchApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listBranches("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listBranches_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubBranchApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listBranches("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listBranches_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listBranches(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getBranch_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubBranchWithProtection.class, "branch-with-protection.json")));

        final Optional<GitHubBranchWithProtection> result = api().getBranch("owner", "repo", "branch");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(BranchesCatalogFixtures.branchWithProtection());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/branches/branch");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getBranch_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubBranchWithProtection> result = api().getBranch("owner", "repo", "branch");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getBranch_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getBranch(value, "repo", "branch"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void renameBranch_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubBranchWithProtection.class, "branch-with-protection.json")));

        final GitHubBranchWithProtection result =
                api().renameBranch("owner", "repo", "branch", BranchesCatalogFixtures.renameBranchPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BranchesCatalogFixtures.branchWithProtection());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/branches/branch/rename");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"new_name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void renameBranch_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().renameBranch("owner", "repo", "branch", BranchesCatalogFixtures.renameBranchPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void renameBranch_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBranchApi api = api();

        final Throwable thrown = catchThrowable(() -> api.renameBranch("owner", "repo", "branch", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void renameBranch_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchApi api = api();
        final GitHubRenameBranchPayload payload = BranchesCatalogFixtures.renameBranchPayload();

        final Throwable thrown = catchThrowable(() -> api.renameBranch(value, "repo", "branch", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void mergeUpstream_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubMergedUpstream.class, "merged-upstream.json")));

        final GitHubMergedUpstream result =
                api().mergeUpstream("owner", "repo", BranchesCatalogFixtures.mergeUpstreamPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(BranchesCatalogFixtures.mergedUpstream());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /repos/owner/repo/merge-upstream");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"branch\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void mergeUpstream_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().mergeUpstream("owner", "repo", BranchesCatalogFixtures.mergeUpstreamPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void mergeUpstream_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBranchApi api = api();

        final Throwable thrown = catchThrowable(() -> api.mergeUpstream("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void mergeUpstream_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchApi api = api();
        final GitHubMergeUpstreamPayload payload = BranchesCatalogFixtures.mergeUpstreamPayload();

        final Throwable thrown = catchThrowable(() -> api.mergeUpstream(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void merge_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCommit.class, "commit.json")));

        final Optional<GitHubCommit> result =
                api().merge("owner", "repo", BranchesCatalogFixtures.mergeBranchPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.commit());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /repos/owner/repo/merges");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"base\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void merge_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().merge("owner", "repo", BranchesCatalogFixtures.mergeBranchPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void merge_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitHubCommit> result =
                api().merge("owner", "repo", BranchesCatalogFixtures.mergeBranchPayload());

        assertThat(result).isEmpty();
    }

    @Test
    void merge_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubBranchApi api = api();

        final Throwable thrown = catchThrowable(() -> api.merge("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void merge_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubBranchApi api = api();
        final GitHubMergeBranchPayload payload = BranchesCatalogFixtures.mergeBranchPayload();

        final Throwable thrown = catchThrowable(() -> api.merge(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
