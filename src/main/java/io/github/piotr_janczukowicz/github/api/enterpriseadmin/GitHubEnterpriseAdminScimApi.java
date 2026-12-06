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
import io.github.piotr_janczukowicz.http.HttpHeaders;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;

public final class GitHubEnterpriseAdminScimApi extends GitHubResourceApi {
    private static final String PARAM_ACCEPT = "Accept";
    private static final String MEDIA_APPLICATION_SCIM_JSON = "application/scim+json";
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_SCIMGROUPID = "scimGroupId";
    private static final String PARAM_SCIMUSERID = "scimUserId";
    private static final PathTemplate LIST_PROVISIONED_GROUPS_ENTERPRISE =
            PathTemplate.of("/scim/v2/enterprises/{enterprise}/Groups");
    private static final PathTemplate GET_PROVISIONING_INFORMATION_FOR_ENTERPR =
            PathTemplate.of("/scim/v2/enterprises/{enterprise}/Groups/{scim_group_id}");
    private static final PathTemplate LIST_PROVISIONED_IDENTITIES_ENTERPRISE =
            PathTemplate.of("/scim/v2/enterprises/{enterprise}/Users");
    private static final PathTemplate GET_PROVISIONING_INFORMATION_FOR_ENTER_2 =
            PathTemplate.of("/scim/v2/enterprises/{enterprise}/Users/{scim_user_id}");
    private static final GitHubListSpec<GitHubScimEnterpriseGroupResponse> SCIM_ENTERPRISE_GROUP_LIST_START_INDEX_SPEC =
            GitHubListSpec.wrappedStartIndex(
                    GitHubScimEnterpriseGroupList.class,
                    GitHubScimEnterpriseGroupList::resources,
                    GitHubScimEnterpriseGroupList::totalResults);
    private static final GitHubListSpec<GitHubScimEnterpriseUserResponse> SCIM_ENTERPRISE_USER_LIST_START_INDEX_SPEC =
            GitHubListSpec.wrappedStartIndex(
                    GitHubScimEnterpriseUserList.class,
                    GitHubScimEnterpriseUserList::resources,
                    GitHubScimEnterpriseUserList::totalResults);

    public GitHubEnterpriseAdminScimApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List provisioned groups enterprise ({@code GET /scim/v2/enterprises/{enterprise}/Groups}).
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
    public GitHubPage<GitHubScimEnterpriseGroupResponse> listProvisionedGroupsEnterprise(final String enterprise)
            throws IOException {
        return listProvisionedGroupsEnterprise(
                enterprise, GitHubListProvisionedGroupsEnterpriseFilter.empty(), GitHubPageRequest.byStartIndex());
    }

