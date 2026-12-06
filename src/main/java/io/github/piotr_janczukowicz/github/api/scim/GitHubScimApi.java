package io.github.piotr_janczukowicz.github.api.scim;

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

public final class GitHubScimApi extends GitHubResourceApi {
    private static final String PARAM_ACCEPT = "Accept";
    private static final String MEDIA_APPLICATION_SCIM_JSON = "application/scim+json";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_SCIMUSERID = "scimUserId";
    private static final PathTemplate LIST_PROVISIONED_IDENTITIES =
            PathTemplate.of("/scim/v2/organizations/{org}/Users");
    private static final PathTemplate GET_PROVISIONING_INFORMATION_FOR_USER =
            PathTemplate.of("/scim/v2/organizations/{org}/Users/{scim_user_id}");
    private static final GitHubListSpec<GitHubScimUser> SCIM_USER_LIST_START_INDEX_SPEC =
            GitHubListSpec.wrappedStartIndex(
                    GitHubScimUserList.class, GitHubScimUserList::resources, GitHubScimUserList::totalResults);

    public GitHubScimApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List provisioned identities ({@code GET /scim/v2/organizations/{org}/Users}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubScimUser> listProvisionedIdentities(final String org) throws IOException {
        return listProvisionedIdentities(
                org, GitHubListProvisionedIdentitiesFilter.empty(), GitHubPageRequest.byStartIndex());
    }

    /**
     * List provisioned identities ({@code GET /scim/v2/organizations/{org}/Users}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubScimUser> listProvisionedIdentities(final String org, final GitHubPageRequest request)
            throws IOException {
        return listProvisionedIdentities(org, GitHubListProvisionedIdentitiesFilter.empty(), request);
    }

    /**
     * List provisioned identities ({@code GET /scim/v2/organizations/{org}/Users}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubScimUser> listProvisionedIdentities(
            final String org, final GitHubListProvisionedIdentitiesFilter filter) throws IOException {
        return listProvisionedIdentities(org, filter, GitHubPageRequest.byStartIndex());
    }

    /**
     * List provisioned identities ({@code GET /scim/v2/organizations/{org}/Users}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubScimUser> listProvisionedIdentities(
            final String org, final GitHubListProvisionedIdentitiesFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("scim/list-provisioned-identities", GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(
                LIST_PROVISIONED_IDENTITIES,
                filter.toQueryParameters(),
                request,
                SCIM_USER_LIST_START_INDEX_SPEC,
                HttpHeaders.of(PARAM_ACCEPT, MEDIA_APPLICATION_SCIM_JSON),
                org);
    }

    /**
     * Provision and invite user ({@code POST /scim/v2/organizations/{org}/Users}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubScimUser provisionAndInviteUser(final String org, final GitHubProvisionAndInviteUserPayload payload)
            throws IOException {
        requireFlavor("scim/provision-and-invite-user", GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(
                        post(LIST_PROVISIONED_IDENTITIES, org).withHeader(PARAM_ACCEPT, MEDIA_APPLICATION_SCIM_JSON),
                        payload),
                GitHubScimUser.class);
    }

    /**
     * Get provisioning information for user ({@code GET /scim/v2/organizations/{org}/Users/{scim_user_id}}).
     *
     * @param org the org
     * @param scimUserId the scim user id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} or {@code scimUserId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<GitHubScimUser> getProvisioningInformationForUser(final String org, final String scimUserId)
            throws IOException {
        requireFlavor("scim/get-provisioning-information-for-user", GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(scimUserId, PARAM_SCIMUSERID);
        return caller.find(
                get(GET_PROVISIONING_INFORMATION_FOR_USER, org, scimUserId)
                        .withHeader(PARAM_ACCEPT, MEDIA_APPLICATION_SCIM_JSON),
                GitHubScimUser.class);
    }

    /**
     * Set information for provisioned user ({@code PUT /scim/v2/organizations/{org}/Users/{scim_user_id}}).
     *
     * @param org the org
     * @param scimUserId the scim user id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} or {@code scimUserId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    @SuppressWarnings("PMD.LinguisticNaming")
    public GitHubScimUser setInformationForProvisionedUser(
            final String org, final String scimUserId, final GitHubSetInformationForProvisionedUserPayload payload)
            throws IOException {
        requireFlavor("scim/set-information-for-provisioned-user", GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(scimUserId, PARAM_SCIMUSERID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(
                        put(GET_PROVISIONING_INFORMATION_FOR_USER, org, scimUserId)
                                .withHeader(PARAM_ACCEPT, MEDIA_APPLICATION_SCIM_JSON),
                        payload),
                GitHubScimUser.class);
    }

    /**
     * Update attribute for user ({@code PATCH /scim/v2/organizations/{org}/Users/{scim_user_id}}).
     *
     * @param org the org
     * @param scimUserId the scim user id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} or {@code scimUserId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubScimUser updateAttributeForUser(
            final String org, final String scimUserId, final GitHubUpdateAttributeForUserPayload payload)
            throws IOException {
        requireFlavor("scim/update-attribute-for-user", GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(scimUserId, PARAM_SCIMUSERID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(
                        patch(GET_PROVISIONING_INFORMATION_FOR_USER, org, scimUserId)
                                .withHeader(PARAM_ACCEPT, MEDIA_APPLICATION_SCIM_JSON),
                        payload),
                GitHubScimUser.class);
    }

    /**
     * Delete user from org ({@code DELETE /scim/v2/organizations/{org}/Users/{scim_user_id}}).
     *
     * @param org the org
     * @param scimUserId the scim user id
     * @throws IllegalArgumentException if {@code org} or {@code scimUserId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public void deleteUserFromOrg(final String org, final String scimUserId) throws IOException {
        requireFlavor("scim/delete-user-from-org", GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(scimUserId, PARAM_SCIMUSERID);
        caller.send(delete(GET_PROVISIONING_INFORMATION_FOR_USER, org, scimUserId)
                .withHeader(PARAM_ACCEPT, MEDIA_APPLICATION_SCIM_JSON));
    }
}
