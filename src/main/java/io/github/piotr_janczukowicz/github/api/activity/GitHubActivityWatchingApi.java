package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.pagination.GitHubListSpec;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class GitHubActivityWatchingApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate LIST_WATCHERS_FOR_REPO = PathTemplate.of("/repos/{owner}/{repo}/subscribers");
    private static final PathTemplate GET_REPO_SUBSCRIPTION = PathTemplate.of("/repos/{owner}/{repo}/subscription");
    private static final PathTemplate LIST_WATCHED_REPOS_FOR_AUTHENTICATED_USE = PathTemplate.of("/user/subscriptions");
    private static final PathTemplate LIST_REPOS_WATCHED_BY_USER = PathTemplate.of("/users/{username}/subscriptions");
    private static final JsonType<List<GitHubSimpleUser>> SIMPLE_USER_LIST_TYPE =
            JsonTypes.listOf(GitHubSimpleUser.class);
    private static final JsonType<List<GitHubMinimalRepository>> MINIMAL_REPOSITORY_LIST_TYPE =
            JsonTypes.listOf(GitHubMinimalRepository.class);
    private static final GitHubListSpec<GitHubSimpleUser> SIMPLE_USER_SPEC =
            GitHubListSpec.pages(SIMPLE_USER_LIST_TYPE);
    private static final GitHubListSpec<GitHubMinimalRepository> MINIMAL_REPOSITORY_SPEC =
            GitHubListSpec.pages(MINIMAL_REPOSITORY_LIST_TYPE);

    public GitHubActivityWatchingApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List watchers for repo ({@code GET /repos/{owner}/{repo}/subscribers}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleUser> listWatchersForRepo(final String owner, final String repo) throws IOException {
        return listWatchersForRepo(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List watchers for repo ({@code GET /repos/{owner}/{repo}/subscribers}).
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
    public GitHubPage<GitHubSimpleUser> listWatchersForRepo(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_WATCHERS_FOR_REPO, Map.of(), request, SIMPLE_USER_SPEC, owner, repo);
    }

    /**
     * Get repo subscription ({@code GET /repos/{owner}/{repo}/subscription}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubRepositorySubscription> getRepoSubscription(final String owner, final String repo)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_REPO_SUBSCRIPTION, owner, repo), GitHubRepositorySubscription.class);
    }

    /**
     * Set repo subscription ({@code PUT /repos/{owner}/{repo}/subscription}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @SuppressWarnings("PMD.LinguisticNaming")
    public GitHubRepositorySubscription setRepoSubscription(
            final String owner, final String repo, final GitHubSetRepoSubscriptionPayload payload) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(GET_REPO_SUBSCRIPTION, owner, repo), payload), GitHubRepositorySubscription.class);
    }

    /**
     * Set repo subscription ({@code PUT /repos/{owner}/{repo}/subscription}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @SuppressWarnings("PMD.LinguisticNaming")
    public GitHubRepositorySubscription setRepoSubscription(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(put(GET_REPO_SUBSCRIPTION, owner, repo), GitHubRepositorySubscription.class);
    }

    /**
     * Delete repo subscription ({@code DELETE /repos/{owner}/{repo}/subscription}).
     *
     * @param owner the owner
     * @param repo the repo
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteRepoSubscription(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(GET_REPO_SUBSCRIPTION, owner, repo));
    }

    /**
     * List watched repos for authenticated user ({@code GET /user/subscriptions}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listWatchedReposForAuthenticatedUser() throws IOException {
        return listWatchedReposForAuthenticatedUser(GitHubPageRequest.byPage());
    }

    /**
     * List watched repos for authenticated user ({@code GET /user/subscriptions}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listWatchedReposForAuthenticatedUser(final GitHubPageRequest request)
            throws IOException {
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_WATCHED_REPOS_FOR_AUTHENTICATED_USE, Map.of(), request, MINIMAL_REPOSITORY_SPEC);
    }

    /**
     * List repos watched by user ({@code GET /users/{username}/subscriptions}).
     *
     * @param username the username
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listReposWatchedByUser(final String username) throws IOException {
        return listReposWatchedByUser(username, GitHubPageRequest.byPage());
    }

    /**
     * List repos watched by user ({@code GET /users/{username}/subscriptions}).
     *
     * @param username the username
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listReposWatchedByUser(
            final String username, final GitHubPageRequest request) throws IOException {
        requireNotBlank(username, "username");
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_REPOS_WATCHED_BY_USER, Map.of(), request, MINIMAL_REPOSITORY_SPEC, username);
    }
}
