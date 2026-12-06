package io.github.piotr_janczukowicz.github.api.migrations;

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
import java.util.Map;
import java.util.Optional;

@Deprecated
public final class GitHubMigrationsSourceImportsApi extends GitHubResourceApi {
    private static final String SINCE_2023_10_12 = "2023-10-12";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate GET_IMPORT_STATUS = PathTemplate.of("/repos/{owner}/{repo}/import");
    private static final PathTemplate GET_COMMIT_AUTHORS = PathTemplate.of("/repos/{owner}/{repo}/import/authors");
    private static final PathTemplate MAP_COMMIT_AUTHOR =
            PathTemplate.of("/repos/{owner}/{repo}/import/authors/{author_id}");
    private static final PathTemplate GET_LARGE_FILES = PathTemplate.of("/repos/{owner}/{repo}/import/large_files");
    private static final PathTemplate SET_LFS_PREFERENCE = PathTemplate.of("/repos/{owner}/{repo}/import/lfs");
    private static final JsonType<List<GitHubPorterAuthor>> PORTER_AUTHOR_LIST_TYPE =
            JsonTypes.listOf(GitHubPorterAuthor.class);
    private static final JsonType<List<GitHubPorterLargeFile>> PORTER_LARGE_FILE_LIST_TYPE =
            JsonTypes.listOf(GitHubPorterLargeFile.class);
    private static final GitHubListSpec<GitHubPorterAuthor> PORTER_AUTHOR_SINCE_UNSIZED_SPEC =
            GitHubListSpec.since(PORTER_AUTHOR_LIST_TYPE).withoutPerPage();

    public GitHubMigrationsSourceImportsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get import status ({@code GET /repos/{owner}/{repo}/import}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @Deprecated(since = SINCE_2023_10_12)
    public Optional<GitHubImport> getImportStatus(final String owner, final String repo) throws IOException {
        requireFlavor("migrations/get-import-status", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_IMPORT_STATUS, owner, repo), GitHubImport.class);
    }

    /**
     * Start import ({@code PUT /repos/{owner}/{repo}/import}).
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
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @Deprecated(since = SINCE_2023_10_12)
    public GitHubImport startImport(final String owner, final String repo, final GitHubStartImportPayload payload)
            throws IOException {
        requireFlavor("migrations/start-import", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(GET_IMPORT_STATUS, owner, repo), payload), GitHubImport.class);
    }

    /**
     * Update import ({@code PATCH /repos/{owner}/{repo}/import}).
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
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @Deprecated(since = SINCE_2023_10_12)
    public GitHubImport updateImport(final String owner, final String repo, final GitHubUpdateImportPayload payload)
            throws IOException {
        requireFlavor("migrations/update-import", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(patch(GET_IMPORT_STATUS, owner, repo), payload), GitHubImport.class);
    }

    /**
     * Update import ({@code PATCH /repos/{owner}/{repo}/import}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @Deprecated(since = SINCE_2023_10_12)
    public GitHubImport updateImport(final String owner, final String repo) throws IOException {
        requireFlavor("migrations/update-import", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(patch(GET_IMPORT_STATUS, owner, repo), GitHubImport.class);
    }

    /**
     * Cancel import ({@code DELETE /repos/{owner}/{repo}/import}).
     *
     * @param owner the owner
     * @param repo the repo
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @Deprecated(since = SINCE_2023_10_12)
    public void cancelImport(final String owner, final String repo) throws IOException {
        requireFlavor("migrations/cancel-import", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(GET_IMPORT_STATUS, owner, repo));
    }

    /**
     * Get commit authors ({@code GET /repos/{owner}/{repo}/import/authors}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @Deprecated(since = SINCE_2023_10_12)
    public GitHubPage<GitHubPorterAuthor> getCommitAuthors(final String owner, final String repo) throws IOException {
        return getCommitAuthors(owner, repo, GitHubPageRequest.bySince());
    }

    /**
     * Get commit authors ({@code GET /repos/{owner}/{repo}/import/authors}).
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
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @Deprecated(since = SINCE_2023_10_12)
    public GitHubPage<GitHubPorterAuthor> getCommitAuthors(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireFlavor("migrations/get-commit-authors", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, "request");
        return list(GET_COMMIT_AUTHORS, Map.of(), request, PORTER_AUTHOR_SINCE_UNSIZED_SPEC, owner, repo);
    }

    /**
     * Map commit author ({@code PATCH /repos/{owner}/{repo}/import/authors/{author_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param authorId the author id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @Deprecated(since = SINCE_2023_10_12)
    public GitHubPorterAuthor mapCommitAuthor(
            final String owner, final String repo, final long authorId, final GitHubMapCommitAuthorPayload payload)
            throws IOException {
        requireFlavor("migrations/map-commit-author", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(MAP_COMMIT_AUTHOR, owner, repo, authorId), payload), GitHubPorterAuthor.class);
    }

    /**
     * Map commit author ({@code PATCH /repos/{owner}/{repo}/import/authors/{author_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param authorId the author id
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @Deprecated(since = SINCE_2023_10_12)
    public GitHubPorterAuthor mapCommitAuthor(final String owner, final String repo, final long authorId)
            throws IOException {
        requireFlavor("migrations/map-commit-author", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(patch(MAP_COMMIT_AUTHOR, owner, repo, authorId), GitHubPorterAuthor.class);
    }

    /**
     * Get large files ({@code GET /repos/{owner}/{repo}/import/large_files}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the items
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @Deprecated(since = SINCE_2023_10_12)
    public List<GitHubPorterLargeFile> getLargeFiles(final String owner, final String repo) throws IOException {
        requireFlavor("migrations/get-large-files", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(get(GET_LARGE_FILES, owner, repo), PORTER_LARGE_FILE_LIST_TYPE);
    }

    /**
     * Set lfs preference ({@code PATCH /repos/{owner}/{repo}/import/lfs}).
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
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @Deprecated(since = SINCE_2023_10_12)
    @SuppressWarnings("PMD.LinguisticNaming")
    public GitHubImport setLfsPreference(
            final String owner, final String repo, final GitHubSetLfsPreferencePayload payload) throws IOException {
        requireFlavor("migrations/set-lfs-preference", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(patch(SET_LFS_PREFERENCE, owner, repo), payload), GitHubImport.class);
    }
}