    /**
     * List provisioned groups enterprise ({@code GET /scim/v2/enterprises/{enterprise}/Groups}).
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
    public GitHubPage<GitHubScimEnterpriseGroupResponse> listProvisionedGroupsEnterprise(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        return listProvisionedGroupsEnterprise(
                enterprise, GitHubListProvisionedGroupsEnterpriseFilter.empty(), request);
    }

    /**
     * List provisioned groups enterprise ({@code GET /scim/v2/enterprises/{enterprise}/Groups}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubScimEnterpriseGroupResponse> listProvisionedGroupsEnterprise(
            final String enterprise, final GitHubListProvisionedGroupsEnterpriseFilter filter) throws IOException {
        return listProvisionedGroupsEnterprise(enterprise, filter, GitHubPageRequest.byStartIndex());
    }

    /**
     * List provisioned groups enterprise ({@code GET /scim/v2/enterprises/{enterprise}/Groups}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubScimEnterpriseGroupResponse> listProvisionedGroupsEnterprise(
            final String enterprise,
            final GitHubListProvisionedGroupsEnterpriseFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("enterprise-admin/list-provisioned-groups-enterprise", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, "request");
        return list(
                LIST_PROVISIONED_GROUPS_ENTERPRISE,
                filter.toQueryParameters(),
                request,
                SCIM_ENTERPRISE_GROUP_LIST_START_INDEX_SPEC,
                HttpHeaders.of(PARAM_ACCEPT, MEDIA_APPLICATION_SCIM_JSON),
                enterprise);
    }

    /**
     * Provision enterprise group ({@code POST /scim/v2/enterprises/{enterprise}/Groups}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubScimEnterpriseGroupResponse provisionEnterpriseGroup(
            final String enterprise, final GitHubScimEnterpriseGroup payload) throws IOException {
        requireFlavor("enterprise-admin/provision-enterprise-group", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(
                        post(LIST_PROVISIONED_GROUPS_ENTERPRISE, enterprise)
                                .withHeader(PARAM_ACCEPT, MEDIA_APPLICATION_SCIM_JSON),
                        payload),
                GitHubScimEnterpriseGroupResponse.class);
    }

    /**
     * Get provisioning information for enterprise group ({@code GET
     * /scim/v2/enterprises/{enterprise}/Groups/{scim_group_id}}).
     *
     * @param enterprise the enterprise
     * @param scimGroupId the scim group id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} or {@code scimGroupId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public Optional<GitHubScimEnterpriseGroupResponse> getProvisioningInformationForEnterpriseGroup(
            final String enterprise, final String scimGroupId) throws IOException {
        return getProvisioningInformationForEnterpriseGroup(
                enterprise, scimGroupId, GitHubGetProvisioningInformationForEnterpriseGroupFilter.empty());
    }

    /**
     * Get provisioning information for enterprise group ({@code GET
     * /scim/v2/enterprises/{enterprise}/Groups/{scim_group_id}}).
     *
     * @param enterprise the enterprise
     * @param scimGroupId the scim group id
     * @param filter the optional query parameters
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} or {@code scimGroupId} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public Optional<GitHubScimEnterpriseGroupResponse> getProvisioningInformationForEnterpriseGroup(
            final String enterprise,
            final String scimGroupId,
            final GitHubGetProvisioningInformationForEnterpriseGroupFilter filter)
            throws IOException {
        requireFlavor(
                "enterprise-admin/get-provisioning-information-for-enterprise-group",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(scimGroupId, PARAM_SCIMGROUPID);
        requireNonNull(filter, PARAM_FILTER);
        return caller.find(
                get(GET_PROVISIONING_INFORMATION_FOR_ENTERPR, enterprise, scimGroupId)
                        .withQuery(filter.toQueryParameters())
                        .withHeader(PARAM_ACCEPT, MEDIA_APPLICATION_SCIM_JSON),
                GitHubScimEnterpriseGroupResponse.class);
    }

    /**
     * Set information for provisioned enterprise group ({@code PUT
     * /scim/v2/enterprises/{enterprise}/Groups/{scim_group_id}}).
     *
     * @param enterprise the enterprise
     * @param scimGroupId the scim group id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} or {@code scimGroupId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @SuppressWarnings("PMD.LinguisticNaming")
    public GitHubScimEnterpriseGroupResponse setInformationForProvisionedEnterpriseGroup(
            final String enterprise, final String scimGroupId, final GitHubScimEnterpriseGroup payload)
            throws IOException {
        requireFlavor(
                "enterprise-admin/set-information-for-provisioned-enterprise-group",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(scimGroupId, PARAM_SCIMGROUPID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(
                        put(GET_PROVISIONING_INFORMATION_FOR_ENTERPR, enterprise, scimGroupId)
                                .withHeader(PARAM_ACCEPT, MEDIA_APPLICATION_SCIM_JSON),
                        payload),
                GitHubScimEnterpriseGroupResponse.class);
    }

    /**
     * Update attribute for enterprise group ({@code PATCH /scim/v2/enterprises/{enterprise}/Groups/{scim_group_id}}).
     *
     * @param enterprise the enterprise
     * @param scimGroupId the scim group id
     * @param payload the request body
     * @return the resource, or empty when GitHub answers with no body
     * @throws IllegalArgumentException if {@code enterprise} or {@code scimGroupId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public Optional<GitHubScimEnterpriseGroupResponse> updateAttributeForEnterpriseGroup(
            final String enterprise, final String scimGroupId, final GitHubPatchSchema payload) throws IOException {
        requireFlavor("enterprise-admin/update-attribute-for-enterprise-group", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(scimGroupId, PARAM_SCIMGROUPID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetchOptional(
                caller.json(
                        patch(GET_PROVISIONING_INFORMATION_FOR_ENTERPR, enterprise, scimGroupId)
                                .withHeader(PARAM_ACCEPT, MEDIA_APPLICATION_SCIM_JSON),
                        payload),
                GitHubScimEnterpriseGroupResponse.class);
    }

    /**
     * Delete scim group from enterprise ({@code DELETE /scim/v2/enterprises/{enterprise}/Groups/{scim_group_id}}).
     *
     * @param enterprise the enterprise
     * @param scimGroupId the scim group id
     * @throws IllegalArgumentException if {@code enterprise} or {@code scimGroupId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void deleteScimGroupFromEnterprise(final String enterprise, final String scimGroupId) throws IOException {
        requireFlavor("enterprise-admin/delete-scim-group-from-enterprise", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(scimGroupId, PARAM_SCIMGROUPID);
        caller.send(delete(GET_PROVISIONING_INFORMATION_FOR_ENTERPR, enterprise, scimGroupId)
                .withHeader(PARAM_ACCEPT, MEDIA_APPLICATION_SCIM_JSON));
    }

    /**
     * List provisioned identities enterprise ({@code GET /scim/v2/enterprises/{enterprise}/Users}).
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
    public GitHubPage<GitHubScimEnterpriseUserResponse> listProvisionedIdentitiesEnterprise(final String enterprise)
            throws IOException {
        return listProvisionedIdentitiesEnterprise(
                enterprise, GitHubListProvisionedIdentitiesEnterpriseFilter.empty(), GitHubPageRequest.byStartIndex());
    }

    /**
     * List provisioned identities enterprise ({@code GET /scim/v2/enterprises/{enterprise}/Users}).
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
    public GitHubPage<GitHubScimEnterpriseUserResponse> listProvisionedIdentitiesEnterprise(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        return listProvisionedIdentitiesEnterprise(
                enterprise, GitHubListProvisionedIdentitiesEnterpriseFilter.empty(), request);
    }

    /**
     * List provisioned identities enterprise ({@code GET /scim/v2/enterprises/{enterprise}/Users}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubScimEnterpriseUserResponse> listProvisionedIdentitiesEnterprise(
            final String enterprise, final GitHubListProvisionedIdentitiesEnterpriseFilter filter) throws IOException {
        return listProvisionedIdentitiesEnterprise(enterprise, filter, GitHubPageRequest.byStartIndex());
    }

    /**
     * List provisioned identities enterprise ({@code GET /scim/v2/enterprises/{enterprise}/Users}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubScimEnterpriseUserResponse> listProvisionedIdentitiesEnterprise(
            final String enterprise,
            final GitHubListProvisionedIdentitiesEnterpriseFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("enterprise-admin/list-provisioned-identities-enterprise", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, "request");
        return list(
                LIST_PROVISIONED_IDENTITIES_ENTERPRISE,
                filter.toQueryParameters(),
                request,
                SCIM_ENTERPRISE_USER_LIST_START_INDEX_SPEC,
                HttpHeaders.of(PARAM_ACCEPT, MEDIA_APPLICATION_SCIM_JSON),
                enterprise);
    }

    /**
     * Provision enterprise user ({@code POST /scim/v2/enterprises/{enterprise}/Users}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubScimEnterpriseUserResponse provisionEnterpriseUser(
            final String enterprise, final GitHubScimEnterpriseUser payload) throws IOException {
        requireFlavor("enterprise-admin/provision-enterprise-user", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(
                        post(LIST_PROVISIONED_IDENTITIES_ENTERPRISE, enterprise)
                                .withHeader(PARAM_ACCEPT, MEDIA_APPLICATION_SCIM_JSON),
                        payload),
                GitHubScimEnterpriseUserResponse.class);
    }

    /**
     * Get provisioning information for enterprise user ({@code GET
     * /scim/v2/enterprises/{enterprise}/Users/{scim_user_id}}).
     *
     * @param enterprise the enterprise
     * @param scimUserId the scim user id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} or {@code scimUserId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public Optional<GitHubScimEnterpriseUserResponse> getProvisioningInformationForEnterpriseUser(
            final String enterprise, final String scimUserId) throws IOException {
        requireFlavor(
                "enterprise-admin/get-provisioning-information-for-enterprise-user",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(scimUserId, PARAM_SCIMUSERID);
        return caller.find(
                get(GET_PROVISIONING_INFORMATION_FOR_ENTER_2, enterprise, scimUserId)
                        .withHeader(PARAM_ACCEPT, MEDIA_APPLICATION_SCIM_JSON),
                GitHubScimEnterpriseUserResponse.class);
    }

    /**
     * Set information for provisioned enterprise user ({@code PUT
     * /scim/v2/enterprises/{enterprise}/Users/{scim_user_id}}).
     *
     * @param enterprise the enterprise
     * @param scimUserId the scim user id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} or {@code scimUserId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @SuppressWarnings("PMD.LinguisticNaming")
    public GitHubScimEnterpriseUserResponse setInformationForProvisionedEnterpriseUser(
            final String enterprise, final String scimUserId, final GitHubScimEnterpriseUser payload)
            throws IOException {
        requireFlavor(
                "enterprise-admin/set-information-for-provisioned-enterprise-user",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(scimUserId, PARAM_SCIMUSERID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(
                        put(GET_PROVISIONING_INFORMATION_FOR_ENTER_2, enterprise, scimUserId)
                                .withHeader(PARAM_ACCEPT, MEDIA_APPLICATION_SCIM_JSON),
                        payload),
                GitHubScimEnterpriseUserResponse.class);
    }

    /**
     * Update attribute for enterprise user ({@code PATCH /scim/v2/enterprises/{enterprise}/Users/{scim_user_id}}).
     *
     * @param enterprise the enterprise
     * @param scimUserId the scim user id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} or {@code scimUserId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubScimEnterpriseUserResponse updateAttributeForEnterpriseUser(
            final String enterprise, final String scimUserId, final GitHubPatchSchema payload) throws IOException {
        requireFlavor("enterprise-admin/update-attribute-for-enterprise-user", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(scimUserId, PARAM_SCIMUSERID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(
                        patch(GET_PROVISIONING_INFORMATION_FOR_ENTER_2, enterprise, scimUserId)
                                .withHeader(PARAM_ACCEPT, MEDIA_APPLICATION_SCIM_JSON),
                        payload),
                GitHubScimEnterpriseUserResponse.class);
    }

    /**
     * Delete user from enterprise ({@code DELETE /scim/v2/enterprises/{enterprise}/Users/{scim_user_id}}).
     *
     * @param enterprise the enterprise
     * @param scimUserId the scim user id
     * @throws IllegalArgumentException if {@code enterprise} or {@code scimUserId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void deleteUserFromEnterprise(final String enterprise, final String scimUserId) throws IOException {
        requireFlavor("enterprise-admin/delete-user-from-enterprise", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(scimUserId, PARAM_SCIMUSERID);
        caller.send(delete(GET_PROVISIONING_INFORMATION_FOR_ENTER_2, enterprise, scimUserId)
                .withHeader(PARAM_ACCEPT, MEDIA_APPLICATION_SCIM_JSON));
    }
}
