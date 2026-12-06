package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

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
import java.util.Map;
import java.util.Optional;

public final class GitHubEnterpriseAdminCustomPropertiesForOrgsApi extends GitHubResourceApi {
    private static final String PARAM_CUSTOMPROPERTYNAME = "customPropertyName";
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_PAYLOAD = "payload";
    private static final PathTemplate CUSTOM_PROPERTIES_FOR_ORGS_GET_ENTERPRIS =
            PathTemplate.of("/enterprises/{enterprise}/org-properties/schema");
    private static final PathTemplate CUSTOM_PROPERTIES_FOR_ORGS_GET_ENTERPR_2 =
            PathTemplate.of("/enterprises/{enterprise}/org-properties/schema/{custom_property_name}");
    private static final PathTemplate CUSTOM_PROPERTIES_FOR_ORGS_GET_ENTERPR_3 =
            PathTemplate.of("/enterprises/{enterprise}/org-properties/values");
    private static final JsonType<List<GitHubOrganizationCustomProperty>> ORGANIZATION_CUSTOM_PROPERTY_LIST_TYPE =
            JsonTypes.listOf(GitHubOrganizationCustomProperty.class);
    private static final JsonType<List<GitHubEnterpriseOrgPropertyValues>> ENTERPRISE_ORG_PROPERTY_VALUES_LIST_TYPE =
            JsonTypes.listOf(GitHubEnterpriseOrgPropertyValues.class);
    private static final GitHubListSpec<GitHubEnterpriseOrgPropertyValues> ENTERPRISE_ORG_PROPERTY_VALUES_SPEC =
            GitHubListSpec.pages(ENTERPRISE_ORG_PROPERTY_VALUES_LIST_TYPE);

    public GitHubEnterpriseAdminCustomPropertiesForOrgsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Custom properties for orgs get enterprise definitions ({@code GET
     * /enterprises/{enterprise}/org-properties/schema}).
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
    public List<GitHubOrganizationCustomProperty> customPropertiesForOrgsGetEnterpriseDefinitions(
            final String enterprise) throws IOException {
        requireFlavor(
                "enterprise-admin/custom-properties-for-orgs-get-enterprise-definitions",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(CUSTOM_PROPERTIES_FOR_ORGS_GET_ENTERPRIS, enterprise), ORGANIZATION_CUSTOM_PROPERTY_LIST_TYPE);
    }

    /**
     * Custom properties for orgs create or update enterprise definitions ({@code PATCH
     * /enterprises/{enterprise}/org-properties/schema}).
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
    public List<GitHubOrganizationCustomProperty> customPropertiesForOrgsCreateOrUpdateEnterpriseDefinitions(
            final String enterprise, final GitHubCreateOrUpdateEnterpriseDefinitionsPayload payload)
            throws IOException {
        requireFlavor(
                "enterprise-admin/custom-properties-for-orgs-create-or-update-enterprise-definitions",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(CUSTOM_PROPERTIES_FOR_ORGS_GET_ENTERPRIS, enterprise), payload),
                ORGANIZATION_CUSTOM_PROPERTY_LIST_TYPE);
    }

    /**
     * Custom properties for orgs get enterprise definition ({@code GET
     * /enterprises/{enterprise}/org-properties/schema/{custom_property_name}}).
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
    public Optional<GitHubOrganizationCustomProperty> customPropertiesForOrgsGetEnterpriseDefinition(
            final String enterprise, final String customPropertyName) throws IOException {
        requireFlavor(
                "enterprise-admin/custom-properties-for-orgs-get-enterprise-definition",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(customPropertyName, PARAM_CUSTOMPROPERTYNAME);
        return caller.find(
                get(CUSTOM_PROPERTIES_FOR_ORGS_GET_ENTERPR_2, enterprise, customPropertyName),
                GitHubOrganizationCustomProperty.class);
    }

    /**
     * Custom properties for orgs create or update enterprise definition ({@code PUT
     * /enterprises/{enterprise}/org-properties/schema/{custom_property_name}}).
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
    public GitHubOrganizationCustomProperty customPropertiesForOrgsCreateOrUpdateEnterpriseDefinition(
            final String enterprise,
            final String customPropertyName,
            final GitHubOrganizationCustomPropertyPayload payload)
            throws IOException {
        requireFlavor(
                "enterprise-admin/custom-properties-for-orgs-create-or-update-enterprise-definition",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(customPropertyName, PARAM_CUSTOMPROPERTYNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(CUSTOM_PROPERTIES_FOR_ORGS_GET_ENTERPR_2, enterprise, customPropertyName), payload),
                GitHubOrganizationCustomProperty.class);
    }

    /**
     * Custom properties for orgs delete enterprise definition ({@code DELETE
     * /enterprises/{enterprise}/org-properties/schema/{custom_property_name}}).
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
    public void customPropertiesForOrgsDeleteEnterpriseDefinition(
            final String enterprise, final String customPropertyName) throws IOException {
        requireFlavor(
                "enterprise-admin/custom-properties-for-orgs-delete-enterprise-definition",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(customPropertyName, PARAM_CUSTOMPROPERTYNAME);
        caller.send(delete(CUSTOM_PROPERTIES_FOR_ORGS_GET_ENTERPR_2, enterprise, customPropertyName));
    }

    /**
     * Custom properties for orgs get enterprise values ({@code GET /enterprises/{enterprise}/org-properties/values}).
     *
     * @param enterprise the enterprise
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubEnterpriseOrgPropertyValues> customPropertiesForOrgsGetEnterpriseValues(
            final String enterprise) throws IOException {
        return customPropertiesForOrgsGetEnterpriseValues(enterprise, GitHubPageRequest.byPage());
    }

    /**
     * Custom properties for orgs get enterprise values ({@code GET /enterprises/{enterprise}/org-properties/values}).
     *
     * @param enterprise the enterprise
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubEnterpriseOrgPropertyValues> customPropertiesForOrgsGetEnterpriseValues(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        requireFlavor(
                "enterprise-admin/custom-properties-for-orgs-get-enterprise-values",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(request, "request");
        return list(
                CUSTOM_PROPERTIES_FOR_ORGS_GET_ENTERPR_3,
                Map.of(),
                request,
                ENTERPRISE_ORG_PROPERTY_VALUES_SPEC,
                enterprise);
    }

    /**
     * Custom properties for orgs create or update enterprise values ({@code PATCH
     * /enterprises/{enterprise}/org-properties/values}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void customPropertiesForOrgsCreateOrUpdateEnterpriseValues(
            final String enterprise, final GitHubCreateOrUpdateEnterpriseValuesPayload payload) throws IOException {
        requireFlavor(
                "enterprise-admin/custom-properties-for-orgs-create-or-update-enterprise-values",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(patch(CUSTOM_PROPERTIES_FOR_ORGS_GET_ENTERPR_3, enterprise), payload));
    }
}
