package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationSimple;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitHubEnterpriseAdminOrgsApi extends GitHubResourceApi {
    private static final PathTemplate CREATE_ORG = PathTemplate.of("/admin/organizations");
    private static final PathTemplate UPDATE_ORG_NAME = PathTemplate.of("/admin/organizations/{org}");

    public GitHubEnterpriseAdminOrgsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Create org ({@code POST /admin/organizations}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubOrganizationSimple createOrg(final GitHubCreateOrgPayload payload) throws IOException {
        requireFlavor("enterprise-admin/create-org", GitHubFlavor.GHES);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(CREATE_ORG), payload), GitHubOrganizationSimple.class);
    }

    /**
     * Update org name ({@code PATCH /admin/organizations/{org}}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubUpdateOrgName updateOrgName(final String org, final GitHubUpdateOrgNamePayload payload)
            throws IOException {
        requireFlavor("enterprise-admin/update-org-name", GitHubFlavor.GHES);
        requireNotBlank(org, "org");
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(patch(UPDATE_ORG_NAME, org), payload), GitHubUpdateOrgName.class);
    }
}
