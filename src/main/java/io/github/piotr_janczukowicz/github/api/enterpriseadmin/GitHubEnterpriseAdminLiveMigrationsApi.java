package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKind;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;
import java.util.Set;

public final class GitHubEnterpriseAdminLiveMigrationsApi extends GitHubResourceApi {
    private static final String PARAM_MIGRATIONID = "migrationId";
    private static final PathTemplate LIVE_MIGRATION_LIST = PathTemplate.of("/enterprise/live-migrations");
    private static final PathTemplate LIVE_MIGRATION_GET =
            PathTemplate.of("/enterprise/live-migrations/{migration_id}");
    private static final PathTemplate LIVE_MIGRATION_CANCEL =
            PathTemplate.of("/enterprise/live-migrations/{migration_id}/cancel");
    private static final PathTemplate LIVE_MIGRATION_CUTOVER =
            PathTemplate.of("/enterprise/live-migrations/{migration_id}/cutover");
    private static final PathTemplate LIVE_MIGRATION_PAUSE =
            PathTemplate.of("/enterprise/live-migrations/{migration_id}/pause");
    private static final PathTemplate LIVE_MIGRATION_RESUME =
            PathTemplate.of("/enterprise/live-migrations/{migration_id}/resume");
    private static final PathTemplate LIVE_MIGRATION_REVERT_CUTOVER =
            PathTemplate.of("/enterprise/live-migrations/{migration_id}/revert-cutover");
    private static final PathTemplate LIVE_MIGRATION_START =
            PathTemplate.of("/enterprise/live-migrations/{migration_id}/start");

