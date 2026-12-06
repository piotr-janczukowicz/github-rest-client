package io.github.piotr_janczukowicz.github.api.releases;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubReleaseAsset;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.http.HttpBody;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class GitHubReleasesAssetsApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate GET_RELEASE_ASSET =
            PathTemplate.of("/repos/{owner}/{repo}/releases/assets/{asset_id}");
    private static final PathTemplate LIST_RELEASE_ASSETS =
            PathTemplate.of("/repos/{owner}/{repo}/releases/{release_id}/assets");
    private static final JsonType<List<GitHubReleaseAsset>> RELEASE_ASSET_LIST_TYPE =
            JsonTypes.listOf(GitHubReleaseAsset.class);
    private static final GitHubListSpec<GitHubReleaseAsset> RELEASE_ASSET_SPEC =
            GitHubListSpec.pages(RELEASE_ASSET_LIST_TYPE);

    public GitHubReleasesAssetsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get release asset ({@code GET /repos/{owner}/{repo}/releases/assets/{asset_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param assetId the asset id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubReleaseAsset> getReleaseAsset(final String owner, final String repo, final long assetId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_RELEASE_ASSET, owner, repo, assetId), GitHubReleaseAsset.class);
    }

    /**
     * Get release asset octet stream ({@code GET /repos/{owner}/{repo}/releases/assets/{asset_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param assetId the asset id
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws GitHubNotFoundException if GitHub answers 404
     */
    public long getReleaseAssetOctetStream(
            final String owner, final String repo, final long assetId, final OutputStream out) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(out, "out");
        return caller.download(
                get(GET_RELEASE_ASSET, owner, repo, assetId).withHeader("Accept", "application/octet-stream"), out);
    }

    /**
     * Get release asset octet stream ({@code GET /repos/{owner}/{repo}/releases/assets/{asset_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param assetId the asset id
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws GitHubNotFoundException if GitHub answers 404
     */
    public Path getReleaseAssetOctetStream(final String owner, final String repo, final long assetId, final Path target)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(target, "target");
        return caller.download(
                get(GET_RELEASE_ASSET, owner, repo, assetId).withHeader("Accept", "application/octet-stream"), target);
    }

    /**
     * Update release asset ({@code PATCH /repos/{owner}/{repo}/releases/assets/{asset_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param assetId the asset id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubReleaseAsset updateReleaseAsset(
            final String owner, final String repo, final long assetId, final GitHubUpdateReleaseAssetPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(GET_RELEASE_ASSET, owner, repo, assetId), payload), GitHubReleaseAsset.class);
    }

    /**
     * Update release asset ({@code PATCH /repos/{owner}/{repo}/releases/assets/{asset_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param assetId the asset id
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubReleaseAsset updateReleaseAsset(final String owner, final String repo, final long assetId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(patch(GET_RELEASE_ASSET, owner, repo, assetId), GitHubReleaseAsset.class);
    }

    /**
     * Delete release asset ({@code DELETE /repos/{owner}/{repo}/releases/assets/{asset_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param assetId the asset id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteReleaseAsset(final String owner, final String repo, final long assetId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(GET_RELEASE_ASSET, owner, repo, assetId));
    }

    /**
     * List release assets ({@code GET /repos/{owner}/{repo}/releases/{release_id}/assets}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param releaseId the release id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubReleaseAsset> listReleaseAssets(final String owner, final String repo, final long releaseId)
            throws IOException {
        return listReleaseAssets(owner, repo, releaseId, GitHubPageRequest.byPage());
    }

    /**
     * List release assets ({@code GET /repos/{owner}/{repo}/releases/{release_id}/assets}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param releaseId the release id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubReleaseAsset> listReleaseAssets(
            final String owner, final String repo, final long releaseId, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, "request");
        return list(LIST_RELEASE_ASSETS, Map.of(), request, RELEASE_ASSET_SPEC, owner, repo, releaseId);
    }

    /**
     * Upload release asset ({@code POST /repos/{owner}/{repo}/releases/{release_id}/assets}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param releaseId the release id
     * @param body the content to send, from bytes, a file or a stream
     * @param contentType the media type of the content, sent as {@code Content-Type}
     * @param filter the query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code contentType} is blank
     * @throws NullPointerException if {@code body} or {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubReleaseAsset uploadReleaseAsset(
            final String owner,
            final String repo,
            final long releaseId,
            final HttpBody body,
            final String contentType,
            final GitHubUploadReleaseAssetFilter filter)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(body, "body");
        requireNotBlank(contentType, "contentType");
        requireNonNull(filter, "filter");
        return caller.fetch(
                caller.binary(
                        caller.uploadCall(post(LIST_RELEASE_ASSETS, owner, repo, releaseId)
                                .withQuery(filter.toQueryParameters())),
                        body,
                        contentType),
                GitHubReleaseAsset.class);
    }
}
