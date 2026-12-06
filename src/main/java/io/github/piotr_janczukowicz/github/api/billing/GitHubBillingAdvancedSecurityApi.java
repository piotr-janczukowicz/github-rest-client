package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubAdvancedSecurityActiveCommitters;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKind;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Set;

public final class GitHubBillingAdvancedSecurityApi extends GitHubResourceApi {
    private static final PathTemplate GET_GITHUB_ADVANCED_SECURITY_BILLING_ORG =
            PathTemplate.of("/orgs/{org}/settings/billing/advanced-security");

    public GitHubBillingAdvancedSecurityApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get github advanced security billing org ({@code GET /orgs/{org}/settings/billing/advanced-security}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubAdvancedSecurityActiveCommitters getGithubAdvancedSecurityBillingOrg(final String org)
            throws IOException {
        return getGithubAdvancedSecurityBillingOrg(
                org, GitHubGetGithubAdvancedSecurityBillingOrgFilter.empty(), GitHubPageRequest.none());
    }

    /**
     * Get github advanced security billing org ({@code GET /orgs/{org}/settings/billing/advanced-security}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubAdvancedSecurityActiveCommitters getGithubAdvancedSecurityBillingOrg(
            final String org, final GitHubPageRequest request) throws IOException {
        return getGithubAdvancedSecurityBillingOrg(
                org, GitHubGetGithubAdvancedSecurityBillingOrgFilter.empty(), request);
    }

    /**
     * Get github advanced security billing org ({@code GET /orgs/{org}/settings/billing/advanced-security}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubAdvancedSecurityActiveCommitters getGithubAdvancedSecurityBillingOrg(
            final String org, final GitHubGetGithubAdvancedSecurityBillingOrgFilter filter) throws IOException {
        return getGithubAdvancedSecurityBillingOrg(org, filter, GitHubPageRequest.none());
    }

    /**
     * Get github advanced security billing org ({@code GET /orgs/{org}/settings/billing/advanced-security}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubAdvancedSecurityActiveCommitters getGithubAdvancedSecurityBillingOrg(
            final String org,
            final GitHubGetGithubAdvancedSecurityBillingOrgFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("billing/get-github-advanced-security-billing-org", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, "org");
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return caller.fetch(
                caller.pageParameters(
                        get(GET_GITHUB_ADVANCED_SECURITY_BILLING_ORG, org).withQuery(filter.toQueryParameters()),
                        request,
                        Set.of(GitHubPageRequestKind.PAGE)),
                GitHubAdvancedSecurityActiveCommitters.class);
    }
}
