package io.github.piotr_janczukowicz.github.api.releases;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubRelease;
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

public final class GitHubReleaseApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_RELEASES = PathTemplate.of("/repos/{owner}/{repo}/releases");
    private static final PathTemplate GENERATE_RELEASE_NOTES =
            PathTemplate.of("/repos/{owner}/{repo}/releases/generate-notes");
    private static final PathTemplate GET_LATEST_RELEASE = PathTemplate.of("/repos/{owner}/{repo}/releases/latest");
    private static final PathTemplate GET_RELEASE_BY_TAG =
            PathTemplate.of("/repos/{owner}/{repo}/releases/tags/{+tag}");
    private static final PathTemplate GET_RELEASE = PathTemplate.of("/repos/{owner}/{repo}/releases/{release_id}");
    private static final JsonType<List<GitHubRelease>> RELEASE_LIST_TYPE = JsonTypes.listOf(GitHubRelease.class);
    private static final GitHubListSpec<GitHubRelease> RELEASE_SPEC = GitHubListSpec.pages(RELEASE_LIST_TYPE);

    public GitHubReleaseApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List releases ({@code GET /repos/{owner}/{repo}/releases}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRelease> listReleases(final String owner, final String repo) throws IOException {
        return listReleases(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List releases ({@code GET /repos/{owner}/{repo}/releases}).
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
    public GitHubPage<GitHubRelease> listReleases(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, "request");
        return pageList(LIST_RELEASES, Map.of(), request, RELEASE_SPEC, owner, repo);
    }

    /**
     * Create release ({@code POST /repos/{owner}/{repo}/releases}).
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
    public GitHubRelease createRelease(final String owner, final String repo, final GitHubCreateReleasePayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(LIST_RELEASES, owner, repo), payload), GitHubRelease.class);
    }

    /**
     * Generate release notes ({@code POST /repos/{owner}/{repo}/releases/generate-notes}).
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
    public GitHubReleaseNotesContent generateReleaseNotes(
            final String owner, final String repo, final GitHubGenerateReleaseNotesPayload payload) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(GENERATE_RELEASE_NOTES, owner, repo), payload), GitHubReleaseNotesContent.class);
    }

    /**
     * Get latest release ({@code GET /repos/{owner}/{repo}/releases/latest}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubRelease> getLatestRelease(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_LATEST_RELEASE, owner, repo), GitHubRelease.class);
    }

    /**
     * Get release by tag ({@code GET /repos/{owner}/{repo}/releases/tags/{tag}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param tag the tag
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code tag} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubRelease> getReleaseByTag(final String owner, final String repo, final String tag)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(tag, "tag");
        return caller.find(get(GET_RELEASE_BY_TAG, owner, repo, tag), GitHubRelease.class);
    }

    /**
     * Get release ({@code GET /repos/{owner}/{repo}/releases/{release_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param releaseId the release_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubRelease> getRelease(final String owner, final String repo, final long releaseId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_RELEASE, owner, repo, releaseId), GitHubRelease.class);
    }

    /**
     * Update release ({@code PATCH /repos/{owner}/{repo}/releases/{release_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param releaseId the release_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubRelease updateRelease(
            final String owner, final String repo, final long releaseId, final GitHubUpdateReleasePayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(patch(GET_RELEASE, owner, repo, releaseId), payload), GitHubRelease.class);
    }

    /**
     * Update release ({@code PATCH /repos/{owner}/{repo}/releases/{release_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param releaseId the release_id
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubRelease updateRelease(final String owner, final String repo, final long releaseId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(patch(GET_RELEASE, owner, repo, releaseId), GitHubRelease.class);
    }

    /**
     * Delete release ({@code DELETE /repos/{owner}/{repo}/releases/{release_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param releaseId the release_id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteRelease(final String owner, final String repo, final long releaseId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(GET_RELEASE, owner, repo, releaseId));
    }
}
