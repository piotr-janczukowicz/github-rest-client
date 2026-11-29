package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubFullRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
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

public final class GitHubRepositoriesForksApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_FORKS = PathTemplate.of("/repos/{owner}/{repo}/forks");
    private static final JsonType<List<GitHubMinimalRepository>> MINIMAL_REPOSITORY_LIST_TYPE =
            JsonTypes.listOf(GitHubMinimalRepository.class);
    private static final GitHubListSpec<GitHubMinimalRepository> MINIMAL_REPOSITORY_SPEC =
            GitHubListSpec.pages(MINIMAL_REPOSITORY_LIST_TYPE);

    public GitHubRepositoriesForksApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List forks ({@code GET /repos/{owner}/{repo}/forks}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listForks(final String owner, final String repo) throws IOException {
        return listForks(owner, repo, GitHubListForksFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List forks ({@code GET /repos/{owner}/{repo}/forks}).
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
    public GitHubPage<GitHubMinimalRepository> listForks(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listForks(owner, repo, GitHubListForksFilter.empty(), request);
    }

    /**
     * List forks ({@code GET /repos/{owner}/{repo}/forks}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listForks(
            final String owner, final String repo, final GitHubListForksFilter filter) throws IOException {
        return listForks(owner, repo, filter, GitHubPageRequest.byPage());
    }

    /**
     * List forks ({@code GET /repos/{owner}/{repo}/forks}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listForks(
            final String owner, final String repo, final GitHubListForksFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return pageList(LIST_FORKS, filter.toQueryParameters(), request, MINIMAL_REPOSITORY_SPEC, owner, repo);
    }

    /**
     * Create fork ({@code POST /repos/{owner}/{repo}/forks}).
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
    public GitHubFullRepository createFork(final String owner, final String repo, final GitHubCreateForkPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST_FORKS, owner, repo), payload), GitHubFullRepository.class);
    }

    /**
     * Create fork ({@code POST /repos/{owner}/{repo}/forks}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubFullRepository createFork(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(post(LIST_FORKS, owner, repo), GitHubFullRepository.class);
    }
}
