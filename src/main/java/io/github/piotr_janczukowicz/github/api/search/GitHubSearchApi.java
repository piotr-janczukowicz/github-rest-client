package io.github.piotr_janczukowicz.github.api.search;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.pagination.GitHubListSpec;
import io.github.piotr_janczukowicz.github.pagination.GitHubIssueSearchType;
import io.github.piotr_janczukowicz.github.pagination.GitHubLexicalFallbackReason;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.http.HttpHeaders;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;

public final class GitHubSearchApi extends GitHubResourceApi {
    private static final String PARAM_ACCEPT = "Accept";
    private static final String MEDIA_APPLICATION_VND_GITHUB_TEXT_MATCH_JSON = "application/vnd.github.text-match+json";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate CODE = PathTemplate.of("/search/code");
    private static final PathTemplate COMMITS = PathTemplate.of("/search/commits");
    private static final PathTemplate ISSUES_AND_PULL_REQUESTS = PathTemplate.of("/search/issues");
    private static final PathTemplate LABELS = PathTemplate.of("/search/labels");
    private static final PathTemplate REPOS = PathTemplate.of("/search/repositories");
    private static final PathTemplate TOPICS = PathTemplate.of("/search/topics");
    private static final PathTemplate USERS = PathTemplate.of("/search/users");
    private static final GitHubListSpec<GitHubCodeSearchResultItem> CODE_SEARCH_RESULTS_SPEC = GitHubListSpec.search(
            GitHubCodeSearchResults.class,
            GitHubCodeSearchResults::items,
            GitHubCodeSearchResults::totalCount,
            GitHubCodeSearchResults::incompleteResults);
    private static final GitHubListSpec<GitHubCommitSearchResultItem> COMMIT_SEARCH_RESULTS_SPEC =
            GitHubListSpec.search(
                    GitHubCommitSearchResults.class,
                    GitHubCommitSearchResults::items,
                    GitHubCommitSearchResults::totalCount,
                    GitHubCommitSearchResults::incompleteResults);
    private static final GitHubListSpec<GitHubIssueSearchResultItem> ISSUE_SEARCH_RESULTS_SPEC = GitHubListSpec.search(
            GitHubIssueSearchResults.class,
            GitHubIssueSearchResults::items,
            GitHubIssueSearchResults::totalCount,
            GitHubIssueSearchResults::incompleteResults,
            w -> GitHubIssueSearchType.of(w.searchType().value()),
            w -> Optional.ofNullable(w.lexicalFallbackReason())
                    .map(reasons -> reasons.stream()
                            .map(reason -> GitHubLexicalFallbackReason.of(reason.value()))
                            .toList())
                    .orElse(null));
    private static final GitHubListSpec<GitHubLabelSearchResultItem> LABEL_SEARCH_RESULTS_SPEC = GitHubListSpec.search(
            GitHubLabelSearchResults.class,
            GitHubLabelSearchResults::items,
            GitHubLabelSearchResults::totalCount,
            GitHubLabelSearchResults::incompleteResults);
    private static final GitHubListSpec<GitHubRepoSearchResultItem> REPO_SEARCH_RESULTS_SPEC = GitHubListSpec.search(
            GitHubRepoSearchResults.class,
            GitHubRepoSearchResults::items,
            GitHubRepoSearchResults::totalCount,
            GitHubRepoSearchResults::incompleteResults);
    private static final GitHubListSpec<GitHubTopicSearchResultItem> TOPIC_SEARCH_RESULTS_SPEC = GitHubListSpec.search(
            GitHubTopicSearchResults.class,
            GitHubTopicSearchResults::items,
            GitHubTopicSearchResults::totalCount,
            GitHubTopicSearchResults::incompleteResults);
    private static final GitHubListSpec<GitHubUserSearchResultItem> USER_SEARCH_RESULTS_SPEC = GitHubListSpec.search(
            GitHubUserSearchResults.class,
            GitHubUserSearchResults::items,
            GitHubUserSearchResults::totalCount,
            GitHubUserSearchResults::incompleteResults);

    public GitHubSearchApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Code ({@code GET /search/code}).
     *
     * @param filter the query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCodeSearchResultItem> code(final GitHubSearchCodeFilter filter) throws IOException {
        return code(filter, GitHubPageRequest.byPage());
    }

