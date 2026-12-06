package io.github.piotr_janczukowicz.github.api.search;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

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

@UnitTest
class GitHubSearchApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubSearchApi api() {
        return new GitHubSearchApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubSearchApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void code_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubCodeSearchResults.class, "code-search-results.json")));

        final GitHubPage<GitHubCodeSearchResultItem> page = api().code(GitHubSearchCodeFilter.of("q"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.codeSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/code");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void code_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubCodeSearchResults.class, "code-search-results.json")));

        final GitHubPage<GitHubCodeSearchResultItem> page = api().code(SearchCatalogFixtures.searchCodeFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.codeSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/code");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "indexed");
        });
    }

    @Test
    void code_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubCodeSearchResults.class, "code-search-results.json")));

        final GitHubPage<GitHubCodeSearchResultItem> page =
                api().code(GitHubSearchCodeFilter.of("q"), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.codeSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/code");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void code_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubCodeSearchResults.class, "code-search-results.json")));

        final GitHubPage<GitHubCodeSearchResultItem> page =
                api().code(SearchCatalogFixtures.searchCodeFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.codeSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/code");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "indexed");
        });
    }

    @Test
    void code_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSearchApi api = api();

        final Throwable thrown = catchThrowable(() -> api.code(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void code_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchCodeFilter filter = GitHubSearchCodeFilter.of("q");

        final Throwable thrown = catchThrowable(() -> api.code(filter, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void code_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchCodeFilter filter = GitHubSearchCodeFilter.of("q");
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.code(filter, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void codeWithTextMatches_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubCodeSearchResults.class, "code-search-results.json")));

        final GitHubPage<GitHubCodeSearchResultItem> page = api().codeWithTextMatches(GitHubSearchCodeFilter.of("q"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.codeSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/code");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void codeWithTextMatches_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubCodeSearchResults.class, "code-search-results.json")));

        final GitHubPage<GitHubCodeSearchResultItem> page =
                api().codeWithTextMatches(SearchCatalogFixtures.searchCodeFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.codeSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/code");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "indexed");
        });
    }

    @Test
    void codeWithTextMatches_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubCodeSearchResults.class, "code-search-results.json")));

        final GitHubPage<GitHubCodeSearchResultItem> page =
                api().codeWithTextMatches(GitHubSearchCodeFilter.of("q"), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.codeSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/code");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void codeWithTextMatches_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubCodeSearchResults.class, "code-search-results.json")));

        final GitHubPage<GitHubCodeSearchResultItem> page =
                api().codeWithTextMatches(SearchCatalogFixtures.searchCodeFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.codeSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/code");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "indexed");
        });
    }

    @Test
    void codeWithTextMatches_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSearchApi api = api();

        final Throwable thrown = catchThrowable(() -> api.codeWithTextMatches(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void codeWithTextMatches_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchCodeFilter filter = GitHubSearchCodeFilter.of("q");

        final Throwable thrown = catchThrowable(() -> api.codeWithTextMatches(filter, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void codeWithTextMatches_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchCodeFilter filter = GitHubSearchCodeFilter.of("q");
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.codeWithTextMatches(filter, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void commits_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCommitSearchResults.class, "commit-search-results.json")));

        final GitHubPage<GitHubCommitSearchResultItem> page = api().commits(GitHubSearchCommitsFilter.of("q"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.commitSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/commits");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void commits_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCommitSearchResults.class, "commit-search-results.json")));

        final GitHubPage<GitHubCommitSearchResultItem> page =
                api().commits(SearchCatalogFixtures.searchCommitsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.commitSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/commits");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "author-date");
        });
    }

    @Test
    void commits_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCommitSearchResults.class, "commit-search-results.json")));

        final GitHubPage<GitHubCommitSearchResultItem> page =
                api().commits(GitHubSearchCommitsFilter.of("q"), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.commitSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/commits");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void commits_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCommitSearchResults.class, "commit-search-results.json")));

        final GitHubPage<GitHubCommitSearchResultItem> page =
                api().commits(SearchCatalogFixtures.searchCommitsFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.commitSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/commits");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "author-date");
        });
    }

    @Test
    void commits_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSearchApi api = api();

        final Throwable thrown = catchThrowable(() -> api.commits(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void commits_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchCommitsFilter filter = GitHubSearchCommitsFilter.of("q");

        final Throwable thrown = catchThrowable(() -> api.commits(filter, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void commits_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchCommitsFilter filter = GitHubSearchCommitsFilter.of("q");
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.commits(filter, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void commitsWithTextMatches_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCommitSearchResults.class, "commit-search-results.json")));

        final GitHubPage<GitHubCommitSearchResultItem> page =
                api().commitsWithTextMatches(GitHubSearchCommitsFilter.of("q"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.commitSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/commits");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void commitsWithTextMatches_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCommitSearchResults.class, "commit-search-results.json")));

        final GitHubPage<GitHubCommitSearchResultItem> page =
                api().commitsWithTextMatches(SearchCatalogFixtures.searchCommitsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.commitSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/commits");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "author-date");
        });
    }

    @Test
    void commitsWithTextMatches_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCommitSearchResults.class, "commit-search-results.json")));

        final GitHubPage<GitHubCommitSearchResultItem> page =
                api().commitsWithTextMatches(GitHubSearchCommitsFilter.of("q"), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.commitSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/commits");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void commitsWithTextMatches_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCommitSearchResults.class, "commit-search-results.json")));

        final GitHubPage<GitHubCommitSearchResultItem> page = api().commitsWithTextMatches(
                        SearchCatalogFixtures.searchCommitsFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.commitSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/commits");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "author-date");
        });
    }

    @Test
    void commitsWithTextMatches_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSearchApi api = api();

        final Throwable thrown = catchThrowable(() -> api.commitsWithTextMatches(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void commitsWithTextMatches_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchCommitsFilter filter = GitHubSearchCommitsFilter.of("q");

        final Throwable thrown = catchThrowable(() -> api.commitsWithTextMatches(filter, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void commitsWithTextMatches_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchCommitsFilter filter = GitHubSearchCommitsFilter.of("q");
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.commitsWithTextMatches(filter, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void issuesAndPullRequests_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubIssueSearchResults.class, "issue-search-results.json")));

        final GitHubPage<GitHubIssueSearchResultItem> page =
                api().issuesAndPullRequests(GitHubSearchIssuesFilter.of("q"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.issueSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/issues");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void issuesAndPullRequests_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubIssueSearchResults.class, "issue-search-results.json")));

        final GitHubPage<GitHubIssueSearchResultItem> page =
                api().issuesAndPullRequests(SearchCatalogFixtures.searchIssuesFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.issueSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/issues");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "comments");
        });
    }

    @Test
    void issuesAndPullRequests_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubIssueSearchResults.class, "issue-search-results.json")));

        final GitHubPage<GitHubIssueSearchResultItem> page =
                api().issuesAndPullRequests(GitHubSearchIssuesFilter.of("q"), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.issueSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/issues");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void issuesAndPullRequests_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubIssueSearchResults.class, "issue-search-results.json")));

        final GitHubPage<GitHubIssueSearchResultItem> page =
                api().issuesAndPullRequests(SearchCatalogFixtures.searchIssuesFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.issueSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/issues");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "comments");
        });
    }

    @Test
    void issuesAndPullRequests_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSearchApi api = api();

        final Throwable thrown = catchThrowable(() -> api.issuesAndPullRequests(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void issuesAndPullRequests_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchIssuesFilter filter = GitHubSearchIssuesFilter.of("q");

        final Throwable thrown = catchThrowable(() -> api.issuesAndPullRequests(filter, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void issuesAndPullRequests_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchIssuesFilter filter = GitHubSearchIssuesFilter.of("q");
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.issuesAndPullRequests(filter, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void issuesAndPullRequestsWithTextMatches_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubIssueSearchResults.class, "issue-search-results.json")));

        final GitHubPage<GitHubIssueSearchResultItem> page =
                api().issuesAndPullRequestsWithTextMatches(GitHubSearchIssuesFilter.of("q"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.issueSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/issues");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void issuesAndPullRequestsWithTextMatches_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubIssueSearchResults.class, "issue-search-results.json")));

        final GitHubPage<GitHubIssueSearchResultItem> page =
                api().issuesAndPullRequestsWithTextMatches(SearchCatalogFixtures.searchIssuesFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.issueSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/issues");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "comments");
        });
    }

    @Test
    void issuesAndPullRequestsWithTextMatches_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubIssueSearchResults.class, "issue-search-results.json")));

        final GitHubPage<GitHubIssueSearchResultItem> page = api().issuesAndPullRequestsWithTextMatches(
                        GitHubSearchIssuesFilter.of("q"), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.issueSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/issues");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void issuesAndPullRequestsWithTextMatches_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubIssueSearchResults.class, "issue-search-results.json")));

        final GitHubPage<GitHubIssueSearchResultItem> page = api().issuesAndPullRequestsWithTextMatches(
                        SearchCatalogFixtures.searchIssuesFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.issueSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/issues");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "comments");
        });
    }

    @Test
    void issuesAndPullRequestsWithTextMatches_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSearchApi api = api();

        final Throwable thrown = catchThrowable(() -> api.issuesAndPullRequestsWithTextMatches(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void issuesAndPullRequestsWithTextMatches_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchIssuesFilter filter = GitHubSearchIssuesFilter.of("q");

        final Throwable thrown = catchThrowable(() -> api.issuesAndPullRequestsWithTextMatches(filter, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void issuesAndPullRequestsWithTextMatches_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchIssuesFilter filter = GitHubSearchIssuesFilter.of("q");
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.issuesAndPullRequestsWithTextMatches(filter, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void labels_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubLabelSearchResults.class, "label-search-results.json")));

        final GitHubPage<GitHubLabelSearchResultItem> page =
                api().labels(GitHubSearchLabelsFilter.of(3_000_000_000L, "q"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.labelSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/labels");
            softly.assertThat(request.uri()).hasParameter("repository_id", "3000000000");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void labels_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubLabelSearchResults.class, "label-search-results.json")));

        final GitHubPage<GitHubLabelSearchResultItem> page = api().labels(SearchCatalogFixtures.searchLabelsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.labelSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/labels");
            softly.assertThat(request.uri()).hasParameter("repository_id", "3000000000");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "created");
        });
    }

    @Test
    void labels_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubLabelSearchResults.class, "label-search-results.json")));

        final GitHubPage<GitHubLabelSearchResultItem> page =
                api().labels(GitHubSearchLabelsFilter.of(3_000_000_000L, "q"), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.labelSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/labels");
            softly.assertThat(request.uri()).hasParameter("repository_id", "3000000000");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void labels_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubLabelSearchResults.class, "label-search-results.json")));

        final GitHubPage<GitHubLabelSearchResultItem> page =
                api().labels(SearchCatalogFixtures.searchLabelsFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.labelSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/labels");
            softly.assertThat(request.uri()).hasParameter("repository_id", "3000000000");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "created");
        });
    }

    @Test
    void labels_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSearchApi api = api();

        final Throwable thrown = catchThrowable(() -> api.labels(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void labels_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchLabelsFilter filter = GitHubSearchLabelsFilter.of(3_000_000_000L, "q");

        final Throwable thrown = catchThrowable(() -> api.labels(filter, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void labels_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchLabelsFilter filter = GitHubSearchLabelsFilter.of(3_000_000_000L, "q");
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.labels(filter, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void labelsWithTextMatches_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubLabelSearchResults.class, "label-search-results.json")));

        final GitHubPage<GitHubLabelSearchResultItem> page =
                api().labelsWithTextMatches(GitHubSearchLabelsFilter.of(3_000_000_000L, "q"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.labelSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/labels");
            softly.assertThat(request.uri()).hasParameter("repository_id", "3000000000");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void labelsWithTextMatches_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubLabelSearchResults.class, "label-search-results.json")));

        final GitHubPage<GitHubLabelSearchResultItem> page =
                api().labelsWithTextMatches(SearchCatalogFixtures.searchLabelsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.labelSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/labels");
            softly.assertThat(request.uri()).hasParameter("repository_id", "3000000000");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "created");
        });
    }

    @Test
    void labelsWithTextMatches_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubLabelSearchResults.class, "label-search-results.json")));

        final GitHubPage<GitHubLabelSearchResultItem> page = api().labelsWithTextMatches(
                        GitHubSearchLabelsFilter.of(3_000_000_000L, "q"), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.labelSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/labels");
            softly.assertThat(request.uri()).hasParameter("repository_id", "3000000000");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void labelsWithTextMatches_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubLabelSearchResults.class, "label-search-results.json")));

        final GitHubPage<GitHubLabelSearchResultItem> page =
                api().labelsWithTextMatches(SearchCatalogFixtures.searchLabelsFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.labelSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/labels");
            softly.assertThat(request.uri()).hasParameter("repository_id", "3000000000");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "created");
        });
    }

    @Test
    void labelsWithTextMatches_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSearchApi api = api();

        final Throwable thrown = catchThrowable(() -> api.labelsWithTextMatches(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void labelsWithTextMatches_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchLabelsFilter filter = GitHubSearchLabelsFilter.of(3_000_000_000L, "q");

        final Throwable thrown = catchThrowable(() -> api.labelsWithTextMatches(filter, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void labelsWithTextMatches_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchLabelsFilter filter = GitHubSearchLabelsFilter.of(3_000_000_000L, "q");
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.labelsWithTextMatches(filter, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void repos_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubRepoSearchResults.class, "repo-search-results.json")));

        final GitHubPage<GitHubRepoSearchResultItem> page = api().repos(GitHubSearchReposFilter.of("q"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.repoSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/repositories");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void repos_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubRepoSearchResults.class, "repo-search-results.json")));

        final GitHubPage<GitHubRepoSearchResultItem> page = api().repos(SearchCatalogFixtures.searchReposFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.repoSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/repositories");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "stars");
        });
    }

    @Test
    void repos_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubRepoSearchResults.class, "repo-search-results.json")));

        final GitHubPage<GitHubRepoSearchResultItem> page =
                api().repos(GitHubSearchReposFilter.of("q"), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.repoSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/repositories");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void repos_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubRepoSearchResults.class, "repo-search-results.json")));

        final GitHubPage<GitHubRepoSearchResultItem> page =
                api().repos(SearchCatalogFixtures.searchReposFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.repoSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/repositories");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "stars");
        });
    }

    @Test
    void repos_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSearchApi api = api();

        final Throwable thrown = catchThrowable(() -> api.repos(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void repos_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchReposFilter filter = GitHubSearchReposFilter.of("q");

        final Throwable thrown = catchThrowable(() -> api.repos(filter, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void repos_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchReposFilter filter = GitHubSearchReposFilter.of("q");
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.repos(filter, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void reposWithTextMatches_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubRepoSearchResults.class, "repo-search-results.json")));

        final GitHubPage<GitHubRepoSearchResultItem> page = api().reposWithTextMatches(GitHubSearchReposFilter.of("q"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.repoSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/repositories");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void reposWithTextMatches_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubRepoSearchResults.class, "repo-search-results.json")));

        final GitHubPage<GitHubRepoSearchResultItem> page =
                api().reposWithTextMatches(SearchCatalogFixtures.searchReposFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.repoSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/repositories");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "stars");
        });
    }

    @Test
    void reposWithTextMatches_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubRepoSearchResults.class, "repo-search-results.json")));

        final GitHubPage<GitHubRepoSearchResultItem> page =
                api().reposWithTextMatches(GitHubSearchReposFilter.of("q"), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.repoSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/repositories");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void reposWithTextMatches_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubRepoSearchResults.class, "repo-search-results.json")));

        final GitHubPage<GitHubRepoSearchResultItem> page =
                api().reposWithTextMatches(SearchCatalogFixtures.searchReposFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.repoSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/repositories");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "stars");
        });
    }

    @Test
    void reposWithTextMatches_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSearchApi api = api();

        final Throwable thrown = catchThrowable(() -> api.reposWithTextMatches(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void reposWithTextMatches_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchReposFilter filter = GitHubSearchReposFilter.of("q");

        final Throwable thrown = catchThrowable(() -> api.reposWithTextMatches(filter, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void reposWithTextMatches_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchReposFilter filter = GitHubSearchReposFilter.of("q");
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.reposWithTextMatches(filter, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void topics_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubTopicSearchResults.class, "topic-search-results.json")));

        final GitHubPage<GitHubTopicSearchResultItem> page = api().topics(GitHubSearchTopicsFilter.of("q"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.topicSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/topics");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void topics_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubTopicSearchResults.class, "topic-search-results.json")));

        final GitHubPage<GitHubTopicSearchResultItem> page = api().topics(SearchCatalogFixtures.searchTopicsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.topicSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/topics");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void topics_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubTopicSearchResults.class, "topic-search-results.json")));

        final GitHubPage<GitHubTopicSearchResultItem> page =
                api().topics(GitHubSearchTopicsFilter.of("q"), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.topicSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/topics");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void topics_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubTopicSearchResults.class, "topic-search-results.json")));

        final GitHubPage<GitHubTopicSearchResultItem> page =
                api().topics(SearchCatalogFixtures.searchTopicsFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.topicSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/topics");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void topics_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSearchApi api = api();

        final Throwable thrown = catchThrowable(() -> api.topics(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void topics_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchTopicsFilter filter = GitHubSearchTopicsFilter.of("q");

        final Throwable thrown = catchThrowable(() -> api.topics(filter, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void topics_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchTopicsFilter filter = GitHubSearchTopicsFilter.of("q");
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.topics(filter, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void topicsWithTextMatches_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubTopicSearchResults.class, "topic-search-results.json")));

        final GitHubPage<GitHubTopicSearchResultItem> page =
                api().topicsWithTextMatches(GitHubSearchTopicsFilter.of("q"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.topicSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/topics");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void topicsWithTextMatches_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubTopicSearchResults.class, "topic-search-results.json")));

        final GitHubPage<GitHubTopicSearchResultItem> page =
                api().topicsWithTextMatches(SearchCatalogFixtures.searchTopicsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.topicSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/topics");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void topicsWithTextMatches_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubTopicSearchResults.class, "topic-search-results.json")));

        final GitHubPage<GitHubTopicSearchResultItem> page =
                api().topicsWithTextMatches(GitHubSearchTopicsFilter.of("q"), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.topicSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/topics");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void topicsWithTextMatches_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubTopicSearchResults.class, "topic-search-results.json")));

        final GitHubPage<GitHubTopicSearchResultItem> page =
                api().topicsWithTextMatches(SearchCatalogFixtures.searchTopicsFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.topicSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/topics");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void topicsWithTextMatches_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSearchApi api = api();

        final Throwable thrown = catchThrowable(() -> api.topicsWithTextMatches(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void topicsWithTextMatches_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchTopicsFilter filter = GitHubSearchTopicsFilter.of("q");

        final Throwable thrown = catchThrowable(() -> api.topicsWithTextMatches(filter, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void topicsWithTextMatches_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchTopicsFilter filter = GitHubSearchTopicsFilter.of("q");
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.topicsWithTextMatches(filter, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void users_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubUserSearchResults.class, "user-search-results.json")));

        final GitHubPage<GitHubUserSearchResultItem> page = api().users(GitHubSearchUsersFilter.of("q"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.userSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/users");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void users_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubUserSearchResults.class, "user-search-results.json")));

        final GitHubPage<GitHubUserSearchResultItem> page = api().users(SearchCatalogFixtures.searchUsersFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.userSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/users");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "followers");
        });
    }

    @Test
    void users_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubUserSearchResults.class, "user-search-results.json")));

        final GitHubPage<GitHubUserSearchResultItem> page =
                api().users(GitHubSearchUsersFilter.of("q"), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.userSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/users");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void users_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubUserSearchResults.class, "user-search-results.json")));

        final GitHubPage<GitHubUserSearchResultItem> page =
                api().users(SearchCatalogFixtures.searchUsersFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.userSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/users");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "followers");
        });
    }

    @Test
    void users_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSearchApi api = api();

        final Throwable thrown = catchThrowable(() -> api.users(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void users_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchUsersFilter filter = GitHubSearchUsersFilter.of("q");

        final Throwable thrown = catchThrowable(() -> api.users(filter, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void users_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchUsersFilter filter = GitHubSearchUsersFilter.of("q");
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.users(filter, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void usersWithTextMatches_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubUserSearchResults.class, "user-search-results.json")));

        final GitHubPage<GitHubUserSearchResultItem> page = api().usersWithTextMatches(GitHubSearchUsersFilter.of("q"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.userSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/users");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void usersWithTextMatches_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubUserSearchResults.class, "user-search-results.json")));

        final GitHubPage<GitHubUserSearchResultItem> page =
                api().usersWithTextMatches(SearchCatalogFixtures.searchUsersFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.userSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/users");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "followers");
        });
    }

    @Test
    void usersWithTextMatches_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubUserSearchResults.class, "user-search-results.json")));

        final GitHubPage<GitHubUserSearchResultItem> page =
                api().usersWithTextMatches(GitHubSearchUsersFilter.of("q"), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.userSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/users");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void usersWithTextMatches_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubUserSearchResults.class, "user-search-results.json")));

        final GitHubPage<GitHubUserSearchResultItem> page =
                api().usersWithTextMatches(SearchCatalogFixtures.searchUsersFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            SearchCatalogFixtures.userSearchResults().items());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /search/users");
            softly.assertThat(request.uri()).hasParameter("q", "q");
            softly.assertThat(request.headers().get("Accept")).contains("application/vnd.github.text-match+json");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "followers");
        });
    }

    @Test
    void usersWithTextMatches_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubSearchApi api = api();

        final Throwable thrown = catchThrowable(() -> api.usersWithTextMatches(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void usersWithTextMatches_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchUsersFilter filter = GitHubSearchUsersFilter.of("q");

        final Throwable thrown = catchThrowable(() -> api.usersWithTextMatches(filter, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void usersWithTextMatches_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubSearchApi api = api();
        final GitHubSearchUsersFilter filter = GitHubSearchUsersFilter.of("q");
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.usersWithTextMatches(filter, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
