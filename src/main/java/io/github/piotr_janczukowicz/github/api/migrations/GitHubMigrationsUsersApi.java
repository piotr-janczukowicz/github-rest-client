package io.github.piotr_janczukowicz.github.api.migrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;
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
import java.io.OutputStream;
import java.net.URI;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class GitHubMigrationsUsersApi extends GitHubResourceApi {
    private static final PathTemplate LIST_FOR_AUTHENTICATED_USER = PathTemplate.of("/user/migrations");
    private static final PathTemplate GET_STATUS_FOR_AUTHENTICATED_USER =
            PathTemplate.of("/user/migrations/{migration_id}");
    private static final PathTemplate GET_ARCHIVE_FOR_AUTHENTICATED_USER =
            PathTemplate.of("/user/migrations/{migration_id}/archive");
    private static final PathTemplate UNLOCK_REPO_FOR_AUTHENTICATED_USER =
            PathTemplate.of("/user/migrations/{migration_id}/repos/{repo_name}/lock");
    private static final PathTemplate LIST_REPOS_FOR_AUTHENTICATED_USER =
            PathTemplate.of("/user/migrations/{migration_id}/repositories");
    private static final JsonType<List<GitHubMigration>> MIGRATION_LIST_TYPE = JsonTypes.listOf(GitHubMigration.class);
    private static final JsonType<List<GitHubSimpleRepository>> SIMPLE_REPOSITORY_LIST_TYPE =
            JsonTypes.listOf(GitHubSimpleRepository.class);
    private static final GitHubListSpec<GitHubMigration> MIGRATION_SPEC = GitHubListSpec.pages(MIGRATION_LIST_TYPE);
    private static final GitHubListSpec<GitHubSimpleRepository> SIMPLE_REPOSITORY_SPEC =
            GitHubListSpec.pages(SIMPLE_REPOSITORY_LIST_TYPE);

    public GitHubMigrationsUsersApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List for authenticated user ({@code GET /user/migrations}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMigration> listForAuthenticatedUser() throws IOException {
        return listForAuthenticatedUser(GitHubPageRequest.byPage());
    }

    /**
     * List for authenticated user ({@code GET /user/migrations}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMigration> listForAuthenticatedUser(final GitHubPageRequest request) throws IOException {
        requireNonNull(request, "request");
        return list(LIST_FOR_AUTHENTICATED_USER, Map.of(), request, MIGRATION_SPEC);
    }

    /**
     * Start for authenticated user ({@code POST /user/migrations}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubMigration startForAuthenticatedUser(final GitHubStartMigrationForAuthenticatedUserPayload payload)
            throws IOException {
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST_FOR_AUTHENTICATED_USER), payload), GitHubMigration.class);
    }

    /**
     * Get status for authenticated user ({@code GET /user/migrations/{migration_id}}).
     *
     * @param migrationId the migration id
     * @return the resource, or empty when GitHub answers 404
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubMigration> getStatusForAuthenticatedUser(final long migrationId) throws IOException {
        return getStatusForAuthenticatedUser(migrationId, GitHubGetStatusForAuthenticatedUserFilter.empty());
    }

    /**
     * Get status for authenticated user ({@code GET /user/migrations/{migration_id}}).
     *
     * @param migrationId the migration id
     * @param filter the optional query parameters
     * @return the resource, or empty when GitHub answers 404
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubMigration> getStatusForAuthenticatedUser(
            final long migrationId, final GitHubGetStatusForAuthenticatedUserFilter filter) throws IOException {
        requireFlavor("migrations/get-status-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNonNull(filter, "filter");
        return caller.find(
                get(GET_STATUS_FOR_AUTHENTICATED_USER, migrationId).withQuery(filter.toQueryParameters()),
                GitHubMigration.class);
    }

    /**
     * Get archive for authenticated user ({@code GET /user/migrations/{migration_id}/archive}).
     *
     * @param migrationId the migration id
     * @return the location GitHub redirects to
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public URI getArchiveForAuthenticatedUser(final long migrationId) throws IOException {
        return caller.location(get(GET_ARCHIVE_FOR_AUTHENTICATED_USER, migrationId));
    }

    /**
     * Get archive for authenticated user ({@code GET /user/migrations/{migration_id}/archive}).
     *
     * @param migrationId the migration id
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public long getArchiveForAuthenticatedUser(final long migrationId, final OutputStream out) throws IOException {
        requireNonNull(out, "out");
        return caller.download(
                get(GET_ARCHIVE_FOR_AUTHENTICATED_USER, migrationId).withHeader("Accept", "*/*"), out);
    }

    /**
     * Get archive for authenticated user ({@code GET /user/migrations/{migration_id}/archive}).
     *
     * @param migrationId the migration id
     * @param target the file to write the content to
     * @return the file that was written
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Path getArchiveForAuthenticatedUser(final long migrationId, final Path target) throws IOException {
        requireNonNull(target, "target");
        return caller.download(
                get(GET_ARCHIVE_FOR_AUTHENTICATED_USER, migrationId).withHeader("Accept", "*/*"), target);
    }

    /**
     * Delete archive for authenticated user ({@code DELETE /user/migrations/{migration_id}/archive}).
     *
     * @param migrationId the migration id
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteArchiveForAuthenticatedUser(final long migrationId) throws IOException {
        requireFlavor("migrations/delete-archive-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        caller.send(delete(GET_ARCHIVE_FOR_AUTHENTICATED_USER, migrationId));
    }

    /**
     * Unlock repo for authenticated user ({@code DELETE /user/migrations/{migration_id}/repos/{repo_name}/lock}).
     *
     * @param migrationId the migration id
     * @param repoName the repo name
     * @throws IllegalArgumentException if {@code repoName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void unlockRepoForAuthenticatedUser(final long migrationId, final String repoName) throws IOException {
        requireFlavor("migrations/unlock-repo-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(repoName, "repoName");
        caller.send(delete(UNLOCK_REPO_FOR_AUTHENTICATED_USER, migrationId, repoName));
    }

    /**
     * List repos for authenticated user ({@code GET /user/migrations/{migration_id}/repositories}).
     *
     * @param migrationId the migration id
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleRepository> listReposForAuthenticatedUser(final long migrationId) throws IOException {
        return listReposForAuthenticatedUser(migrationId, GitHubPageRequest.byPage());
    }

    /**
     * List repos for authenticated user ({@code GET /user/migrations/{migration_id}/repositories}).
     *
     * @param migrationId the migration id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleRepository> listReposForAuthenticatedUser(
            final long migrationId, final GitHubPageRequest request) throws IOException {
        requireNonNull(request, "request");
        return list(LIST_REPOS_FOR_AUTHENTICATED_USER, Map.of(), request, SIMPLE_REPOSITORY_SPEC, migrationId);
    }
}
