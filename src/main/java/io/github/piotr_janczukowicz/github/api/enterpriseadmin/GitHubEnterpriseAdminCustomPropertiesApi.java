package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomProperty;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertySetPayload;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public final class GitHubEnterpriseAdminCustomPropertiesApi extends GitHubResourceApi {
    private static final String PARAM_CUSTOMPROPERTYNAME = "customPropertyName";
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final PathTemplate CUSTOM_PROPERTIES_FOR_REPOS_GET_ENTERPRI =
            PathTemplate.of("/enterprises/{enterprise}/properties/schema");
    private static final PathTemplate CUSTOM_PROPERTIES_FOR_REPOS_PROMOTE_DEFI = PathTemplate.of(
            "/enterprises/{enterprise}/properties/schema/organizations/{org}/{custom_property_name}/promote");
    private static final PathTemplate CUSTOM_PROPERTIES_FOR_REPOS_GET_ENTERP_2 =
            PathTemplate.of("/enterprises/{enterprise}/properties/schema/{custom_property_name}");
    private static final JsonType<List<GitHubCustomProperty>> CUSTOM_PROPERTY_LIST_TYPE =
            JsonTypes.listOf(GitHubCustomProperty.class);

    public GitHubEnterpriseAdminCustomPropertiesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Custom properties for repos get enterprise definitions ({@code GET /enterprises/{enterprise}/properties/schema}).
     *
     * @param enterprise the enterprise
     * @return the items
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public List<GitHubCustomProperty> customPropertiesForReposGetEnterpriseDefinitions(final String enterprise)
            throws IOException {
        requireFlavor(
                "enterprise-admin/custom-properties-for-repos-get-enterprise-definitions",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(get(CUSTOM_PROPERTIES_FOR_REPOS_GET_ENTERPRI, enterprise), CUSTOM_PROPERTY_LIST_TYPE);
    }

    /**
     * Custom properties for repos create or update enterprise definitions ({@code PATCH
     * /enterprises/{enterprise}/properties/schema}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the items
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public List<GitHubCustomProperty> customPropertiesForReposCreateOrUpdateEnterpriseDefinitions(
            final String enterprise, final GitHubCustomPropertiesCreateOrUpdateEnterpriseDefinitionsPayload payload)
            throws IOException {
        requireFlavor(
                "enterprise-admin/custom-properties-for-repos-create-or-update-enterprise-definitions",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(CUSTOM_PROPERTIES_FOR_REPOS_GET_ENTERPRI, enterprise), payload),
                CUSTOM_PROPERTY_LIST_TYPE);
    }

    /**
     * Custom properties for repos promote definition to enterprise ({@code PUT
     * /enterprises/{enterprise}/properties/schema/organizations/{org}/{custom_property_name}/promote}).
     *
     * @param enterprise the enterprise
     * @param org the org
     * @param customPropertyName the custom property name
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise}, {@code org} or {@code customPropertyName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubCustomProperty customPropertiesForReposPromoteDefinitionToEnterprise(
            final String enterprise, final String org, final String customPropertyName) throws IOException {
        requireFlavor(
                "enterprise-admin/custom-properties-for-repos-promote-definition-to-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(org, "org");
        requireNotBlank(customPropertyName, PARAM_CUSTOMPROPERTYNAME);
        return caller.fetch(
                put(CUSTOM_PROPERTIES_FOR_REPOS_PROMOTE_DEFI, enterprise, org, customPropertyName),
                GitHubCustomProperty.class);
    }

    /**
     * Custom properties for repos get enterprise definition ({@code GET
     * /enterprises/{enterprise}/properties/schema/{custom_property_name}}).
     *
     * @param enterprise the enterprise
     * @param customPropertyName the custom property name
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} or {@code customPropertyName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public Optional<GitHubCustomProperty> customPropertiesForReposGetEnterpriseDefinition(
            final String enterprise, final String customPropertyName) throws IOException {
        requireFlavor(
                "enterprise-admin/custom-properties-for-repos-get-enterprise-definition",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(customPropertyName, PARAM_CUSTOMPROPERTYNAME);
        return caller.find(
                get(CUSTOM_PROPERTIES_FOR_REPOS_GET_ENTERP_2, enterprise, customPropertyName),
                GitHubCustomProperty.class);
    }

    /**
     * Custom properties for repos create or update enterprise definition ({@code PUT
     * /enterprises/{enterprise}/properties/schema/{custom_property_name}}).
     *
     * @param enterprise the enterprise
     * @param customPropertyName the custom property name
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} or {@code customPropertyName} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubCustomProperty customPropertiesForReposCreateOrUpdateEnterpriseDefinition(
            final String enterprise, final String customPropertyName, final GitHubCustomPropertySetPayload payload)
            throws IOException {
        requireFlavor(
                "enterprise-admin/custom-properties-for-repos-create-or-update-enterprise-definition",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(customPropertyName, PARAM_CUSTOMPROPERTYNAME);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(CUSTOM_PROPERTIES_FOR_REPOS_GET_ENTERP_2, enterprise, customPropertyName), payload),
                GitHubCustomProperty.class);
    }

    /**
     * Custom properties for repos delete enterprise definition ({@code DELETE
     * /enterprises/{enterprise}/properties/schema/{custom_property_name}}).
     *
     * @param enterprise the enterprise
     * @param customPropertyName the custom property name
     * @throws IllegalArgumentException if {@code enterprise} or {@code customPropertyName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void customPropertiesForReposDeleteEnterpriseDefinition(
            final String enterprise, final String customPropertyName) throws IOException {
        requireFlavor(
                "enterprise-admin/custom-properties-for-repos-delete-enterprise-definition",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(customPropertyName, PARAM_CUSTOMPROPERTYNAME);
        caller.send(delete(CUSTOM_PROPERTIES_FOR_REPOS_GET_ENTERP_2, enterprise, customPropertyName));
    }
}
