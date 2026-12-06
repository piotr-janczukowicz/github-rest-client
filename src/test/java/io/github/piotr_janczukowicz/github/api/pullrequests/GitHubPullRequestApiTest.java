package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubCommit;
import io.github.piotr_janczukowicz.github.api.common.GitHubDiffEntry;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestSimple;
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
class GitHubPullRequestApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubPullRequestApi api() {
        return new GitHubPullRequestApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubPullRequestApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void list_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubPullRequestSimple.class, "pull-request-simple.json") + "]"));

        final GitHubPage<GitHubPullRequestSimple> page = api().list("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.pullRequestSimple());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/pulls");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubPullRequestSimple.class, "pull-request-simple.json") + "]"));

        final GitHubPage<GitHubPullRequestSimple> page =
                api().list("owner", "repo", PullRequestsCatalogFixtures.listPullRequestsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.pullRequestSimple());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/pulls");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("state", "open");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubPullRequestSimple.class, "pull-request-simple.json") + "]"));

        final GitHubPage<GitHubPullRequestSimple> page = api().list("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.pullRequestSimple());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/pulls");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubPullRequestSimple.class, "pull-request-simple.json") + "]"));

        final GitHubPage<GitHubPullRequestSimple> page = api().list(
                        "owner",
                        "repo",
                        PullRequestsCatalogFixtures.listPullRequestsFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.pullRequestSimple());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/pulls");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("state", "open");
        });
    }

    @Test
    void list_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubPullRequestApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list("owner", "repo", (GitHubListPullRequestsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubPullRequestApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubPullRequestApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.list("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void list_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubPullRequest.class, "pull-request.json")));

        final GitHubPullRequest result =
                api().create("owner", "repo", PullRequestsCatalogFixtures.createPullRequestPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequest());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /repos/owner/repo/pulls");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"title\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void create_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().create("owner", "repo", PullRequestsCatalogFixtures.createPullRequestPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void create_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubPullRequestApi api = api();

        final Throwable thrown = catchThrowable(() -> api.create("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void create_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestApi api = api();
        final GitHubCreatePullRequestPayload payload = PullRequestsCatalogFixtures.createPullRequestPayload();

        final Throwable thrown = catchThrowable(() -> api.create(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubPullRequest.class, "pull-request.json")));

        final Optional<GitHubPullRequest> result = api().get("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PullRequestsCatalogFixtures.pullRequest());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/pulls/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void get_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubPullRequest> result = api().get("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void get_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestApi api = api();

        final Throwable thrown = catchThrowable(() -> api.get(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getDiff_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final Optional<String> text = api().getDiff("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).contains("echo hi");
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/pulls/3000000000");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.diff");
        });
    }

    @Test
    void getDiff_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<String> text = api().getDiff("owner", "repo", 3_000_000_000L);

        assertThat(text).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getDiff_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getDiff(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPatch_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final Optional<String> text = api().getPatch("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).contains("echo hi");
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/pulls/3000000000");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.patch");
        });
    }

    @Test
    void getPatch_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<String> text = api().getPatch("owner", "repo", 3_000_000_000L);

        assertThat(text).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPatch_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPatch(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubPullRequest.class, "pull-request.json")));

        final GitHubPullRequest result =
                api().update("owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.updatePullRequestPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequest());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /repos/owner/repo/pulls/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"title\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void update_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().update("owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.updatePullRequestPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void update_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubPullRequestApi api = api();

        final Throwable thrown = catchThrowable(() -> api.update("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void update_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestApi api = api();
        final GitHubUpdatePullRequestPayload payload = PullRequestsCatalogFixtures.updatePullRequestPayload();

        final Throwable thrown = catchThrowable(() -> api.update(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubPullRequest.class, "pull-request.json")));

        final GitHubPullRequest result = api().update("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequest());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /repos/owner/repo/pulls/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().update("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestApi api = api();

        final Throwable thrown = catchThrowable(() -> api.update(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCommits_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubCommit.class, "commit.json") + "]"));

        final GitHubPage<GitHubCommit> page = api().listCommits("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.commit());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/pulls/3000000000/commits");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listCommits_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubCommit.class, "commit.json") + "]"));

        final GitHubPage<GitHubCommit> page =
                api().listCommits("owner", "repo", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.commit());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/pulls/3000000000/commits");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listCommits_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubPullRequestApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCommits("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCommits_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubPullRequestApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listCommits("owner", "repo", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCommits_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCommits(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listFiles_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubDiffEntry.class, "diff-entry.json") + "]"));

        final GitHubPage<GitHubDiffEntry> page = api().listFiles("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.diffEntry());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/pulls/3000000000/files");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listFiles_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubDiffEntry.class, "diff-entry.json") + "]"));

        final GitHubPage<GitHubDiffEntry> page =
                api().listFiles("owner", "repo", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.diffEntry());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/pulls/3000000000/files");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listFiles_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubPullRequestApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listFiles("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listFiles_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubPullRequestApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listFiles("owner", "repo", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listFiles_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listFiles(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void checkIfMerged_shouldReturnTrue_whenTheResourceExists() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, null));

        final boolean exists = api().checkIfMerged("owner", "repo", 3_000_000_000L);

        assertThat(exists).isTrue();
    }

    @Test
    void checkIfMerged_shouldReturnFalse_whenTheResourceIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final boolean exists = api().checkIfMerged("owner", "repo", 3_000_000_000L);

        assertThat(exists).isFalse();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void checkIfMerged_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestApi api = api();

        final Throwable thrown = catchThrowable(() -> api.checkIfMerged(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void merge_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubPullRequestMergeResult.class, "pull-request-merge-result.json")));

        final GitHubPullRequestMergeResult result =
                api().merge("owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.mergePullRequestPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestMergeResult());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/pulls/3000000000/merge");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"commit_title\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void merge_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().merge("owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.mergePullRequestPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void merge_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubPullRequestApi api = api();

        final Throwable thrown = catchThrowable(() -> api.merge("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void merge_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestApi api = api();
        final GitHubMergePullRequestPayload payload = PullRequestsCatalogFixtures.mergePullRequestPayload();

        final Throwable thrown = catchThrowable(() -> api.merge(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void mergeWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubPullRequestMergeResult.class, "pull-request-merge-result.json")));

        final GitHubPullRequestMergeResult result = api().merge("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestMergeResult());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/pulls/3000000000/merge");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void mergeWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().merge("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void mergeWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestApi api = api();

        final Throwable thrown = catchThrowable(() -> api.merge(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void mergeAsync_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubPullRequestApi otherFlavor =
                new GitHubPullRequestApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.mergeAsync(
                "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.mergePullRequestAsyncPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void mergeAsync_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubPullRequestApi otherFlavor =
                new GitHubPullRequestApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.mergeAsync(
                "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.mergePullRequestAsyncPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void mergeAsync_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubPullRequestMergeAsyncResult.class, "pull-request-merge-async-result.json")));

        final GitHubPullRequestMergeAsyncResult result = api().mergeAsync(
                        "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.mergePullRequestAsyncPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestMergeAsyncResult());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/pulls/3000000000/merge-async");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"commit_title\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void mergeAsync_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().mergeAsync(
                        "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.mergePullRequestAsyncPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void mergeAsync_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubPullRequestApi api = api();

        final Throwable thrown = catchThrowable(() -> api.mergeAsync("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void mergeAsync_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestApi api = api();
        final GitHubMergePullRequestAsyncPayload payload = PullRequestsCatalogFixtures.mergePullRequestAsyncPayload();

        final Throwable thrown = catchThrowable(() -> api.mergeAsync(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void mergeAsyncWithoutBody_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubPullRequestApi otherFlavor =
                new GitHubPullRequestApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.mergeAsync("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void mergeAsyncWithoutBody_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubPullRequestApi otherFlavor =
                new GitHubPullRequestApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.mergeAsync("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void mergeAsyncWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubPullRequestMergeAsyncResult.class, "pull-request-merge-async-result.json")));

        final GitHubPullRequestMergeAsyncResult result = api().mergeAsync("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestMergeAsyncResult());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/pulls/3000000000/merge-async");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void mergeAsyncWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().mergeAsync("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void mergeAsyncWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestApi api = api();

        final Throwable thrown = catchThrowable(() -> api.mergeAsync(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getMergeAsyncResult_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubPullRequestApi otherFlavor =
                new GitHubPullRequestApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getMergeAsyncResult("owner", "repo", 3_000_000_000L, "uuid"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getMergeAsyncResult_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubPullRequestApi otherFlavor =
                new GitHubPullRequestApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getMergeAsyncResult("owner", "repo", 3_000_000_000L, "uuid"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getMergeAsyncResult_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubPullRequestMergeAsyncResult.class, "pull-request-merge-async-result.json")));

        final Optional<GitHubPullRequestMergeAsyncResult> result =
                api().getMergeAsyncResult("owner", "repo", 3_000_000_000L, "uuid");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PullRequestsCatalogFixtures.pullRequestMergeAsyncResult());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/pulls/3000000000/merge-async/uuid");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getMergeAsyncResult_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubPullRequestMergeAsyncResult> result =
                api().getMergeAsyncResult("owner", "repo", 3_000_000_000L, "uuid");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getMergeAsyncResult_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getMergeAsyncResult(value, "repo", 3_000_000_000L, "uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateBranch_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubPullRequestBranchUpdateResult.class, "pull-request-branch-update-result.json")));

        final GitHubPullRequestBranchUpdateResult result = api().updateBranch(
                        "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.updatePullRequestBranchPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestBranchUpdateResult());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/pulls/3000000000/update-branch");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"expected_head_sha\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateBranch_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateBranch(
                        "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.updatePullRequestBranchPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateBranch_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubPullRequestApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateBranch("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateBranch_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestApi api = api();
        final GitHubUpdatePullRequestBranchPayload payload =
                PullRequestsCatalogFixtures.updatePullRequestBranchPayload();

        final Throwable thrown = catchThrowable(() -> api.updateBranch(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateBranchWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubPullRequestBranchUpdateResult.class, "pull-request-branch-update-result.json")));

        final GitHubPullRequestBranchUpdateResult result = api().updateBranch("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestBranchUpdateResult());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/pulls/3000000000/update-branch");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateBranchWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateBranch("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateBranchWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateBranch(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
