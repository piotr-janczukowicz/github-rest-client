package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyValue;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;

public final class GitHubOrganizationsCustomPropertiesForOrgsApi extends GitHubResourceApi {
    private static final PathTemplate CUSTOM_PROPERTIES_FOR_ORGS_GET_ORGANIZAT =
            PathTemplate.of("/organizations/{org}/org-properties/values");
    private static final JsonType<List<GitHubCustomPropertyValue>> CUSTOM_PROPERTY_VALUE_LIST_TYPE =
            JsonTypes.listOf(GitHubCustomPropertyValue.class);

    public GitHubOrganizationsCustomPropertiesForOrgsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Custom properties for orgs get organization values ({@code GET /organizations/{org}/org-properties/values}).
     *
     * @param org the org
     * @return the items
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public List<GitHubCustomPropertyValue> customPropertiesForOrgsGetOrganizationValues(final String org)
            throws IOException {
        requireFlavor("orgs/custom-properties-for-orgs-get-organization-values", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, "org");
        return caller.fetch(get(CUSTOM_PROPERTIES_FOR_ORGS_GET_ORGANIZAT, org), CUSTOM_PROPERTY_VALUE_LIST_TYPE);
    }

    /**
     * Custom properties for orgs create or update organization values ({@code PATCH
     * /organizations/{org}/org-properties/values}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void customPropertiesForOrgsCreateOrUpdateOrganizationValues(
            final String org, final GitHubCustomPropertiesForOrgsCreateOrUpdateValuesPayload payload)
            throws IOException {
        requireFlavor(
                "orgs/custom-properties-for-orgs-create-or-update-organization-values",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(org, "org");
        requireNonNull(payload, "payload");
        caller.send(caller.json(patch(CUSTOM_PROPERTIES_FOR_ORGS_GET_ORGANIZAT, org), payload));
    }
}
