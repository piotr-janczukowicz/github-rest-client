package io.github.piotr_janczukowicz.github.api.search;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubSearchApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubSearchApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubSearchApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void code_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/search/code",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubCodeSearchResults.class, "code-search-results.json"))
                        .header("Link", "<" + base + "/search/code?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCodeSearchResults.class, "code-search-results.json")));

        final List<GitHubCodeSearchResultItem> items =
                call(api -> api.code(GitHubSearchCodeFilter.of("q")).all());

        final List<GitHubCodeSearchResultItem> once =
                SearchCatalogFixtures.codeSearchResults().items();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/search/code", 2);
    }

    @Test
    void codeWithTextMatches_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/search/code",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubCodeSearchResults.class, "code-search-results.json"))
                        .header("Link", "<" + base + "/search/code?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCodeSearchResults.class, "code-search-results.json")));

        final List<GitHubCodeSearchResultItem> items = call(
                api -> api.codeWithTextMatches(GitHubSearchCodeFilter.of("q")).all());

        final List<GitHubCodeSearchResultItem> once =
                SearchCatalogFixtures.codeSearchResults().items();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/search/code", 2);
    }

    @Test
    void commits_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/search/commits",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubCommitSearchResults.class, "commit-search-results.json"))
                        .header("Link", "<" + base + "/search/commits?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCommitSearchResults.class, "commit-search-results.json")));

        final List<GitHubCommitSearchResultItem> items =
                call(api -> api.commits(GitHubSearchCommitsFilter.of("q")).all());

        final List<GitHubCommitSearchResultItem> once =
                SearchCatalogFixtures.commitSearchResults().items();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/search/commits", 2);
    }

    @Test
    void commitsWithTextMatches_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/search/commits",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubCommitSearchResults.class, "commit-search-results.json"))
                        .header("Link", "<" + base + "/search/commits?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCommitSearchResults.class, "commit-search-results.json")));

        final List<GitHubCommitSearchResultItem> items = call(api ->
                api.commitsWithTextMatches(GitHubSearchCommitsFilter.of("q")).all());

        final List<GitHubCommitSearchResultItem> once =
                SearchCatalogFixtures.commitSearchResults().items();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/search/commits", 2);
    }

    @Test
    void issuesAndPullRequests_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/search/issues",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubIssueSearchResults.class, "issue-search-results.json"))
                        .header("Link", "<" + base + "/search/issues?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubIssueSearchResults.class, "issue-search-results.json")));

        final List<GitHubIssueSearchResultItem> items = call(api ->
                api.issuesAndPullRequests(GitHubSearchIssuesFilter.of("q")).all());

        final List<GitHubIssueSearchResultItem> once =
                SearchCatalogFixtures.issueSearchResults().items();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/search/issues", 2);
    }

    @Test
    void issuesAndPullRequestsWithTextMatches_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/search/issues",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubIssueSearchResults.class, "issue-search-results.json"))
                        .header("Link", "<" + base + "/search/issues?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubIssueSearchResults.class, "issue-search-results.json")));

        final List<GitHubIssueSearchResultItem> items =
                call(api -> api.issuesAndPullRequestsWithTextMatches(GitHubSearchIssuesFilter.of("q"))
                        .all());

        final List<GitHubIssueSearchResultItem> once =
                SearchCatalogFixtures.issueSearchResults().items();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/search/issues", 2);
    }

    @Test
    void labels_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/search/labels",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubLabelSearchResults.class, "label-search-results.json"))
                        .header("Link", "<" + base + "/search/labels?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubLabelSearchResults.class, "label-search-results.json")));

        final List<GitHubLabelSearchResultItem> items = call(api ->
                api.labels(GitHubSearchLabelsFilter.of(3_000_000_000L, "q")).all());

        final List<GitHubLabelSearchResultItem> once =
                SearchCatalogFixtures.labelSearchResults().items();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/search/labels", 2);
    }

    @Test
    void labelsWithTextMatches_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/search/labels",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubLabelSearchResults.class, "label-search-results.json"))
                        .header("Link", "<" + base + "/search/labels?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubLabelSearchResults.class, "label-search-results.json")));

        final List<GitHubLabelSearchResultItem> items =
                call(api -> api.labelsWithTextMatches(GitHubSearchLabelsFilter.of(3_000_000_000L, "q"))
                        .all());

        final List<GitHubLabelSearchResultItem> once =
                SearchCatalogFixtures.labelSearchResults().items();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/search/labels", 2);
    }

    @Test
    void repos_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/search/repositories",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubRepoSearchResults.class, "repo-search-results.json"))
                        .header("Link", "<" + base + "/search/repositories?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepoSearchResults.class, "repo-search-results.json")));

        final List<GitHubRepoSearchResultItem> items =
                call(api -> api.repos(GitHubSearchReposFilter.of("q")).all());

        final List<GitHubRepoSearchResultItem> once =
                SearchCatalogFixtures.repoSearchResults().items();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/search/repositories", 2);
    }

    @Test
    void reposWithTextMatches_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/search/repositories",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubRepoSearchResults.class, "repo-search-results.json"))
                        .header("Link", "<" + base + "/search/repositories?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepoSearchResults.class, "repo-search-results.json")));

        final List<GitHubRepoSearchResultItem> items = call(
                api -> api.reposWithTextMatches(GitHubSearchReposFilter.of("q")).all());

        final List<GitHubRepoSearchResultItem> once =
                SearchCatalogFixtures.repoSearchResults().items();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/search/repositories", 2);
    }

    @Test
    void topics_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/search/topics",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubTopicSearchResults.class, "topic-search-results.json"))
                        .header("Link", "<" + base + "/search/topics?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubTopicSearchResults.class, "topic-search-results.json")));

        final List<GitHubTopicSearchResultItem> items =
                call(api -> api.topics(GitHubSearchTopicsFilter.of("q")).all());

        final List<GitHubTopicSearchResultItem> once =
                SearchCatalogFixtures.topicSearchResults().items();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/search/topics", 2);
    }

    @Test
    void topicsWithTextMatches_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/search/topics",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubTopicSearchResults.class, "topic-search-results.json"))
                        .header("Link", "<" + base + "/search/topics?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubTopicSearchResults.class, "topic-search-results.json")));

        final List<GitHubTopicSearchResultItem> items = call(api ->
                api.topicsWithTextMatches(GitHubSearchTopicsFilter.of("q")).all());

        final List<GitHubTopicSearchResultItem> once =
                SearchCatalogFixtures.topicSearchResults().items();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/search/topics", 2);
    }

    @Test
    void users_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/search/users",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubUserSearchResults.class, "user-search-results.json"))
                        .header("Link", "<" + base + "/search/users?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubUserSearchResults.class, "user-search-results.json")));

        final List<GitHubUserSearchResultItem> items =
                call(api -> api.users(GitHubSearchUsersFilter.of("q")).all());

        final List<GitHubUserSearchResultItem> once =
                SearchCatalogFixtures.userSearchResults().items();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/search/users", 2);
    }

    @Test
    void usersWithTextMatches_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/search/users",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubUserSearchResults.class, "user-search-results.json"))
                        .header("Link", "<" + base + "/search/users?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubUserSearchResults.class, "user-search-results.json")));

        final List<GitHubUserSearchResultItem> items = call(
                api -> api.usersWithTextMatches(GitHubSearchUsersFilter.of("q")).all());

        final List<GitHubUserSearchResultItem> once =
                SearchCatalogFixtures.userSearchResults().items();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/search/users", 2);
    }
}
