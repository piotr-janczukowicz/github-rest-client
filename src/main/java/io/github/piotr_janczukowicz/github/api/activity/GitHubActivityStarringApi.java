package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.http.HttpHeaders;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public final class GitHubActivityStarringApi extends GitHubResourceApi {
    private static final String PARAM_ACCEPT = "Accept";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final String MEDIA_APPLICATION_VND_GITHUB_V3_STAR_JSON = "application/vnd.github.v3.star+json";
    private static final PathTemplate LIST_STARGAZERS_FOR_REPO = PathTemplate.of("/repos/{owner}/{repo}/stargazers");
    private static final PathTemplate GET_STARGAZER_COUNT_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/stargazers/count");
    private static final PathTemplate GET_STARGAZER_HISTORY_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/stargazers/history");
    private static final PathTemplate LIST_REPOS_STARRED_BY_AUTHENTICATED_USER = PathTemplate.of("/user/starred");
    private static final PathTemplate CHECK_REPO_IS_STARRED_BY_AUTHENTICATED_U =
            PathTemplate.of("/user/starred/{owner}/{repo}");
    private static final PathTemplate LIST_REPOS_STARRED_BY_USER = PathTemplate.of("/users/{username}/starred");
    private static final JsonType<List<GitHubSimpleUser>> SIMPLE_USER_LIST_TYPE =
            JsonTypes.listOf(GitHubSimpleUser.class);
    private static final JsonType<List<GitHubStargazer>> STARGAZER_LIST_TYPE = JsonTypes.listOf(GitHubStargazer.class);
    private static final JsonType<List<GitHubStargazerHistory>> STARGAZER_HISTORY_LIST_TYPE =
            JsonTypes.listOf(GitHubStargazerHistory.class);
    private static final JsonType<List<GitHubRepository>> REPOSITORY_LIST_TYPE =
            JsonTypes.listOf(GitHubRepository.class);
    private static final JsonType<List<GitHubStarredRepository>> STARRED_REPOSITORY_LIST_TYPE =
            JsonTypes.listOf(GitHubStarredRepository.class);
    private static final GitHubListSpec<GitHubSimpleUser> SIMPLE_USER_SPEC =
            GitHubListSpec.pages(SIMPLE_USER_LIST_TYPE);
    private static final GitHubListSpec<GitHubStargazer> STARGAZER_SPEC = GitHubListSpec.pages(STARGAZER_LIST_TYPE);
    private static final GitHubListSpec<GitHubStargazerHistory> STARGAZER_HISTORY_SPEC =
            GitHubListSpec.pages(STARGAZER_HISTORY_LIST_TYPE);
    private static final GitHubListSpec<GitHubRepository> REPOSITORY_SPEC = GitHubListSpec.pages(REPOSITORY_LIST_TYPE);
    private static final GitHubListSpec<GitHubStarredRepository> STARRED_REPOSITORY_SPEC =
            GitHubListSpec.pages(STARRED_REPOSITORY_LIST_TYPE);

    public GitHubActivityStarringApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List stargazers for repo ({@code GET /repos/{owner}/{repo}/stargazers}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleUser> listStargazersForRepo(final String owner, final String repo)
            throws IOException {
        return listStargazersForRepo(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List stargazers for repo ({@code GET /repos/{owner}/{repo}/stargazers}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleUser> listStargazersForRepo(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_STARGAZERS_FOR_REPO, Map.of(), request, SIMPLE_USER_SPEC, owner, repo);
    }

    /**
     * List stargazers for repo with starred at ({@code GET /repos/{owner}/{repo}/stargazers}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubStargazer> listStargazersForRepoWithStarredAt(final String owner, final String repo)
            throws IOException {
        return listStargazersForRepoWithStarredAt(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List stargazers for repo with starred at ({@code GET /repos/{owner}/{repo}/stargazers}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubStargazer> listStargazersForRepoWithStarredAt(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_STARGAZERS_FOR_REPO,
                Map.of(),
                request,
                STARGAZER_SPEC,
                HttpHeaders.of(PARAM_ACCEPT, MEDIA_APPLICATION_VND_GITHUB_V3_STAR_JSON),
                owner,
                repo);
    }

    /**
     * Get stargazer count for repo ({@code GET /repos/{owner}/{repo}/stargazers/count}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubGetStargazerCountForRepoResponse getStargazerCountForRepo(final String owner, final String repo)
            throws IOException {
        requireFlavor("activity/get-stargazer-count-for-repo", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(
                get(GET_STARGAZER_COUNT_FOR_REPO, owner, repo), GitHubGetStargazerCountForRepoResponse.class);
    }

    /**
     * Get stargazer history for repo ({@code GET /repos/{owner}/{repo}/stargazers/history}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubStargazerHistory> getStargazerHistoryForRepo(final String owner, final String repo)
            throws IOException {
        return getStargazerHistoryForRepo(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * Get stargazer history for repo ({@code GET /repos/{owner}/{repo}/stargazers/history}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubStargazerHistory> getStargazerHistoryForRepo(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireFlavor("activity/get-stargazer-history-for-repo", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return list(GET_STARGAZER_HISTORY_FOR_REPO, Map.of(), request, STARGAZER_HISTORY_SPEC, owner, repo);
    }

    /**
     * List repos starred by authenticated user ({@code GET /user/starred}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepository> listReposStarredByAuthenticatedUser() throws IOException {
        return listReposStarredByAuthenticatedUser(
                GitHubListReposStarredByAuthenticatedUserFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List repos starred by authenticated user ({@code GET /user/starred}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepository> listReposStarredByAuthenticatedUser(final GitHubPageRequest request)
            throws IOException {
        return listReposStarredByAuthenticatedUser(GitHubListReposStarredByAuthenticatedUserFilter.empty(), request);
    }

    /**
     * List repos starred by authenticated user ({@code GET /user/starred}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepository> listReposStarredByAuthenticatedUser(
            final GitHubListReposStarredByAuthenticatedUserFilter filter) throws IOException {
        return listReposStarredByAuthenticatedUser(filter, GitHubPageRequest.byPage());
    }

    /**
     * List repos starred by authenticated user ({@code GET /user/starred}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepository> listReposStarredByAuthenticatedUser(
            final GitHubListReposStarredByAuthenticatedUserFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_REPOS_STARRED_BY_AUTHENTICATED_USER, filter.toQueryParameters(), request, REPOSITORY_SPEC);
    }

    /**
     * List repos starred by authenticated user with starred at ({@code GET /user/starred}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubStarredRepository> listReposStarredByAuthenticatedUserWithStarredAt() throws IOException {
        return listReposStarredByAuthenticatedUserWithStarredAt(
                GitHubListReposStarredByAuthenticatedUserFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List repos starred by authenticated user with starred at ({@code GET /user/starred}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubStarredRepository> listReposStarredByAuthenticatedUserWithStarredAt(
            final GitHubPageRequest request) throws IOException {
        return listReposStarredByAuthenticatedUserWithStarredAt(
                GitHubListReposStarredByAuthenticatedUserFilter.empty(), request);
    }

    /**
     * List repos starred by authenticated user with starred at ({@code GET /user/starred}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubStarredRepository> listReposStarredByAuthenticatedUserWithStarredAt(
            final GitHubListReposStarredByAuthenticatedUserFilter filter) throws IOException {
        return listReposStarredByAuthenticatedUserWithStarredAt(filter, GitHubPageRequest.byPage());
    }

    /**
     * List repos starred by authenticated user with starred at ({@code GET /user/starred}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubStarredRepository> listReposStarredByAuthenticatedUserWithStarredAt(
            final GitHubListReposStarredByAuthenticatedUserFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_REPOS_STARRED_BY_AUTHENTICATED_USER,
                filter.toQueryParameters(),
                request,
                STARRED_REPOSITORY_SPEC,
                HttpHeaders.of(PARAM_ACCEPT, MEDIA_APPLICATION_VND_GITHUB_V3_STAR_JSON));
    }

    /**
     * Check repo is starred by authenticated user ({@code GET /user/starred/{owner}/{repo}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return whether the resource exists
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public boolean checkRepoIsStarredByAuthenticatedUser(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.exists(get(CHECK_REPO_IS_STARRED_BY_AUTHENTICATED_U, owner, repo));
    }

    /**
     * Star repo for authenticated user ({@code PUT /user/starred/{owner}/{repo}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void starRepoForAuthenticatedUser(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(put(CHECK_REPO_IS_STARRED_BY_AUTHENTICATED_U, owner, repo));
    }

    /**
     * Unstar repo for authenticated user ({@code DELETE /user/starred/{owner}/{repo}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void unstarRepoForAuthenticatedUser(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(CHECK_REPO_IS_STARRED_BY_AUTHENTICATED_U, owner, repo));
    }

    /**
     * List repos starred by user ({@code GET /users/{username}/starred}).
     *
     * @param username the username
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepository> listReposStarredByUser(final String username) throws IOException {
        return listReposStarredByUser(username, GitHubListReposStarredByUserFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List repos starred by user ({@code GET /users/{username}/starred}).
     *
     * @param username the username
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepository> listReposStarredByUser(final String username, final GitHubPageRequest request)
            throws IOException {
        return listReposStarredByUser(username, GitHubListReposStarredByUserFilter.empty(), request);
    }

    /**
     * List repos starred by user ({@code GET /users/{username}/starred}).
     *
     * @param username the username
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepository> listReposStarredByUser(
            final String username, final GitHubListReposStarredByUserFilter filter) throws IOException {
        return listReposStarredByUser(username, filter, GitHubPageRequest.byPage());
    }

    /**
     * List repos starred by user ({@code GET /users/{username}/starred}).
     *
     * @param username the username
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepository> listReposStarredByUser(
            final String username, final GitHubListReposStarredByUserFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(username, "username");
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_REPOS_STARRED_BY_USER, filter.toQueryParameters(), request, REPOSITORY_SPEC, username);
    }

    /**
     * List repos starred by user with starred at ({@code GET /users/{username}/starred}).
     *
     * @param username the username
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubStarredRepository> listReposStarredByUserWithStarredAt(final String username)
            throws IOException {
        return listReposStarredByUserWithStarredAt(
                username, GitHubListReposStarredByUserFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List repos starred by user with starred at ({@code GET /users/{username}/starred}).
     *
     * @param username the username
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubStarredRepository> listReposStarredByUserWithStarredAt(
            final String username, final GitHubPageRequest request) throws IOException {
        return listReposStarredByUserWithStarredAt(username, GitHubListReposStarredByUserFilter.empty(), request);
    }

    /**
     * List repos starred by user with starred at ({@code GET /users/{username}/starred}).
     *
     * @param username the username
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubStarredRepository> listReposStarredByUserWithStarredAt(
            final String username, final GitHubListReposStarredByUserFilter filter) throws IOException {
        return listReposStarredByUserWithStarredAt(username, filter, GitHubPageRequest.byPage());
    }

    /**
     * List repos starred by user with starred at ({@code GET /users/{username}/starred}).
     *
     * @param username the username
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubStarredRepository> listReposStarredByUserWithStarredAt(
            final String username, final GitHubListReposStarredByUserFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(username, "username");
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_REPOS_STARRED_BY_USER,
                filter.toQueryParameters(),
                request,
                STARRED_REPOSITORY_SPEC,
                HttpHeaders.of(PARAM_ACCEPT, MEDIA_APPLICATION_VND_GITHUB_V3_STAR_JSON),
                username);
    }
}
