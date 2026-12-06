package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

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

public final class GitHubEnterpriseAdminPreReceiveEnvironmentsApi extends GitHubResourceApi {
    private static final PathTemplate LIST_PRE_RECEIVE_ENVIRONMENTS =
            PathTemplate.of("/admin/pre-receive-environments");
    private static final PathTemplate GET_PRE_RECEIVE_ENVIRONMENT =
            PathTemplate.of("/admin/pre-receive-environments/{pre_receive_environment_id}");
    private static final PathTemplate START_PRE_RECEIVE_ENVIRONMENT_DOWNLOAD =
            PathTemplate.of("/admin/pre-receive-environments/{pre_receive_environment_id}/downloads");
    private static final PathTemplate GET_DOWNLOAD_STATUS_FOR_PRE_RECEIVE_ENVI =
            PathTemplate.of("/admin/pre-receive-environments/{pre_receive_environment_id}/downloads/latest");
    private static final JsonType<List<GitHubPreReceiveEnvironment>> PRE_RECEIVE_ENVIRONMENT_LIST_TYPE =
            JsonTypes.listOf(GitHubPreReceiveEnvironment.class);
    private static final GitHubListSpec<GitHubPreReceiveEnvironment> PRE_RECEIVE_ENVIRONMENT_SPEC =
            GitHubListSpec.pages(PRE_RECEIVE_ENVIRONMENT_LIST_TYPE);

    public GitHubEnterpriseAdminPreReceiveEnvironmentsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List pre receive environments ({@code GET /admin/pre-receive-environments}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubPreReceiveEnvironment> listPreReceiveEnvironments() throws IOException {
        return listPreReceiveEnvironments(GitHubListPreReceiveEnvironmentsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List pre receive environments ({@code GET /admin/pre-receive-environments}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubPreReceiveEnvironment> listPreReceiveEnvironments(final GitHubPageRequest request)
            throws IOException {
        return listPreReceiveEnvironments(GitHubListPreReceiveEnvironmentsFilter.empty(), request);
    }

    /**
     * List pre receive environments ({@code GET /admin/pre-receive-environments}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubPreReceiveEnvironment> listPreReceiveEnvironments(
            final GitHubListPreReceiveEnvironmentsFilter filter) throws IOException {
        return listPreReceiveEnvironments(filter, GitHubPageRequest.byPage());
    }

    /**
     * List pre receive environments ({@code GET /admin/pre-receive-environments}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubPreReceiveEnvironment> listPreReceiveEnvironments(
            final GitHubListPreReceiveEnvironmentsFilter filter, final GitHubPageRequest request) throws IOException {
        requireFlavor("enterprise-admin/list-pre-receive-environments", GitHubFlavor.GHES);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(LIST_PRE_RECEIVE_ENVIRONMENTS, filter.toQueryParameters(), request, PRE_RECEIVE_ENVIRONMENT_SPEC);
    }

    /**
     * Create pre receive environment ({@code POST /admin/pre-receive-environments}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPreReceiveEnvironment createPreReceiveEnvironment(
            final GitHubCreatePreReceiveEnvironmentPayload payload) throws IOException {
        requireFlavor("enterprise-admin/create-pre-receive-environment", GitHubFlavor.GHES);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(LIST_PRE_RECEIVE_ENVIRONMENTS), payload), GitHubPreReceiveEnvironment.class);
    }

    /**
     * Get pre receive environment ({@code GET /admin/pre-receive-environments/{pre_receive_environment_id}}).
     *
     * @param preReceiveEnvironmentId the pre receive environment id
     * @return the resource, or empty when GitHub answers 404
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public Optional<GitHubPreReceiveEnvironment> getPreReceiveEnvironment(final long preReceiveEnvironmentId)
            throws IOException {
        requireFlavor("enterprise-admin/get-pre-receive-environment", GitHubFlavor.GHES);
        return caller.find(
                get(GET_PRE_RECEIVE_ENVIRONMENT, preReceiveEnvironmentId), GitHubPreReceiveEnvironment.class);
    }

    /**
     * Update pre receive environment ({@code PATCH /admin/pre-receive-environments/{pre_receive_environment_id}}).
     *
     * @param preReceiveEnvironmentId the pre receive environment id
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPreReceiveEnvironment updatePreReceiveEnvironment(
            final long preReceiveEnvironmentId, final GitHubUpdatePreReceiveEnvironmentPayload payload)
            throws IOException {
        requireFlavor("enterprise-admin/update-pre-receive-environment", GitHubFlavor.GHES);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(GET_PRE_RECEIVE_ENVIRONMENT, preReceiveEnvironmentId), payload),
                GitHubPreReceiveEnvironment.class);
    }

    /**
     * Update pre receive environment ({@code PATCH /admin/pre-receive-environments/{pre_receive_environment_id}}).
     *
     * @param preReceiveEnvironmentId the pre receive environment id
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPreReceiveEnvironment updatePreReceiveEnvironment(final long preReceiveEnvironmentId)
            throws IOException {
        requireFlavor("enterprise-admin/update-pre-receive-environment", GitHubFlavor.GHES);
        return caller.fetch(
                patch(GET_PRE_RECEIVE_ENVIRONMENT, preReceiveEnvironmentId), GitHubPreReceiveEnvironment.class);
    }

    /**
     * Delete pre receive environment ({@code DELETE /admin/pre-receive-environments/{pre_receive_environment_id}}).
     *
     * @param preReceiveEnvironmentId the pre receive environment id
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void deletePreReceiveEnvironment(final long preReceiveEnvironmentId) throws IOException {
        requireFlavor("enterprise-admin/delete-pre-receive-environment", GitHubFlavor.GHES);
        caller.send(delete(GET_PRE_RECEIVE_ENVIRONMENT, preReceiveEnvironmentId));
    }

    /**
     * Start pre receive environment download ({@code POST
     * /admin/pre-receive-environments/{pre_receive_environment_id}/downloads}).
     *
     * @param preReceiveEnvironmentId the pre receive environment id
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPreReceiveEnvironmentDownloadStatus startPreReceiveEnvironmentDownload(
            final long preReceiveEnvironmentId) throws IOException {
        requireFlavor("enterprise-admin/start-pre-receive-environment-download", GitHubFlavor.GHES);
        return caller.fetch(
                post(START_PRE_RECEIVE_ENVIRONMENT_DOWNLOAD, preReceiveEnvironmentId),
                GitHubPreReceiveEnvironmentDownloadStatus.class);
    }

    /**
     * Get download status for pre receive environment ({@code GET
     * /admin/pre-receive-environments/{pre_receive_environment_id}/downloads/latest}).
     *
     * @param preReceiveEnvironmentId the pre receive environment id
     * @return the resource, or empty when GitHub answers 404
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public Optional<GitHubPreReceiveEnvironmentDownloadStatus> getDownloadStatusForPreReceiveEnvironment(
            final long preReceiveEnvironmentId) throws IOException {
        requireFlavor("enterprise-admin/get-download-status-for-pre-receive-environment", GitHubFlavor.GHES);
        return caller.find(
                get(GET_DOWNLOAD_STATUS_FOR_PRE_RECEIVE_ENVI, preReceiveEnvironmentId),
                GitHubPreReceiveEnvironmentDownloadStatus.class);
    }
}
