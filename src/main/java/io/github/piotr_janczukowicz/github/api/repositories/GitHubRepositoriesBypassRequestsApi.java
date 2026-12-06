package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubPushRuleBypassRequest;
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

public final class GitHubRepositoriesBypassRequestsApi extends GitHubResourceApi {
    private static final PathTemplate LIST_REPO_PUSH_BYPASS_REQUESTS =
            PathTemplate.of("/repos/{owner}/{repo}/bypass-requests/push-rules");
    private static final PathTemplate GET_REPO_PUSH_BYPASS_REQUEST =
            PathTemplate.of("/repos/{owner}/{repo}/bypass-requests/push-rules/{bypass_request_number}");
    private static final JsonType<List<GitHubPushRuleBypassRequest>> PUSH_RULE_BYPASS_REQUEST_LIST_TYPE =
            JsonTypes.listOf(GitHubPushRuleBypassRequest.class);
    private static final GitHubListSpec<GitHubPushRuleBypassRequest> PUSH_RULE_BYPASS_REQUEST_SPEC =
            GitHubListSpec.pages(PUSH_RULE_BYPASS_REQUEST_LIST_TYPE);

    public GitHubRepositoriesBypassRequestsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List repo push bypass requests ({@code GET /repos/{owner}/{repo}/bypass-requests/push-rules}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubPushRuleBypassRequest> listRepoPushBypassRequests(final String owner, final String repo)
            throws IOException {
        return listRepoPushBypassRequests(
                owner, repo, GitHubListRepoPushBypassRequestsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List repo push bypass requests ({@code GET /repos/{owner}/{repo}/bypass-requests/push-rules}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubPushRuleBypassRequest> listRepoPushBypassRequests(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listRepoPushBypassRequests(owner, repo, GitHubListRepoPushBypassRequestsFilter.empty(), request);
    }

    /**
     * List repo push bypass requests ({@code GET /repos/{owner}/{repo}/bypass-requests/push-rules}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubPushRuleBypassRequest> listRepoPushBypassRequests(
            final String owner, final String repo, final GitHubListRepoPushBypassRequestsFilter filter)
            throws IOException {
        return listRepoPushBypassRequests(owner, repo, filter, GitHubPageRequest.byPage());
    }

    /**
     * List repo push bypass requests ({@code GET /repos/{owner}/{repo}/bypass-requests/push-rules}).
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
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubPushRuleBypassRequest> listRepoPushBypassRequests(
            final String owner,
            final String repo,
            final GitHubListRepoPushBypassRequestsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("repos/list-repo-push-bypass-requests", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(
                LIST_REPO_PUSH_BYPASS_REQUESTS,
                filter.toQueryParameters(),
                request,
                PUSH_RULE_BYPASS_REQUEST_SPEC,
                owner,
                repo);
    }

    /**
     * Get repo push bypass request ({@code GET
     * /repos/{owner}/{repo}/bypass-requests/push-rules/{bypass_request_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param bypassRequestNumber the bypass request number
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public Optional<GitHubPushRuleBypassRequest> getRepoPushBypassRequest(
            final String owner, final String repo, final long bypassRequestNumber) throws IOException {
        requireFlavor("repos/get-repo-push-bypass-request", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        return caller.find(
                get(GET_REPO_PUSH_BYPASS_REQUEST, owner, repo, bypassRequestNumber), GitHubPushRuleBypassRequest.class);
    }
}
