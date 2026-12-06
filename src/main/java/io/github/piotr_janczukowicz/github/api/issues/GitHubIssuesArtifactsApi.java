package io.github.piotr_janczukowicz.github.api.issues;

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

public final class GitHubIssuesArtifactsApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_ISSUE_ARTIFACTS =
            PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/artifacts");
    private static final PathTemplate GET_ISSUE_ARTIFACT =
            PathTemplate.of("/repos/{owner}/{repo}/issues/{issue_number}/artifacts/{artifact_number}");
    private static final JsonType<List<GitHubIssueArtifact>> ISSUE_ARTIFACT_LIST_TYPE =
            JsonTypes.listOf(GitHubIssueArtifact.class);
    private static final GitHubListSpec<GitHubIssueArtifact> ISSUE_ARTIFACT_SPEC =
            GitHubListSpec.pages(ISSUE_ARTIFACT_LIST_TYPE);

    public GitHubIssuesArtifactsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List issue artifacts ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/artifacts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubIssueArtifact> listIssueArtifacts(
            final String owner, final String repo, final long issueNumber) throws IOException {
        return listIssueArtifacts(
                owner, repo, issueNumber, GitHubListIssueArtifactsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List issue artifacts ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/artifacts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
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
    public GitHubPage<GitHubIssueArtifact> listIssueArtifacts(
            final String owner, final String repo, final long issueNumber, final GitHubPageRequest request)
            throws IOException {
        return listIssueArtifacts(owner, repo, issueNumber, GitHubListIssueArtifactsFilter.empty(), request);
    }

    /**
     * List issue artifacts ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/artifacts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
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
    public GitHubPage<GitHubIssueArtifact> listIssueArtifacts(
            final String owner, final String repo, final long issueNumber, final GitHubListIssueArtifactsFilter filter)
            throws IOException {
        return listIssueArtifacts(owner, repo, issueNumber, filter, GitHubPageRequest.byPage());
    }

    /**
     * List issue artifacts ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/artifacts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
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
    public GitHubPage<GitHubIssueArtifact> listIssueArtifacts(
            final String owner,
            final String repo,
            final long issueNumber,
            final GitHubListIssueArtifactsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("issues/list-issue-artifacts", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(
                LIST_ISSUE_ARTIFACTS,
                filter.toQueryParameters(),
                request,
                ISSUE_ARTIFACT_SPEC,
                owner,
                repo,
                issueNumber);
    }

    /**
     * Create issue artifact ({@code POST /repos/{owner}/{repo}/issues/{issue_number}/artifacts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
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
    public GitHubIssueArtifact createIssueArtifact(
            final String owner,
            final String repo,
            final long issueNumber,
            final GitHubCreateIssueArtifactPayload payload)
            throws IOException {
        requireFlavor("issues/create-issue-artifact", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(LIST_ISSUE_ARTIFACTS, owner, repo, issueNumber), payload), GitHubIssueArtifact.class);
    }

    /**
     * Get issue artifact ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/artifacts/{artifact_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @param artifactNumber the artifact number
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubGetIssueArtifactResponse> getIssueArtifact(
            final String owner, final String repo, final long issueNumber, final long artifactNumber)
            throws IOException {
        return getIssueArtifact(owner, repo, issueNumber, artifactNumber, GitHubPageRequest.none());
    }

    /**
     * Get issue artifact ({@code GET /repos/{owner}/{repo}/issues/{issue_number}/artifacts/{artifact_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @param artifactNumber the artifact number
     * @param request the page to start at
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubGetIssueArtifactResponse> getIssueArtifact(
            final String owner,
            final String repo,
            final long issueNumber,
            final long artifactNumber,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("issues/get-issue-artifact", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, "request");
        return caller.find(
                caller.pageParameters(
                        get(GET_ISSUE_ARTIFACT, owner, repo, issueNumber, artifactNumber),
                        request,
                        Set.of(GitHubPageRequestKind.PAGE)),
                GitHubGetIssueArtifactResponse.class);
    }

    /**
     * Update issue artifact ({@code PATCH /repos/{owner}/{repo}/issues/{issue_number}/artifacts/{artifact_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @param artifactNumber the artifact number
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
    public GitHubIssueArtifact updateIssueArtifact(
            final String owner,
            final String repo,
            final long issueNumber,
            final long artifactNumber,
            final GitHubUpdateIssueArtifactPayload payload)
            throws IOException {
        requireFlavor("issues/update-issue-artifact", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(GET_ISSUE_ARTIFACT, owner, repo, issueNumber, artifactNumber), payload),
                GitHubIssueArtifact.class);
    }

    /**
     * Delete issue artifact ({@code DELETE /repos/{owner}/{repo}/issues/{issue_number}/artifacts/{artifact_number}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param issueNumber the issue number
     * @param artifactNumber the artifact number
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteIssueArtifact(
            final String owner, final String repo, final long issueNumber, final long artifactNumber)
            throws IOException {
        requireFlavor("issues/delete-issue-artifact", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(GET_ISSUE_ARTIFACT, owner, repo, issueNumber, artifactNumber));
    }
}
