package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubAdvancedSecurityActiveCommitters;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKind;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;
import java.util.Set;

public final class GitHubEnterpriseAdminLicensingApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate GET_CONSUMED_LICENSES =
            PathTemplate.of("/enterprises/{enterprise}/consumed-licenses");
    private static final PathTemplate GET_LICENSE_SYNC_STATUS =
            PathTemplate.of("/enterprises/{enterprise}/license-sync-status");
    private static final PathTemplate DOWNLOAD_SERVER_LICENSE =
            PathTemplate.of("/enterprises/{enterprise}/server-licenses/download");
    private static final PathTemplate GET_GITHUB_ADVANCED_SECURITY_BILLING_GHE =
            PathTemplate.of("/enterprises/{enterprise}/settings/billing/advanced-security");
    private static final PathTemplate LIST_VSS =
            PathTemplate.of("/enterprises/{enterprise}/visual-studio-subscriptions");
    private static final PathTemplate UPDATE_VSS_MANUAL_MATCH =
            PathTemplate.of("/enterprises/{enterprise}/visual-studio-subscriptions/{visual_studio_subscription_id}");
    private static final PathTemplate GET_LICENSE_INFORMATION = PathTemplate.of("/enterprise/settings/license");
    private static final GitHubListSpec<GitHubVisualStudioSubscriptionAssignment>
            VISUAL_STUDIO_SUBSCRIPTIONS_PAGE_SPEC = GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubVisualStudioSubscriptionsPage.class,
                    GitHubVisualStudioSubscriptionsPage::visualStudioSubscriptions,
                    GitHubVisualStudioSubscriptionsPage::totalCount);

    public GitHubEnterpriseAdminLicensingApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get consumed licenses ({@code GET /enterprises/{enterprise}/consumed-licenses}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubGetConsumedLicenses getConsumedLicenses(final String enterprise) throws IOException {
        return getConsumedLicenses(enterprise, GitHubPageRequest.none());
    }

    /**
     * Get consumed licenses ({@code GET /enterprises/{enterprise}/consumed-licenses}).
     *
     * @param enterprise the enterprise
     * @param request the page to start at
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubGetConsumedLicenses getConsumedLicenses(final String enterprise, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("enterprise-admin/get-consumed-licenses", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(request, PARAM_REQUEST);
        return caller.fetch(
                caller.pageParameters(
                        get(GET_CONSUMED_LICENSES, enterprise), request, Set.of(GitHubPageRequestKind.PAGE)),
                GitHubGetConsumedLicenses.class);
    }

    /**
     * Get license sync status ({@code GET /enterprises/{enterprise}/license-sync-status}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubGetLicenseSyncStatus getLicenseSyncStatus(final String enterprise) throws IOException {
        requireFlavor("enterprise-admin/get-license-sync-status", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(get(GET_LICENSE_SYNC_STATUS, enterprise), GitHubGetLicenseSyncStatus.class);
    }

    /**
     * Download server license ({@code GET /enterprises/{enterprise}/server-licenses/download}).
     *
     * @param enterprise the enterprise
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public long downloadServerLicense(final String enterprise, final OutputStream out) throws IOException {
        requireFlavor("enterprise-admin/download-server-license", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(out, "out");
        return caller.download(
                get(DOWNLOAD_SERVER_LICENSE, enterprise).withHeader("Accept", "application/octet-stream, */*;q=0.1"),
                out);
    }

    /**
     * Download server license ({@code GET /enterprises/{enterprise}/server-licenses/download}).
     *
     * @param enterprise the enterprise
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Path downloadServerLicense(final String enterprise, final Path target) throws IOException {
        requireFlavor("enterprise-admin/download-server-license", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(target, "target");
        return caller.download(
                get(DOWNLOAD_SERVER_LICENSE, enterprise).withHeader("Accept", "application/octet-stream, */*;q=0.1"),
                target);
    }

    /**
     * Get github advanced security billing ghe ({@code GET
     * /enterprises/{enterprise}/settings/billing/advanced-security}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubAdvancedSecurityActiveCommitters getGithubAdvancedSecurityBillingGhe(final String enterprise)
            throws IOException {
        return getGithubAdvancedSecurityBillingGhe(
                enterprise, GitHubGetGithubAdvancedSecurityBillingGheFilter.empty(), GitHubPageRequest.none());
    }

    /**
     * Get github advanced security billing ghe ({@code GET
     * /enterprises/{enterprise}/settings/billing/advanced-security}).
     *
     * @param enterprise the enterprise
     * @param request the page to start at
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubAdvancedSecurityActiveCommitters getGithubAdvancedSecurityBillingGhe(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        return getGithubAdvancedSecurityBillingGhe(
                enterprise, GitHubGetGithubAdvancedSecurityBillingGheFilter.empty(), request);
    }

    /**
     * Get github advanced security billing ghe ({@code GET
     * /enterprises/{enterprise}/settings/billing/advanced-security}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubAdvancedSecurityActiveCommitters getGithubAdvancedSecurityBillingGhe(
            final String enterprise, final GitHubGetGithubAdvancedSecurityBillingGheFilter filter) throws IOException {
        return getGithubAdvancedSecurityBillingGhe(enterprise, filter, GitHubPageRequest.none());
    }

    /**
     * Get github advanced security billing ghe ({@code GET
     * /enterprises/{enterprise}/settings/billing/advanced-security}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubAdvancedSecurityActiveCommitters getGithubAdvancedSecurityBillingGhe(
            final String enterprise,
            final GitHubGetGithubAdvancedSecurityBillingGheFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("billing/get-github-advanced-security-billing-ghe", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(filter, "filter");
        requireNonNull(request, PARAM_REQUEST);
        return caller.fetch(
                caller.pageParameters(
                        get(GET_GITHUB_ADVANCED_SECURITY_BILLING_GHE, enterprise)
                                .withQuery(filter.toQueryParameters()),
                        request,
                        Set.of(GitHubPageRequestKind.PAGE)),
                GitHubAdvancedSecurityActiveCommitters.class);
    }

    /**
     * List vss ({@code GET /enterprises/{enterprise}/visual-studio-subscriptions}).
     *
     * @param enterprise the enterprise
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubVisualStudioSubscriptionAssignment> listVss(final String enterprise) throws IOException {
        return listVss(enterprise, GitHubListVssFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List vss ({@code GET /enterprises/{enterprise}/visual-studio-subscriptions}).
     *
     * @param enterprise the enterprise
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubVisualStudioSubscriptionAssignment> listVss(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        return listVss(enterprise, GitHubListVssFilter.empty(), request);
    }

    /**
     * List vss ({@code GET /enterprises/{enterprise}/visual-studio-subscriptions}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubVisualStudioSubscriptionAssignment> listVss(
            final String enterprise, final GitHubListVssFilter filter) throws IOException {
        return listVss(enterprise, filter, GitHubPageRequest.byPage());
    }

    /**
     * List vss ({@code GET /enterprises/{enterprise}/visual-studio-subscriptions}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubVisualStudioSubscriptionAssignment> listVss(
            final String enterprise, final GitHubListVssFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("enterprise-admin/list-vss", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(filter, "filter");
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_VSS, filter.toQueryParameters(), request, VISUAL_STUDIO_SUBSCRIPTIONS_PAGE_SPEC, enterprise);
    }

    /**
     * Update vss manual match ({@code PUT
     * /enterprises/{enterprise}/visual-studio-subscriptions/{visual_studio_subscription_id}}).
     *
     * @param enterprise the enterprise
     * @param visualStudioSubscriptionId the visual studio subscription id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} or {@code visualStudioSubscriptionId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubVisualStudioSubscriptionAssignment updateVssManualMatch(
            final String enterprise,
            final String visualStudioSubscriptionId,
            final GitHubUpdateVssManualMatchPayload payload)
            throws IOException {
        requireFlavor("enterprise-admin/update-vss-manual-match", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(visualStudioSubscriptionId, "visualStudioSubscriptionId");
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(UPDATE_VSS_MANUAL_MATCH, enterprise, visualStudioSubscriptionId), payload),
                GitHubVisualStudioSubscriptionAssignment.class);
    }

    /**
     * Delete vss manual match ({@code DELETE
     * /enterprises/{enterprise}/visual-studio-subscriptions/{visual_studio_subscription_id}}).
     *
     * @param enterprise the enterprise
     * @param visualStudioSubscriptionId the visual studio subscription id
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} or {@code visualStudioSubscriptionId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubVisualStudioSubscriptionAssignment deleteVssManualMatch(
            final String enterprise, final String visualStudioSubscriptionId) throws IOException {
        requireFlavor("enterprise-admin/delete-vss-manual-match", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(visualStudioSubscriptionId, "visualStudioSubscriptionId");
        return caller.fetch(
                delete(UPDATE_VSS_MANUAL_MATCH, enterprise, visualStudioSubscriptionId),
                GitHubVisualStudioSubscriptionAssignment.class);
    }

    /**
     * Get license information ({@code GET /enterprise/settings/license}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubLicenseInfo getLicenseInformation() throws IOException {
        requireFlavor("enterprise-admin/get-license-information", GitHubFlavor.GHES);
        return caller.fetch(get(GET_LICENSE_INFORMATION), GitHubLicenseInfo.class);
    }
}
