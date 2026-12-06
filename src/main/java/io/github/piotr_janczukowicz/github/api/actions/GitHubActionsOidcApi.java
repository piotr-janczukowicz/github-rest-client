package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;

public final class GitHubActionsOidcApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_PAYLOAD = "payload";
    private static final PathTemplate LIST_OIDC_CUSTOM_PROPERTY_INCLUSIONS_FOR =
            PathTemplate.of("/enterprises/{enterprise}/actions/oidc/customization/properties/repo");
    private static final PathTemplate DELETE_OIDC_CUSTOM_PROPERTY_INCLUSION_FO = PathTemplate.of(
            "/enterprises/{enterprise}/actions/oidc/customization/properties/repo/{custom_property_name}");
    private static final PathTemplate LIST_OIDC_CUSTOM_PROPERTY_INCLUSIONS_F_2 =
            PathTemplate.of("/orgs/{org}/actions/oidc/customization/properties/repo");
    private static final PathTemplate DELETE_OIDC_CUSTOM_PROPERTY_INCLUSION__2 =
            PathTemplate.of("/orgs/{org}/actions/oidc/customization/properties/repo/{custom_property_name}");
    private static final PathTemplate GET_OIDC_CUSTOM_SUB_TEMPLATE_FOR_ORG =
            PathTemplate.of("/orgs/{org}/actions/oidc/customization/sub");
    private static final PathTemplate GET_CUSTOM_OIDC_SUB_CLAIM_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/actions/oidc/customization/sub");
    private static final PathTemplate SET_ACTIONS_OIDC_CUSTOM_ISSUER_POLICY_FO =
            PathTemplate.of("/enterprises/{enterprise}/actions/oidc/customization/issuer");
    private static final JsonType<List<GitHubOidcCustomPropertyInclusion>> OIDC_CUSTOM_PROPERTY_INCLUSION_LIST_TYPE =
            JsonTypes.listOf(GitHubOidcCustomPropertyInclusion.class);

    public GitHubActionsOidcApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List oidc custom property inclusions for enterprise ({@code GET
     * /enterprises/{enterprise}/actions/oidc/customization/properties/repo}).
     *
     * @param enterprise the enterprise
     * @return the items
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public List<GitHubOidcCustomPropertyInclusion> listOidcCustomPropertyInclusionsForEnterprise(
            final String enterprise) throws IOException {
        requireFlavor(
                "oidc/list-oidc-custom-property-inclusions-for-enterprise", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(LIST_OIDC_CUSTOM_PROPERTY_INCLUSIONS_FOR, enterprise), OIDC_CUSTOM_PROPERTY_INCLUSION_LIST_TYPE);
    }

    /**
     * Create oidc custom property inclusion for enterprise ({@code POST
     * /enterprises/{enterprise}/actions/oidc/customization/properties/repo}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubOidcCustomPropertyInclusion createOidcCustomPropertyInclusionForEnterprise(
            final String enterprise, final GitHubOidcCustomPropertyInclusionInput payload) throws IOException {
        requireFlavor(
                "oidc/create-oidc-custom-property-inclusion-for-enterprise", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_OIDC_CUSTOM_PROPERTY_INCLUSIONS_FOR, enterprise), payload),
                GitHubOidcCustomPropertyInclusion.class);
    }

    /**
     * Delete oidc custom property inclusion for enterprise ({@code DELETE
     * /enterprises/{enterprise}/actions/oidc/customization/properties/repo/{custom_property_name}}).
     *
     * @param enterprise the enterprise
     * @param customPropertyName the custom property name
     * @throws IllegalArgumentException if {@code enterprise} or {@code customPropertyName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteOidcCustomPropertyInclusionForEnterprise(final String enterprise, final String customPropertyName)
            throws IOException {
        requireFlavor(
                "oidc/delete-oidc-custom-property-inclusion-for-enterprise", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(customPropertyName, "customPropertyName");
        caller.send(delete(DELETE_OIDC_CUSTOM_PROPERTY_INCLUSION_FO, enterprise, customPropertyName));
    }

    /**
     * List oidc custom property inclusions for org ({@code GET
     * /orgs/{org}/actions/oidc/customization/properties/repo}).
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
    public List<GitHubOidcCustomPropertyInclusion> listOidcCustomPropertyInclusionsForOrg(final String org)
            throws IOException {
        requireFlavor("oidc/list-oidc-custom-property-inclusions-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(
                get(LIST_OIDC_CUSTOM_PROPERTY_INCLUSIONS_F_2, org), OIDC_CUSTOM_PROPERTY_INCLUSION_LIST_TYPE);
    }

    /**
     * Create oidc custom property inclusion for org ({@code POST
     * /orgs/{org}/actions/oidc/customization/properties/repo}).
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
    public GitHubOidcCustomPropertyInclusion createOidcCustomPropertyInclusionForOrg(
            final String org, final GitHubOidcCustomPropertyInclusionInput payload) throws IOException {
        requireFlavor("oidc/create-oidc-custom-property-inclusion-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_OIDC_CUSTOM_PROPERTY_INCLUSIONS_F_2, org), payload),
                GitHubOidcCustomPropertyInclusion.class);
    }

    /**
     * Delete oidc custom property inclusion for org ({@code DELETE
     * /orgs/{org}/actions/oidc/customization/properties/repo/{custom_property_name}}).
     *
     * @param org the org
     * @param customPropertyName the custom property name
     * @throws IllegalArgumentException if {@code org} or {@code customPropertyName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteOidcCustomPropertyInclusionForOrg(final String org, final String customPropertyName)
            throws IOException {
        requireFlavor("oidc/delete-oidc-custom-property-inclusion-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(customPropertyName, "customPropertyName");
        caller.send(delete(DELETE_OIDC_CUSTOM_PROPERTY_INCLUSION__2, org, customPropertyName));
    }

    /**
     * Get oidc custom sub template for org ({@code GET /orgs/{org}/actions/oidc/customization/sub}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubOidcCustomSub getOidcCustomSubTemplateForOrg(final String org) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(GET_OIDC_CUSTOM_SUB_TEMPLATE_FOR_ORG, org), GitHubOidcCustomSub.class);
    }

    /**
     * Update oidc custom sub template for org ({@code PUT /orgs/{org}/actions/oidc/customization/sub}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void updateOidcCustomSubTemplateForOrg(
            final String org, final GitHubUpdateOidcCustomSubTemplateForOrgPayload payload) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_OIDC_CUSTOM_SUB_TEMPLATE_FOR_ORG, org), payload));
    }

    /**
     * Get custom oidc sub claim for repo ({@code GET /repos/{owner}/{repo}/actions/oidc/customization/sub}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubOidcCustomSubRepo getCustomOidcSubClaimForRepo(final String owner, final String repo)
            throws IOException {
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        return caller.fetch(get(GET_CUSTOM_OIDC_SUB_CLAIM_FOR_REPO, owner, repo), GitHubOidcCustomSubRepo.class);
    }

    /**
     * Set custom oidc sub claim for repo ({@code PUT /repos/{owner}/{repo}/actions/oidc/customization/sub}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setCustomOidcSubClaimForRepo(
            final String owner, final String repo, final GitHubSetCustomOidcSubClaimForRepoPayload payload)
            throws IOException {
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_CUSTOM_OIDC_SUB_CLAIM_FOR_REPO, owner, repo), payload));
    }

    /**
     * Set actions oidc custom issuer policy for enterprise ({@code PUT
     * /enterprises/{enterprise}/actions/oidc/customization/issuer}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public void setActionsOidcCustomIssuerPolicyForEnterprise(
            final String enterprise, final GitHubActionsOidcCustomIssuerPolicyForEnterprise payload)
            throws IOException {
        requireFlavor("actions/set-actions-oidc-custom-issuer-policy-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(SET_ACTIONS_OIDC_CUSTOM_ISSUER_POLICY_FO, enterprise), payload));
    }
}
