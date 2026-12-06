package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomProperty;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertySetPayload;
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

public final class GitHubOrganizationsCustomPropertiesApi extends GitHubResourceApi {
    private static final String PARAM_CUSTOMPROPERTYNAME = "customPropertyName";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_PAYLOAD = "payload";
    private static final PathTemplate EXTERNAL_PROPERTIES_FOR_REPOS_GET_ORGANI =
            PathTemplate.of("/orgs/{org}/properties/installations");
    private static final PathTemplate EXTERNAL_PROPERTIES_FOR_REPOS_GET_ORGA_2 =
            PathTemplate.of("/orgs/{org}/properties/installations/schema");
    private static final PathTemplate EXTERNAL_PROPERTIES_FOR_REPOS_CREATE_OR =
            PathTemplate.of("/orgs/{org}/properties/installations/values");
    private static final PathTemplate EXTERNAL_PROPERTIES_FOR_REPOS_CREATE_O_2 =
            PathTemplate.of("/orgs/{org}/properties/installations/values/{property_name}");
    private static final PathTemplate CUSTOM_PROPERTIES_FOR_REPOS_GET_ORGANIZA =
            PathTemplate.of("/orgs/{org}/properties/schema");
    private static final PathTemplate CUSTOM_PROPERTIES_FOR_REPOS_GET_ORGANI_2 =
            PathTemplate.of("/orgs/{org}/properties/schema/{custom_property_name}");
    private static final PathTemplate CUSTOM_PROPERTIES_FOR_REPOS_GET_ORGANI_3 =
            PathTemplate.of("/orgs/{org}/properties/values");
    private static final JsonType<List<GitHubOrganizationExternalPropertyInstallation>>
            ORGANIZATION_EXTERNAL_PROPERTY_INSTALLATION_LIST_TYPE =
                    JsonTypes.listOf(GitHubOrganizationExternalPropertyInstallation.class);
    private static final JsonType<List<GitHubExternalProperty>> EXTERNAL_PROPERTY_LIST_TYPE =
            JsonTypes.listOf(GitHubExternalProperty.class);
    private static final JsonType<List<GitHubCustomProperty>> CUSTOM_PROPERTY_LIST_TYPE =
            JsonTypes.listOf(GitHubCustomProperty.class);
    private static final JsonType<List<GitHubOrgRepoCustomPropertyValues>> ORG_REPO_CUSTOM_PROPERTY_VALUES_LIST_TYPE =
            JsonTypes.listOf(GitHubOrgRepoCustomPropertyValues.class);
    private static final GitHubListSpec<GitHubOrgRepoCustomPropertyValues> ORG_REPO_CUSTOM_PROPERTY_VALUES_SPEC =
            GitHubListSpec.pages(ORG_REPO_CUSTOM_PROPERTY_VALUES_LIST_TYPE);

    public GitHubOrganizationsCustomPropertiesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * External properties for repos get organization app installations ({@code GET
     * /orgs/{org}/properties/installations}).
     *
     * @param org the org
     * @return the items
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public List<GitHubOrganizationExternalPropertyInstallation>
            externalPropertiesForReposGetOrganizationAppInstallations(final String org) throws IOException {
        requireFlavor(
                "orgs/external-properties-for-repos-get-organization-app-installations",
                GitHubFlavor.CLOUD,
                GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(
                get(EXTERNAL_PROPERTIES_FOR_REPOS_GET_ORGANI, org),
                ORGANIZATION_EXTERNAL_PROPERTY_INSTALLATION_LIST_TYPE);
    }

    /**
     * External properties for repos register organization app installation ({@code POST
     * /orgs/{org}/properties/installations}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubOrganizationExternalPropertyInstallation externalPropertiesForReposRegisterOrganizationAppInstallation(
            final String org, final GitHubExternalPropertiesRegisterInstallationPayload payload) throws IOException {
        requireFlavor(
                "orgs/external-properties-for-repos-register-organization-app-installation",
                GitHubFlavor.CLOUD,
                GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(EXTERNAL_PROPERTIES_FOR_REPOS_GET_ORGANI, org), payload),
                GitHubOrganizationExternalPropertyInstallation.class);
    }

    /**
     * External properties for repos get organization definitions ({@code GET
     * /orgs/{org}/properties/installations/schema}).
     *
     * @param org the org
     * @return the items
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public List<GitHubExternalProperty> externalPropertiesForReposGetOrganizationDefinitions(final String org)
            throws IOException {
        requireFlavor(
                "orgs/external-properties-for-repos-get-organization-definitions",
                GitHubFlavor.CLOUD,
                GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(EXTERNAL_PROPERTIES_FOR_REPOS_GET_ORGA_2, org), EXTERNAL_PROPERTY_LIST_TYPE);
    }

    /**
     * External properties for repos create or update organization values ({@code PATCH
     * /orgs/{org}/properties/installations/values}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void externalPropertiesForReposCreateOrUpdateOrganizationValues(
            final String org, final GitHubExternalPropertiesCreateOrUpdateValuesPayload payload) throws IOException {
        requireFlavor(
                "orgs/external-properties-for-repos-create-or-update-organization-values",
                GitHubFlavor.CLOUD,
                GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(patch(EXTERNAL_PROPERTIES_FOR_REPOS_CREATE_OR, org), payload));
    }

    /**
     * External properties for repos create or update values for organization property ({@code PATCH
     * /orgs/{org}/properties/installations/values/{property_name}}).
     *
     * @param org the org
     * @param propertyName the property name
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} or {@code propertyName} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void externalPropertiesForReposCreateOrUpdateValuesForOrganizationProperty(
            final String org,
            final String propertyName,
            final GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayload payload)
            throws IOException {
        requireFlavor(
                "orgs/external-properties-for-repos-create-or-update-values-for-organization-property",
                GitHubFlavor.CLOUD,
                GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(propertyName, "propertyName");
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(patch(EXTERNAL_PROPERTIES_FOR_REPOS_CREATE_O_2, org, propertyName), payload));
    }

    /**
     * External properties for repos delete organization values ({@code DELETE
     * /orgs/{org}/properties/installations/values/{property_name}}).
     *
     * @param org the org
     * @param propertyName the property name
     * @throws IllegalArgumentException if {@code org} or {@code propertyName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void externalPropertiesForReposDeleteOrganizationValues(final String org, final String propertyName)
            throws IOException {
        requireFlavor(
                "orgs/external-properties-for-repos-delete-organization-values", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(propertyName, "propertyName");
        caller.send(delete(EXTERNAL_PROPERTIES_FOR_REPOS_CREATE_O_2, org, propertyName));
    }

    /**
     * Custom properties for repos get organization definitions ({@code GET /orgs/{org}/properties/schema}).
     *
     * @param org the org
     * @return the items
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubCustomProperty> customPropertiesForReposGetOrganizationDefinitions(final String org)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(CUSTOM_PROPERTIES_FOR_REPOS_GET_ORGANIZA, org), CUSTOM_PROPERTY_LIST_TYPE);
    }

    /**
     * Custom properties for repos create or update organization definitions ({@code PATCH
     * /orgs/{org}/properties/schema}).
     *
     * @param org the org
     * @param payload the request body
     * @return the items
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubCustomProperty> customPropertiesForReposCreateOrUpdateOrganizationDefinitions(
            final String org, final GitHubCreateOrUpdateOrganizationDefinitionsPayload payload) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(CUSTOM_PROPERTIES_FOR_REPOS_GET_ORGANIZA, org), payload), CUSTOM_PROPERTY_LIST_TYPE);
    }

    /**
     * Custom properties for repos get organization definition ({@code GET
     * /orgs/{org}/properties/schema/{custom_property_name}}).
     *
     * @param org the org
     * @param customPropertyName the custom property name
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} or {@code customPropertyName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubCustomProperty> customPropertiesForReposGetOrganizationDefinition(
            final String org, final String customPropertyName) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(customPropertyName, PARAM_CUSTOMPROPERTYNAME);
        return caller.find(
                get(CUSTOM_PROPERTIES_FOR_REPOS_GET_ORGANI_2, org, customPropertyName), GitHubCustomProperty.class);
    }

    /**
     * Custom properties for repos create or update organization definition ({@code PUT
     * /orgs/{org}/properties/schema/{custom_property_name}}).
     *
     * @param org the org
     * @param customPropertyName the custom property name
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} or {@code customPropertyName} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubCustomProperty customPropertiesForReposCreateOrUpdateOrganizationDefinition(
            final String org, final String customPropertyName, final GitHubCustomPropertySetPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(customPropertyName, PARAM_CUSTOMPROPERTYNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(CUSTOM_PROPERTIES_FOR_REPOS_GET_ORGANI_2, org, customPropertyName), payload),
                GitHubCustomProperty.class);
    }

    /**
     * Custom properties for repos delete organization definition ({@code DELETE
     * /orgs/{org}/properties/schema/{custom_property_name}}).
     *
     * @param org the org
     * @param customPropertyName the custom property name
     * @throws IllegalArgumentException if {@code org} or {@code customPropertyName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void customPropertiesForReposDeleteOrganizationDefinition(final String org, final String customPropertyName)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(customPropertyName, PARAM_CUSTOMPROPERTYNAME);
        caller.send(delete(CUSTOM_PROPERTIES_FOR_REPOS_GET_ORGANI_2, org, customPropertyName));
    }

    /**
     * Custom properties for repos get organization values ({@code GET /orgs/{org}/properties/values}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrgRepoCustomPropertyValues> customPropertiesForReposGetOrganizationValues(final String org)
            throws IOException {
        return customPropertiesForReposGetOrganizationValues(
                org, GitHubOrganizationsCustomPropertyValuesFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * Custom properties for repos get organization values ({@code GET /orgs/{org}/properties/values}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrgRepoCustomPropertyValues> customPropertiesForReposGetOrganizationValues(
            final String org, final GitHubPageRequest request) throws IOException {
        return customPropertiesForReposGetOrganizationValues(
                org, GitHubOrganizationsCustomPropertyValuesFilter.empty(), request);
    }

    /**
     * Custom properties for repos get organization values ({@code GET /orgs/{org}/properties/values}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrgRepoCustomPropertyValues> customPropertiesForReposGetOrganizationValues(
            final String org, final GitHubOrganizationsCustomPropertyValuesFilter filter) throws IOException {
        return customPropertiesForReposGetOrganizationValues(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * Custom properties for repos get organization values ({@code GET /orgs/{org}/properties/values}).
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
    public GitHubPage<GitHubOrgRepoCustomPropertyValues> customPropertiesForReposGetOrganizationValues(
            final String org,
            final GitHubOrganizationsCustomPropertyValuesFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(
                CUSTOM_PROPERTIES_FOR_REPOS_GET_ORGANI_3,
                filter.toQueryParameters(),
                request,
                ORG_REPO_CUSTOM_PROPERTY_VALUES_SPEC,
                org);
    }

    /**
     * Custom properties for repos create or update organization values ({@code PATCH /orgs/{org}/properties/values}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void customPropertiesForReposCreateOrUpdateOrganizationValues(
            final String org, final GitHubCreateOrUpdateOrganizationValuesPayload payload) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(patch(CUSTOM_PROPERTIES_FOR_REPOS_GET_ORGANI_3, org), payload));
    }
}
