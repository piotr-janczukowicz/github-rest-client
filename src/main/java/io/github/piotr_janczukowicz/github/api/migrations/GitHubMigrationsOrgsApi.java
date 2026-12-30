package io.github.piotr_janczukowicz.github.api.migrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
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

public final class GitHubMigrationsOrgsApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final PathTemplate LIST_FOR_ORG = PathTemplate.of("/orgs/{org}/migrations");
    private static final PathTemplate GET_STATUS_FOR_ORG = PathTemplate.of("/orgs/{org}/migrations/{migration_id}");
    private static final PathTemplate DOWNLOAD_ARCHIVE_FOR_ORG =
            PathTemplate.of("/orgs/{org}/migrations/{migration_id}/archive");
    private static final PathTemplate UNLOCK_REPO_FOR_ORG =
            PathTemplate.of("/orgs/{org}/migrations/{migration_id}/repos/{repo_name}/lock");
    private static final PathTemplate LIST_REPOS_FOR_ORG =
            PathTemplate.of("/orgs/{org}/migrations/{migration_id}/repositories");
    private static final JsonType<List<GitHubMigration>> MIGRATION_LIST_TYPE = JsonTypes.listOf(GitHubMigration.class);
    private static final JsonType<List<GitHubSimpleRepository>> SIMPLE_REPOSITORY_LIST_TYPE =
            JsonTypes.listOf(GitHubSimpleRepository.class);
    private static final GitHubListSpec<GitHubMigration> MIGRATION_SPEC = GitHubListSpec.pages(MIGRATION_LIST_TYPE);
    private static final GitHubListSpec<GitHubSimpleRepository> SIMPLE_REPOSITORY_SPEC =
            GitHubListSpec.pages(SIMPLE_REPOSITORY_LIST_TYPE);

    public GitHubMigrationsOrgsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List for org ({@code GET /orgs/{org}/migrations}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMigration> listForOrg(final String org) throws IOException {
        return listForOrg(org, GitHubListMigrationsForOrgFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List for org ({@code GET /orgs/{org}/migrations}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMigration> listForOrg(final String org, final GitHubPageRequest request)
            throws IOException {
        return listForOrg(org, GitHubListMigrationsForOrgFilter.empty(), request);
    }

    /**
     * List for org ({@code GET /orgs/{org}/migrations}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMigration> listForOrg(final String org, final GitHubListMigrationsForOrgFilter filter)
            throws IOException {
        return listForOrg(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * List for org ({@code GET /orgs/{org}/migrations}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMigration> listForOrg(
            final String org, final GitHubListMigrationsForOrgFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(LIST_FOR_ORG, filter.toQueryParameters(), request, MIGRATION_SPEC, org);
    }

    /**
     * Start for org ({@code POST /orgs/{org}/migrations}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubMigration startForOrg(final String org, final GitHubStartMigrationForOrgPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST_FOR_ORG, org), payload), GitHubMigration.class);
    }

    /**
     * Get status for org ({@code GET /orgs/{org}/migrations/{migration_id}}).
     *
     * @param org the org
     * @param migrationId the migration id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubMigration> getStatusForOrg(final String org, final long migrationId) throws IOException {
        return getStatusForOrg(org, migrationId, GitHubListMigrationsForOrgFilter.empty());
    }

    /**
     * Get status for org ({@code GET /orgs/{org}/migrations/{migration_id}}).
     *
     * @param org the org
     * @param migrationId the migration id
     * @param filter the optional query parameters
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubMigration> getStatusForOrg(
            final String org, final long migrationId, final GitHubListMigrationsForOrgFilter filter)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, "filter");
        return caller.find(
                get(GET_STATUS_FOR_ORG, org, migrationId).withQuery(filter.toQueryParameters()), GitHubMigration.class);
    }

    /**
     * Download archive for org ({@code GET /orgs/{org}/migrations/{migration_id}/archive}).
     *
     * @param org the org
     * @param migrationId the migration id
     * @return the location GitHub redirects to
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public URI downloadArchiveForOrg(final String org, final long migrationId) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.location(get(DOWNLOAD_ARCHIVE_FOR_ORG, org, migrationId));
    }

    /**
     * Download archive for org ({@code GET /orgs/{org}/migrations/{migration_id}/archive}).
     *
     * @param org the org
     * @param migrationId the migration id
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public long downloadArchiveForOrg(final String org, final long migrationId, final OutputStream out)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(out, "out");
        return caller.download(get(DOWNLOAD_ARCHIVE_FOR_ORG, org, migrationId).withHeader("Accept", "*/*"), out);
    }

    /**
     * Download archive for org ({@code GET /orgs/{org}/migrations/{migration_id}/archive}).
     *
     * @param org the org
     * @param migrationId the migration id
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Path downloadArchiveForOrg(final String org, final long migrationId, final Path target) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(target, "target");
        return caller.download(get(DOWNLOAD_ARCHIVE_FOR_ORG, org, migrationId).withHeader("Accept", "*/*"), target);
    }

    /**
     * Delete archive for org ({@code DELETE /orgs/{org}/migrations/{migration_id}/archive}).
     *
     * @param org the org
     * @param migrationId the migration id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteArchiveForOrg(final String org, final long migrationId) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(DOWNLOAD_ARCHIVE_FOR_ORG, org, migrationId));
    }

    /**
     * Unlock repo for org ({@code DELETE /orgs/{org}/migrations/{migration_id}/repos/{repo_name}/lock}).
     *
     * @param org the org
     * @param migrationId the migration id
     * @param repoName the repo name
     * @throws IllegalArgumentException if {@code org} or {@code repoName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void unlockRepoForOrg(final String org, final long migrationId, final String repoName) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(repoName, "repoName");
        caller.send(delete(UNLOCK_REPO_FOR_ORG, org, migrationId, repoName));
    }

    /**
     * List repos for org ({@code GET /orgs/{org}/migrations/{migration_id}/repositories}).
     *
     * @param org the org
     * @param migrationId the migration id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleRepository> listReposForOrg(final String org, final long migrationId)
            throws IOException {
        return listReposForOrg(org, migrationId, GitHubPageRequest.byPage());
    }

    /**
     * List repos for org ({@code GET /orgs/{org}/migrations/{migration_id}/repositories}).
     *
     * @param org the org
     * @param migrationId the migration id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleRepository> listReposForOrg(
            final String org, final long migrationId, final GitHubPageRequest request) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, "request");
        return list(LIST_REPOS_FOR_ORG, Map.of(), request, SIMPLE_REPOSITORY_SPEC, org, migrationId);
    }
}
