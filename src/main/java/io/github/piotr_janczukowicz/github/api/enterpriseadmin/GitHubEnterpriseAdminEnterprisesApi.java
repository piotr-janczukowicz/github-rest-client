package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitHubEnterpriseAdminEnterprisesApi extends GitHubResourceApi {
    private static final PathTemplate DISABLE_ACCESS_RESTRICTIONS =
            PathTemplate.of("/enterprises/{enterprise}/access-restrictions/disable");
    private static final PathTemplate ENABLE_ACCESS_RESTRICTIONS =
            PathTemplate.of("/enterprises/{enterprise}/access-restrictions/enable");

    public GitHubEnterpriseAdminEnterprisesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Disable access restrictions ({@code POST /enterprises/{enterprise}/access-restrictions/disable}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubEnterpriseAccessRestrictions disableAccessRestrictions(final String enterprise) throws IOException {
        requireFlavor("enterprise-admin/disable-access-restrictions", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, "enterprise");
        return caller.fetch(post(DISABLE_ACCESS_RESTRICTIONS, enterprise), GitHubEnterpriseAccessRestrictions.class);
    }

    /**
     * Enable access restrictions ({@code POST /enterprises/{enterprise}/access-restrictions/enable}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubEnterpriseAccessRestrictions enableAccessRestrictions(final String enterprise) throws IOException {
        requireFlavor("enterprise-admin/enable-access-restrictions", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, "enterprise");
        return caller.fetch(post(ENABLE_ACCESS_RESTRICTIONS, enterprise), GitHubEnterpriseAccessRestrictions.class);
    }
}