    public GitHubEnterpriseAdminLiveMigrationsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Live migration list ({@code GET /enterprise/live-migrations}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubLiveMigrationList liveMigrationList() throws IOException {
        return liveMigrationList(GitHubLiveMigrationListFilter.empty(), GitHubPageRequest.none());
    }

    /**
     * Live migration list ({@code GET /enterprise/live-migrations}).
     *
     * @param request the page to start at
     * @return the resource
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubLiveMigrationList liveMigrationList(final GitHubPageRequest request) throws IOException {
        return liveMigrationList(GitHubLiveMigrationListFilter.empty(), request);
    }

    /**
     * Live migration list ({@code GET /enterprise/live-migrations}).
     *
     * @param filter the optional query parameters
     * @return the resource
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubLiveMigrationList liveMigrationList(final GitHubLiveMigrationListFilter filter) throws IOException {
        return liveMigrationList(filter, GitHubPageRequest.none());
    }

    /**
     * Live migration list ({@code GET /enterprise/live-migrations}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the resource
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubLiveMigrationList liveMigrationList(
            final GitHubLiveMigrationListFilter filter, final GitHubPageRequest request) throws IOException {
        requireFlavor("enterprise-admin/live-migration-list", GitHubFlavor.GHES);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return caller.fetch(
                caller.pageParameters(
                        get(LIVE_MIGRATION_LIST).withQuery(filter.toQueryParameters()),
                        request,
                        Set.of(GitHubPageRequestKind.CURSOR)),
                GitHubLiveMigrationList.class);
    }

    /**
     * Live migration create ({@code POST /enterprise/live-migrations}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubLiveMigrationCreateResponse liveMigrationCreate(final GitHubLiveMigrationCreatePayload payload)
            throws IOException {
        requireFlavor("enterprise-admin/live-migration-create", GitHubFlavor.GHES);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIVE_MIGRATION_LIST), payload), GitHubLiveMigrationCreateResponse.class);
    }

    /**
     * Live migration get ({@code GET /enterprise/live-migrations/{migration_id}}).
     *
     * @param migrationId the migration id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code migrationId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public Optional<GitHubLiveMigrationDetails> liveMigrationGet(final String migrationId) throws IOException {
        requireFlavor("enterprise-admin/live-migration-get", GitHubFlavor.GHES);
        requireNotBlank(migrationId, PARAM_MIGRATIONID);
        return caller.find(get(LIVE_MIGRATION_GET, migrationId), GitHubLiveMigrationDetails.class);
    }

    /**
     * Live migration cancel ({@code POST /enterprise/live-migrations/{migration_id}/cancel}).
     *
     * @param migrationId the migration id
     * @throws IllegalArgumentException if {@code migrationId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void liveMigrationCancel(final String migrationId) throws IOException {
        requireFlavor("enterprise-admin/live-migration-cancel", GitHubFlavor.GHES);
        requireNotBlank(migrationId, PARAM_MIGRATIONID);
        caller.send(post(LIVE_MIGRATION_CANCEL, migrationId));
    }

    /**
     * Live migration cutover ({@code POST /enterprise/live-migrations/{migration_id}/cutover}).
     *
     * @param migrationId the migration id
     * @param payload the request body
     * @throws IllegalArgumentException if {@code migrationId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void liveMigrationCutover(final String migrationId, final GitHubLiveMigrationCutoverPayload payload)
            throws IOException {
        requireFlavor("enterprise-admin/live-migration-cutover", GitHubFlavor.GHES);
        requireNotBlank(migrationId, PARAM_MIGRATIONID);
        requireNonNull(payload, "payload");
        caller.send(caller.json(post(LIVE_MIGRATION_CUTOVER, migrationId), payload));
    }

    /**
     * Live migration cutover ({@code POST /enterprise/live-migrations/{migration_id}/cutover}).
     *
     * @param migrationId the migration id
     * @throws IllegalArgumentException if {@code migrationId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void liveMigrationCutover(final String migrationId) throws IOException {
        requireFlavor("enterprise-admin/live-migration-cutover", GitHubFlavor.GHES);
        requireNotBlank(migrationId, PARAM_MIGRATIONID);
        caller.send(post(LIVE_MIGRATION_CUTOVER, migrationId));
    }

    /**
     * Live migration pause ({@code POST /enterprise/live-migrations/{migration_id}/pause}).
     *
     * @param migrationId the migration id
     * @throws IllegalArgumentException if {@code migrationId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void liveMigrationPause(final String migrationId) throws IOException {
        requireFlavor("enterprise-admin/live-migration-pause", GitHubFlavor.GHES);
        requireNotBlank(migrationId, PARAM_MIGRATIONID);
        caller.send(post(LIVE_MIGRATION_PAUSE, migrationId));
    }

    /**
     * Live migration resume ({@code POST /enterprise/live-migrations/{migration_id}/resume}).
     *
     * @param migrationId the migration id
     * @throws IllegalArgumentException if {@code migrationId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void liveMigrationResume(final String migrationId) throws IOException {
        requireFlavor("enterprise-admin/live-migration-resume", GitHubFlavor.GHES);
        requireNotBlank(migrationId, PARAM_MIGRATIONID);
        caller.send(post(LIVE_MIGRATION_RESUME, migrationId));
    }

    /**
     * Live migration revert cutover ({@code POST /enterprise/live-migrations/{migration_id}/revert-cutover}).
     *
     * @param migrationId the migration id
     * @return the resource
     * @throws IllegalArgumentException if {@code migrationId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubLiveMigrationRevertCutoverResult liveMigrationRevertCutover(final String migrationId)
            throws IOException {
        requireFlavor("enterprise-admin/live-migration-revert-cutover", GitHubFlavor.GHES);
        requireNotBlank(migrationId, PARAM_MIGRATIONID);
        return caller.fetch(
                post(LIVE_MIGRATION_REVERT_CUTOVER, migrationId), GitHubLiveMigrationRevertCutoverResult.class);
    }

    /**
     * Live migration start ({@code POST /enterprise/live-migrations/{migration_id}/start}).
     *
     * @param migrationId the migration id
     * @throws IllegalArgumentException if {@code migrationId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void liveMigrationStart(final String migrationId) throws IOException {
        requireFlavor("enterprise-admin/live-migration-start", GitHubFlavor.GHES);
        requireNotBlank(migrationId, PARAM_MIGRATIONID);
        caller.send(post(LIVE_MIGRATION_START, migrationId));
    }
}
