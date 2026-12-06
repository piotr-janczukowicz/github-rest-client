package io.github.piotr_janczukowicz.github.api.commits;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubCommit;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestSimple;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubCommitApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCommitApi api() {
        return new GitHubCommitApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCommitApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listCommits_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubCommit.class, "commit.json") + "]"));

        final GitHubPage<GitHubCommit> page = api().listCommits("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.commit());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/commits");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listCommits_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubCommit.class, "commit.json") + "]"));

        final GitHubPage<GitHubCommit> page =
                api().listCommits("owner", "repo", CommitsCatalogFixtures.listCommitsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.commit());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/commits");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sha", "sha");
        });
    }

    @Test
    void listCommits_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubCommit.class, "commit.json") + "]"));

        final GitHubPage<GitHubCommit> page = api().listCommits("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.commit());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/commits");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listCommits_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubCommit.class, "commit.json") + "]"));

        final GitHubPage<GitHubCommit> page = api().listCommits(
                        "owner", "repo", CommitsCatalogFixtures.listCommitsFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.commit());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/commits");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sha", "sha");
        });
    }

    @Test
    void listCommits_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCommitApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCommits("owner", "repo", (GitHubListCommitsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCommits_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCommitApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCommits("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCommits_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCommitApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listCommits("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCommits_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCommitApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCommits(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listBranchesForHeadCommit_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubBranchShort.class, "branch-short.json") + "]"));

        final List<GitHubBranchShort> result = api().listBranchesForHeadCommit("owner", "repo", "commit_sha");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommitsCatalogFixtures.branchShort());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/commits/commit_sha/branches-where-head");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listBranchesForHeadCommit_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCommitApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listBranchesForHeadCommit(value, "repo", "commit_sha"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPullRequestsAssociatedWithCommit_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubPullRequestSimple.class, "pull-request-simple.json") + "]"));

        final GitHubPage<GitHubPullRequestSimple> page =
                api().listPullRequestsAssociatedWithCommit("owner", "repo", "commit_sha");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.pullRequestSimple());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/commits/commit_sha/pulls");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listPullRequestsAssociatedWithCommit_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubPullRequestSimple.class, "pull-request-simple.json") + "]"));

        final GitHubPage<GitHubPullRequestSimple> page = api().listPullRequestsAssociatedWithCommit(
                        "owner", "repo", "commit_sha", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.pullRequestSimple());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/commits/commit_sha/pulls");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listPullRequestsAssociatedWithCommit_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCommitApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listPullRequestsAssociatedWithCommit("owner", "repo", "commit_sha", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPullRequestsAssociatedWithCommit_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCommitApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listPullRequestsAssociatedWithCommit("owner", "repo", "commit_sha", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPullRequestsAssociatedWithCommit_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCommitApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listPullRequestsAssociatedWithCommit(value, "repo", "commit_sha"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCommit_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCommit.class, "commit.json")));

        final Optional<GitHubCommit> result = api().getCommit("owner", "repo", "ref");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.commit());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/commits/ref");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCommit_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCommit> result = api().getCommit("owner", "repo", "ref");

        assertThat(result).isEmpty();
    }

    @Test
    void getCommit_shouldSendThePageRequest_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCommit.class, "commit.json")));

        api().getCommit("owner", "repo", "ref", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("page", "2");
    }

    @Test
    void getCommit_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCommitApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCommit("owner", "repo", "ref", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCommit_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCommitApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.getCommit("owner", "repo", "ref", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCommit_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCommitApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCommit(value, "repo", "ref"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCommitDiff_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final Optional<String> text = api().getCommitDiff("owner", "repo", "ref");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).contains("echo hi");
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/commits/ref");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.diff");
        });
    }

    @Test
    void getCommitDiff_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<String> text = api().getCommitDiff("owner", "repo", "ref");

        assertThat(text).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCommitDiff_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCommitApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCommitDiff(value, "repo", "ref"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCommitPatch_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final Optional<String> text = api().getCommitPatch("owner", "repo", "ref");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).contains("echo hi");
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/commits/ref");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.patch");
        });
    }

    @Test
    void getCommitPatch_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<String> text = api().getCommitPatch("owner", "repo", "ref");

        assertThat(text).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCommitPatch_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCommitApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCommitPatch(value, "repo", "ref"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCommitSha_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final Optional<String> text = api().getCommitSha("owner", "repo", "ref");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).contains("echo hi");
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/commits/ref");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.sha");
        });
    }

    @Test
    void getCommitSha_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<String> text = api().getCommitSha("owner", "repo", "ref");

        assertThat(text).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCommitSha_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCommitApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCommitSha(value, "repo", "ref"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void compareCommits_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubCommitComparison.class, "commit-comparison.json")));

        final Optional<GitHubCommitComparison> result = api().compareCommits("owner", "repo", "basehead");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommitsCatalogFixtures.commitComparison());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/compare/basehead");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void compareCommits_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCommitComparison> result = api().compareCommits("owner", "repo", "basehead");

        assertThat(result).isEmpty();
    }

    @Test
    void compareCommits_shouldSendThePageRequest_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubCommitComparison.class, "commit-comparison.json")));

        api().compareCommits("owner", "repo", "basehead", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("page", "2");
    }

    @Test
    void compareCommits_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCommitApi api = api();

        final Throwable thrown = catchThrowable(() -> api.compareCommits("owner", "repo", "basehead", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void compareCommits_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCommitApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.compareCommits("owner", "repo", "basehead", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void compareCommits_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCommitApi api = api();

        final Throwable thrown = catchThrowable(() -> api.compareCommits(value, "repo", "basehead"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void compareCommitsDiff_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final Optional<String> text = api().compareCommitsDiff("owner", "repo", "basehead");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).contains("echo hi");
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/compare/basehead");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.diff");
        });
    }

    @Test
    void compareCommitsDiff_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<String> text = api().compareCommitsDiff("owner", "repo", "basehead");

        assertThat(text).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void compareCommitsDiff_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCommitApi api = api();

        final Throwable thrown = catchThrowable(() -> api.compareCommitsDiff(value, "repo", "basehead"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void compareCommitsPatch_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final Optional<String> text = api().compareCommitsPatch("owner", "repo", "basehead");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).contains("echo hi");
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/compare/basehead");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.patch");
        });
    }

    @Test
    void compareCommitsPatch_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<String> text = api().compareCommitsPatch("owner", "repo", "basehead");

        assertThat(text).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void compareCommitsPatch_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCommitApi api = api();

        final Throwable thrown = catchThrowable(() -> api.compareCommitsPatch(value, "repo", "basehead"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
