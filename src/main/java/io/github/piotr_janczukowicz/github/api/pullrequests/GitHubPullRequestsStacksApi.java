package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public final class GitHubPullRequestsStacksApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST = PathTemplate.of("/repos/{owner}/{repo}/stacks");
    private static final PathTemplate GET = PathTemplate.of("/repos/{owner}/{repo}/stacks/{stack_number}");
    private static final PathTemplate ADD = PathTemplate.of("/repos/{owner}/{repo}/stacks/{stack_number}/add");
    private static final PathTemplate UNSTACK = PathTemplate.of("/repos/{owner}/{repo}/stacks/{stack_number}/unstack");
    private static final JsonType<List<GitHubPullRequestStackMinimal>> PULL_REQUEST_STACK_MINIMAL_LIST_TYPE =
            JsonTypes.listOf(GitHubPullRequestStackMinimal.class);
    private static final GitHubListSpec<GitHubPullRequestStackMinimal> PULL_REQUEST_STACK_MINIMAL_SPEC =
            GitHubListSpec.pages(PULL_REQUEST_STACK_MINIMAL_LIST_TYPE);

    public GitHubPullRequestsStacksApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List ({@code GET /repos/{owner}/{repo}/stacks}).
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
    public GitHubPage<GitHubPullRequestStackMinimal> list(final String owner, final String repo) throws IOException {
        return list(owner, repo, GitHubListPullRequestStacksFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List ({@code GET /repos/{owner}/{repo}/stacks}).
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
    public GitHubPage<GitHubPullRequestStackMinimal> list(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return list(owner, repo, GitHubListPullRequestStacksFilter.empty(), request);
    }

    /**
     * List ({@code GET /repos/{owner}/{repo}/stacks}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubPullRequestStackMinimal> list(
            final String owner, final String repo, final GitHubListPullRequestStacksFilter filter) throws IOException {
        return list(owner, repo, filter, GitHubPageRequest.byPage());
    }

    /**
     * List ({@code GET /repos/{owner}/{repo}/stacks}).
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
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubPullRequestStackMinimal> list(
            final String owner,
            final String repo,
            final GitHubListPullRequestStacksFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("pull-request-stacks/list", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(LIST, filter.toQueryParameters(), request, PULL_REQUEST_STACK_MINIMAL_SPEC, owner, repo);
    }

    /**
     * Create ({@code POST /repos/{owner}/{repo}/stacks}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPullRequestStackDetail create(
            final String owner, final String repo, final GitHubCreatePullRequestStackPayload payload)
            throws IOException {
        requireFlavor("pull-request-stacks/create", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST, owner, repo), payload), GitHubPullRequestStackDetail.class);
    }

    /**
     * Get ({@code GET /repos/{owner}/{repo}/stacks/{stack_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param stackNumber the stack number
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubPullRequestStackDetail> get(final String owner, final String repo, final long stackNumber)
            throws IOException {
        requireFlavor("pull-request-stacks/get", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET, owner, repo, stackNumber), GitHubPullRequestStackDetail.class);
    }

    /**
     * Add ({@code POST /repos/{owner}/{repo}/stacks/{stack_number}/add}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param stackNumber the stack number
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPullRequestStackDetail add(
            final String owner,
            final String repo,
            final long stackNumber,
            final GitHubAddPullRequestsToStackPayload payload)
            throws IOException {
        requireFlavor("pull-request-stacks/add", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(ADD, owner, repo, stackNumber), payload), GitHubPullRequestStackDetail.class);
    }

    /**
     * Unstack ({@code POST /repos/{owner}/{repo}/stacks/{stack_number}/unstack}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param stackNumber the stack number
     * @return the resource, or empty when GitHub answers with no body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubPullRequestStackDetail> unstack(final String owner, final String repo, final long stackNumber)
            throws IOException {
        requireFlavor("pull-request-stacks/unstack", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetchOptional(post(UNSTACK, owner, repo, stackNumber), GitHubPullRequestStackDetail.class);
    }
}