    /**
     * Code ({@code GET /search/code}).
     *
     * @param filter the query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCodeSearchResultItem> code(
            final GitHubSearchCodeFilter filter, final GitHubPageRequest request) throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(CODE, filter.toQueryParameters(), request, CODE_SEARCH_RESULTS_SPEC);
    }

    /**
     * Code with text matches ({@code GET /search/code}).
     *
     * @param filter the query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCodeSearchResultItem> codeWithTextMatches(final GitHubSearchCodeFilter filter)
            throws IOException {
        return codeWithTextMatches(filter, GitHubPageRequest.byPage());
    }

    /**
     * Code with text matches ({@code GET /search/code}).
     *
     * @param filter the query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCodeSearchResultItem> codeWithTextMatches(
            final GitHubSearchCodeFilter filter, final GitHubPageRequest request) throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                CODE,
                filter.toQueryParameters(),
                request,
                CODE_SEARCH_RESULTS_SPEC,
                HttpHeaders.of(PARAM_ACCEPT, MEDIA_APPLICATION_VND_GITHUB_TEXT_MATCH_JSON));
    }

    /**
     * Commits ({@code GET /search/commits}).
     *
     * @param filter the query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCommitSearchResultItem> commits(final GitHubSearchCommitsFilter filter) throws IOException {
        return commits(filter, GitHubPageRequest.byPage());
    }

    /**
     * Commits ({@code GET /search/commits}).
     *
     * @param filter the query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCommitSearchResultItem> commits(
            final GitHubSearchCommitsFilter filter, final GitHubPageRequest request) throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(COMMITS, filter.toQueryParameters(), request, COMMIT_SEARCH_RESULTS_SPEC);
    }

    /**
     * Commits with text matches ({@code GET /search/commits}).
     *
     * @param filter the query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCommitSearchResultItem> commitsWithTextMatches(final GitHubSearchCommitsFilter filter)
            throws IOException {
        return commitsWithTextMatches(filter, GitHubPageRequest.byPage());
    }

    /**
     * Commits with text matches ({@code GET /search/commits}).
     *
     * @param filter the query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCommitSearchResultItem> commitsWithTextMatches(
            final GitHubSearchCommitsFilter filter, final GitHubPageRequest request) throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                COMMITS,
                filter.toQueryParameters(),
                request,
                COMMIT_SEARCH_RESULTS_SPEC,
                HttpHeaders.of(PARAM_ACCEPT, MEDIA_APPLICATION_VND_GITHUB_TEXT_MATCH_JSON));
    }

    /**
     * Issues and pull requests ({@code GET /search/issues}).
     *
     * @param filter the query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssueSearchResultItem> issuesAndPullRequests(final GitHubSearchIssuesFilter filter)
            throws IOException {
        return issuesAndPullRequests(filter, GitHubPageRequest.byPage());
    }

    /**
     * Issues and pull requests ({@code GET /search/issues}).
     *
     * @param filter the query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssueSearchResultItem> issuesAndPullRequests(
            final GitHubSearchIssuesFilter filter, final GitHubPageRequest request) throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(ISSUES_AND_PULL_REQUESTS, filter.toQueryParameters(), request, ISSUE_SEARCH_RESULTS_SPEC);
    }

    /**
     * Issues and pull requests with text matches ({@code GET /search/issues}).
     *
     * @param filter the query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssueSearchResultItem> issuesAndPullRequestsWithTextMatches(
            final GitHubSearchIssuesFilter filter) throws IOException {
        return issuesAndPullRequestsWithTextMatches(filter, GitHubPageRequest.byPage());
    }

    /**
     * Issues and pull requests with text matches ({@code GET /search/issues}).
     *
     * @param filter the query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIssueSearchResultItem> issuesAndPullRequestsWithTextMatches(
            final GitHubSearchIssuesFilter filter, final GitHubPageRequest request) throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                ISSUES_AND_PULL_REQUESTS,
                filter.toQueryParameters(),
                request,
                ISSUE_SEARCH_RESULTS_SPEC,
                HttpHeaders.of(PARAM_ACCEPT, MEDIA_APPLICATION_VND_GITHUB_TEXT_MATCH_JSON));
    }

    /**
     * Labels ({@code GET /search/labels}).
     *
     * @param filter the query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubLabelSearchResultItem> labels(final GitHubSearchLabelsFilter filter) throws IOException {
        return labels(filter, GitHubPageRequest.byPage());
    }

    /**
     * Labels ({@code GET /search/labels}).
     *
     * @param filter the query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubLabelSearchResultItem> labels(
            final GitHubSearchLabelsFilter filter, final GitHubPageRequest request) throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LABELS, filter.toQueryParameters(), request, LABEL_SEARCH_RESULTS_SPEC);
    }

    /**
     * Labels with text matches ({@code GET /search/labels}).
     *
     * @param filter the query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubLabelSearchResultItem> labelsWithTextMatches(final GitHubSearchLabelsFilter filter)
            throws IOException {
        return labelsWithTextMatches(filter, GitHubPageRequest.byPage());
    }

    /**
     * Labels with text matches ({@code GET /search/labels}).
     *
     * @param filter the query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubLabelSearchResultItem> labelsWithTextMatches(
            final GitHubSearchLabelsFilter filter, final GitHubPageRequest request) throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LABELS,
                filter.toQueryParameters(),
                request,
                LABEL_SEARCH_RESULTS_SPEC,
                HttpHeaders.of(PARAM_ACCEPT, MEDIA_APPLICATION_VND_GITHUB_TEXT_MATCH_JSON));
    }

    /**
     * Repos ({@code GET /search/repositories}).
     *
     * @param filter the query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepoSearchResultItem> repos(final GitHubSearchReposFilter filter) throws IOException {
        return repos(filter, GitHubPageRequest.byPage());
    }

    /**
     * Repos ({@code GET /search/repositories}).
     *
     * @param filter the query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepoSearchResultItem> repos(
            final GitHubSearchReposFilter filter, final GitHubPageRequest request) throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(REPOS, filter.toQueryParameters(), request, REPO_SEARCH_RESULTS_SPEC);
    }

    /**
     * Repos with text matches ({@code GET /search/repositories}).
     *
     * @param filter the query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepoSearchResultItem> reposWithTextMatches(final GitHubSearchReposFilter filter)
            throws IOException {
        return reposWithTextMatches(filter, GitHubPageRequest.byPage());
    }

    /**
     * Repos with text matches ({@code GET /search/repositories}).
     *
     * @param filter the query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepoSearchResultItem> reposWithTextMatches(
            final GitHubSearchReposFilter filter, final GitHubPageRequest request) throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                REPOS,
                filter.toQueryParameters(),
                request,
                REPO_SEARCH_RESULTS_SPEC,
                HttpHeaders.of(PARAM_ACCEPT, MEDIA_APPLICATION_VND_GITHUB_TEXT_MATCH_JSON));
    }

    /**
     * Topics ({@code GET /search/topics}).
     *
     * @param filter the query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubTopicSearchResultItem> topics(final GitHubSearchTopicsFilter filter) throws IOException {
        return topics(filter, GitHubPageRequest.byPage());
    }

    /**
     * Topics ({@code GET /search/topics}).
     *
     * @param filter the query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubTopicSearchResultItem> topics(
            final GitHubSearchTopicsFilter filter, final GitHubPageRequest request) throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(TOPICS, filter.toQueryParameters(), request, TOPIC_SEARCH_RESULTS_SPEC);
    }

    /**
     * Topics with text matches ({@code GET /search/topics}).
     *
     * @param filter the query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubTopicSearchResultItem> topicsWithTextMatches(final GitHubSearchTopicsFilter filter)
            throws IOException {
        return topicsWithTextMatches(filter, GitHubPageRequest.byPage());
    }

    /**
     * Topics with text matches ({@code GET /search/topics}).
     *
     * @param filter the query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubTopicSearchResultItem> topicsWithTextMatches(
            final GitHubSearchTopicsFilter filter, final GitHubPageRequest request) throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                TOPICS,
                filter.toQueryParameters(),
                request,
                TOPIC_SEARCH_RESULTS_SPEC,
                HttpHeaders.of(PARAM_ACCEPT, MEDIA_APPLICATION_VND_GITHUB_TEXT_MATCH_JSON));
    }

    /**
     * Users ({@code GET /search/users}).
     *
     * @param filter the query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubUserSearchResultItem> users(final GitHubSearchUsersFilter filter) throws IOException {
        return users(filter, GitHubPageRequest.byPage());
    }

    /**
     * Users ({@code GET /search/users}).
     *
     * @param filter the query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubUserSearchResultItem> users(
            final GitHubSearchUsersFilter filter, final GitHubPageRequest request) throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(USERS, filter.toQueryParameters(), request, USER_SEARCH_RESULTS_SPEC);
    }

    /**
     * Users with text matches ({@code GET /search/users}).
     *
     * @param filter the query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubUserSearchResultItem> usersWithTextMatches(final GitHubSearchUsersFilter filter)
            throws IOException {
        return usersWithTextMatches(filter, GitHubPageRequest.byPage());
    }

    /**
     * Users with text matches ({@code GET /search/users}).
     *
     * @param filter the query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubUserSearchResultItem> usersWithTextMatches(
            final GitHubSearchUsersFilter filter, final GitHubPageRequest request) throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                USERS,
                filter.toQueryParameters(),
                request,
                USER_SEARCH_RESULTS_SPEC,
                HttpHeaders.of(PARAM_ACCEPT, MEDIA_APPLICATION_VND_GITHUB_TEXT_MATCH_JSON));
    }
}
