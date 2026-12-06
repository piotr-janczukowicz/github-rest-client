package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubNetworkConfiguration;
import io.github.piotr_janczukowicz.github.api.common.GitHubNetworkSettings;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKind;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public final class GitHubOrganizationsNetworkConfigurationsApi extends GitHubResourceApi {
    private static final String PARAM_NETWORKCONFIGURATIONID = "networkConfigurationId";
    private static final String PARAM_ORG = "org";
    private static final PathTemplate LIST_NETWORK_CONFIGURATIONS_FOR_ORG =
            PathTemplate.of("/orgs/{org}/settings/network-configurations");
    private static final PathTemplate GET_NETWORK_CONFIGURATION_FOR_ORG =
            PathTemplate.of("/orgs/{org}/settings/network-configurations/{network_configuration_id}");
    private static final PathTemplate GET_NETWORK_SETTINGS_FOR_ORG =
            PathTemplate.of("/orgs/{org}/settings/network-settings/{network_settings_id}");
    private static final GitHubListSpec<GitHubNetworkConfiguration> NETWORK_CONFIGURATIONS_PAGE_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubNetworkConfigurationsPage.class,
                    GitHubNetworkConfigurationsPage::networkConfigurations,
                    GitHubNetworkConfigurationsPage::totalCount);

    public GitHubOrganizationsNetworkConfigurationsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List network configurations for org ({@code GET /orgs/{org}/settings/network-configurations}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubNetworkConfiguration> listNetworkConfigurationsForOrg(final String org) throws IOException {
        return listNetworkConfigurationsForOrg(org, GitHubPageRequest.byPage());
    }

    /**
     * List network configurations for org ({@code GET /orgs/{org}/settings/network-configurations}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubNetworkConfiguration> listNetworkConfigurationsForOrg(
            final String org, final GitHubPageRequest request) throws IOException {
        requireFlavor("hosted-compute/list-network-configurations-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, "request");
        return list(LIST_NETWORK_CONFIGURATIONS_FOR_ORG, Map.of(), request, NETWORK_CONFIGURATIONS_PAGE_SPEC, org);
    }

    /**
     * Create network configuration for org ({@code POST /orgs/{org}/settings/network-configurations}).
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
    public GitHubNetworkConfiguration createNetworkConfigurationForOrg(
            final String org, final GitHubCreateNetworkConfigurationPayload payload) throws IOException {
        requireFlavor("hosted-compute/create-network-configuration-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(LIST_NETWORK_CONFIGURATIONS_FOR_ORG, org), payload), GitHubNetworkConfiguration.class);
    }

    /**
     * Get network configuration for org ({@code GET
     * /orgs/{org}/settings/network-configurations/{network_configuration_id}}).
     *
     * @param org the org
     * @param networkConfigurationId the network configuration id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} or {@code networkConfigurationId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubNetworkConfiguration> getNetworkConfigurationForOrg(
            final String org, final String networkConfigurationId) throws IOException {
        requireFlavor("hosted-compute/get-network-configuration-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(networkConfigurationId, PARAM_NETWORKCONFIGURATIONID);
        return caller.find(
                get(GET_NETWORK_CONFIGURATION_FOR_ORG, org, networkConfigurationId), GitHubNetworkConfiguration.class);
    }

    /**
     * Update network configuration for org ({@code PATCH
     * /orgs/{org}/settings/network-configurations/{network_configuration_id}}).
     *
     * @param org the org
     * @param networkConfigurationId the network configuration id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} or {@code networkConfigurationId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubNetworkConfiguration updateNetworkConfigurationForOrg(
            final String org,
            final String networkConfigurationId,
            final GitHubUpdateNetworkConfigurationPayload payload)
            throws IOException {
        requireFlavor("hosted-compute/update-network-configuration-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(networkConfigurationId, PARAM_NETWORKCONFIGURATIONID);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(GET_NETWORK_CONFIGURATION_FOR_ORG, org, networkConfigurationId), payload),
                GitHubNetworkConfiguration.class);
    }

    /**
     * Delete network configuration from org ({@code DELETE
     * /orgs/{org}/settings/network-configurations/{network_configuration_id}}).
     *
     * @param org the org
     * @param networkConfigurationId the network configuration id
     * @throws IllegalArgumentException if {@code org} or {@code networkConfigurationId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteNetworkConfigurationFromOrg(final String org, final String networkConfigurationId)
            throws IOException {
        requireFlavor("hosted-compute/delete-network-configuration-from-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(networkConfigurationId, PARAM_NETWORKCONFIGURATIONID);
        caller.send(delete(GET_NETWORK_CONFIGURATION_FOR_ORG, org, networkConfigurationId));
    }

    /**
     * Get network settings for org ({@code GET /orgs/{org}/settings/network-settings/{network_settings_id}}).
     *
     * @param org the org
     * @param networkSettingsId the network settings id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} or {@code networkSettingsId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubNetworkSettings> getNetworkSettingsForOrg(final String org, final String networkSettingsId)
            throws IOException {
        requireFlavor("hosted-compute/get-network-settings-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(networkSettingsId, "networkSettingsId");
        return caller.find(get(GET_NETWORK_SETTINGS_FOR_ORG, org, networkSettingsId), GitHubNetworkSettings.class);
    }
}
