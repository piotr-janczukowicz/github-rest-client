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
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKind;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public final class GitHubPullRequestsArtifactsApi extends GitHubResourceApi {
    private static final String PARAM_IDENTIFIER = "identifier";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_PULL_REQUEST_ARTIFACTS =
            PathTemplate.of("/repos/{owner}/{repo}/pulls/{pull_number}/artifacts");
    private static final PathTemplate GET_PULL_REQUEST_ARTIFACT =
            PathTemplate.of("/repos/{owner}/{repo}/pulls/{pull_number}/artifacts/{identifier}");
    private static final JsonType<List<GitHubPullRequestArtifact>> PULL_REQUEST_ARTIFACT_LIST_TYPE =
            JsonTypes.listOf(GitHubPullRequestArtifact.class);
    private static final GitHubListSpec<GitHubPullRequestArtifact> PULL_REQUEST_ARTIFACT_SPEC =
            GitHubListSpec.pages(PULL_REQUEST_ARTIFACT_LIST_TYPE);

    public GitHubPullRequestsArtifactsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List pull request artifacts ({@code GET /repos/{owner}/{repo}/pulls/{pull_number}/artifacts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubPullRequestArtifact> listPullRequestArtifacts(
            final String owner, final String repo, final long pullNumber) throws IOException {
        return listPullRequestArtifacts(
                owner, repo, pullNumber, GitHubListPullRequestArtifactsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List pull request artifacts ({@code GET /repos/{owner}/{repo}/pulls/{pull_number}/artifacts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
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
    public GitHubPage<GitHubPullRequestArtifact> listPullRequestArtifacts(
            final String owner, final String repo, final long pullNumber, final GitHubPageRequest request)
            throws IOException {
        return listPullRequestArtifacts(owner, repo, pullNumber, GitHubListPullRequestArtifactsFilter.empty(), request);
    }

    /**
     * List pull request artifacts ({@code GET /repos/{owner}/{repo}/pulls/{pull_number}/artifacts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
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
    public GitHubPage<GitHubPullRequestArtifact> listPullRequestArtifacts(
            final String owner,
            final String repo,
            final long pullNumber,
            final GitHubListPullRequestArtifactsFilter filter)
            throws IOException {
        return listPullRequestArtifacts(owner, repo, pullNumber, filter, GitHubPageRequest.byPage());
    }

    /**
     * List pull request artifacts ({@code GET /repos/{owner}/{repo}/pulls/{pull_number}/artifacts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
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
    public GitHubPage<GitHubPullRequestArtifact> listPullRequestArtifacts(
            final String owner,
            final String repo,
            final long pullNumber,
            final GitHubListPullRequestArtifactsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("pulls/list-pull-request-artifacts", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(
                LIST_PULL_REQUEST_ARTIFACTS,
                filter.toQueryParameters(),
                request,
                PULL_REQUEST_ARTIFACT_SPEC,
                owner,
                repo,
                pullNumber);
    }

    /**
     * Get pull request artifact ({@code GET /repos/{owner}/{repo}/pulls/{pull_number}/artifacts/{identifier}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @param identifier the identifier
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code identifier} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubGetPullRequestArtifactResponse> getPullRequestArtifact(
            final String owner, final String repo, final long pullNumber, final String identifier) throws IOException {
        return getPullRequestArtifact(owner, repo, pullNumber, identifier, GitHubPageRequest.none());
    }

    /**
     * Get pull request artifact ({@code GET /repos/{owner}/{repo}/pulls/{pull_number}/artifacts/{identifier}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @param identifier the identifier
     * @param request the page to start at
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code identifier} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubGetPullRequestArtifactResponse> getPullRequestArtifact(
            final String owner,
            final String repo,
            final long pullNumber,
            final String identifier,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("pulls/get-pull-request-artifact", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(identifier, PARAM_IDENTIFIER);
        requireNonNull(request, "request");
        return caller.find(
                caller.pageParameters(
                        get(GET_PULL_REQUEST_ARTIFACT, owner, repo, pullNumber, identifier),
                        request,
                        Set.of(GitHubPageRequestKind.PAGE)),
                GitHubGetPullRequestArtifactResponse.class);
    }

    /**
     * Create or update pull request artifact ({@code PUT
     * /repos/{owner}/{repo}/pulls/{pull_number}/artifacts/{identifier}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @param identifier the identifier
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code identifier} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPullRequestArtifact createOrUpdatePullRequestArtifact(
            final String owner,
            final String repo,
            final long pullNumber,
            final String identifier,
            final GitHubCreateOrUpdatePullRequestArtifactPayload payload)
            throws IOException {
        requireFlavor("pulls/create-or-update-pull-request-artifact", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(identifier, PARAM_IDENTIFIER);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(GET_PULL_REQUEST_ARTIFACT, owner, repo, pullNumber, identifier), payload),
                GitHubPullRequestArtifact.class);
    }

    /**
     * Update pull request artifact ({@code PATCH /repos/{owner}/{repo}/pulls/{pull_number}/artifacts/{identifier}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @param identifier the identifier
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code identifier} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPullRequestArtifact updatePullRequestArtifact(
            final String owner,
            final String repo,
            final long pullNumber,
            final String identifier,
            final GitHubUpdatePullRequestArtifactPayload payload)
            throws IOException {
        requireFlavor("pulls/update-pull-request-artifact", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(identifier, PARAM_IDENTIFIER);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(GET_PULL_REQUEST_ARTIFACT, owner, repo, pullNumber, identifier), payload),
                GitHubPullRequestArtifact.class);
    }

    /**
     * Delete pull request artifact ({@code DELETE /repos/{owner}/{repo}/pulls/{pull_number}/artifacts/{identifier}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @param identifier the identifier
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code identifier} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deletePullRequestArtifact(
            final String owner, final String repo, final long pullNumber, final String identifier) throws IOException {
        requireFlavor("pulls/delete-pull-request-artifact", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(identifier, PARAM_IDENTIFIER);
        caller.send(delete(GET_PULL_REQUEST_ARTIFACT, owner, repo, pullNumber, identifier));
    }
}
