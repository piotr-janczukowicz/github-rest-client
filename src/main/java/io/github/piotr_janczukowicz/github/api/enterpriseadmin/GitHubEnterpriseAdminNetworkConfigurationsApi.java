package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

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

public final class GitHubEnterpriseAdminNetworkConfigurationsApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_NETWORKCONFIGURATIONID = "networkConfigurationId";
    private static final PathTemplate LIST_NETWORK_CONFIGURATIONS_FOR_ENTERPRI =
            PathTemplate.of("/enterprises/{enterprise}/network-configurations");
    private static final PathTemplate GET_NETWORK_CONFIGURATION_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/network-configurations/{network_configuration_id}");
    private static final PathTemplate GET_NETWORK_SETTINGS_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/network-settings/{network_settings_id}");
    private static final GitHubListSpec<GitHubNetworkConfiguration> ENTERPRISE_NETWORK_CONFIGURATIONS_PAGE_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubEnterpriseNetworkConfigurationsPage.class,
                    GitHubEnterpriseNetworkConfigurationsPage::networkConfigurations,
                    GitHubEnterpriseNetworkConfigurationsPage::totalCount);

    public GitHubEnterpriseAdminNetworkConfigurationsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List network configurations for enterprise ({@code GET /enterprises/{enterprise}/network-configurations}).
     *
     * @param enterprise the enterprise
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubNetworkConfiguration> listNetworkConfigurationsForEnterprise(final String enterprise)
            throws IOException {
        return listNetworkConfigurationsForEnterprise(enterprise, GitHubPageRequest.byPage());
    }

    /**
     * List network configurations for enterprise ({@code GET /enterprises/{enterprise}/network-configurations}).
     *
     * @param enterprise the enterprise
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubNetworkConfiguration> listNetworkConfigurationsForEnterprise(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        requireFlavor("hosted-compute/list-network-configurations-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(request, "request");
        return list(
                LIST_NETWORK_CONFIGURATIONS_FOR_ENTERPRI,
                Map.of(),
                request,
                ENTERPRISE_NETWORK_CONFIGURATIONS_PAGE_SPEC,
                enterprise);
    }

    /**
     * Create network configuration for enterprise ({@code POST /enterprises/{enterprise}/network-configurations}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubNetworkConfiguration createNetworkConfigurationForEnterprise(
            final String enterprise, final GitHubCreateNetworkConfigurationForEnterprisePayload payload)
            throws IOException {
        requireFlavor("hosted-compute/create-network-configuration-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(LIST_NETWORK_CONFIGURATIONS_FOR_ENTERPRI, enterprise), payload),
                GitHubNetworkConfiguration.class);
    }

    /**
     * Get network configuration for enterprise ({@code GET
     * /enterprises/{enterprise}/network-configurations/{network_configuration_id}}).
     *
     * @param enterprise the enterprise
     * @param networkConfigurationId the network configuration id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} or {@code networkConfigurationId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<GitHubNetworkConfiguration> getNetworkConfigurationForEnterprise(
            final String enterprise, final String networkConfigurationId) throws IOException {
        requireFlavor("hosted-compute/get-network-configuration-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(networkConfigurationId, PARAM_NETWORKCONFIGURATIONID);
        return caller.find(
                get(GET_NETWORK_CONFIGURATION_FOR_ENTERPRISE, enterprise, networkConfigurationId),
                GitHubNetworkConfiguration.class);
    }

    /**
     * Update network configuration for enterprise ({@code PATCH
     * /enterprises/{enterprise}/network-configurations/{network_configuration_id}}).
     *
     * @param enterprise the enterprise
     * @param networkConfigurationId the network configuration id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} or {@code networkConfigurationId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubNetworkConfiguration updateNetworkConfigurationForEnterprise(
            final String enterprise,
            final String networkConfigurationId,
            final GitHubUpdateNetworkConfigurationForEnterprisePayload payload)
            throws IOException {
        requireFlavor("hosted-compute/update-network-configuration-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(networkConfigurationId, PARAM_NETWORKCONFIGURATIONID);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(
                        patch(GET_NETWORK_CONFIGURATION_FOR_ENTERPRISE, enterprise, networkConfigurationId), payload),
                GitHubNetworkConfiguration.class);
    }

    /**
     * Delete network configuration from enterprise ({@code DELETE
     * /enterprises/{enterprise}/network-configurations/{network_configuration_id}}).
     *
     * @param enterprise the enterprise
     * @param networkConfigurationId the network configuration id
     * @throws IllegalArgumentException if {@code enterprise} or {@code networkConfigurationId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public void deleteNetworkConfigurationFromEnterprise(final String enterprise, final String networkConfigurationId)
            throws IOException {
        requireFlavor("hosted-compute/delete-network-configuration-from-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(networkConfigurationId, PARAM_NETWORKCONFIGURATIONID);
        caller.send(delete(GET_NETWORK_CONFIGURATION_FOR_ENTERPRISE, enterprise, networkConfigurationId));
    }

    /**
     * Get network settings for enterprise ({@code GET
     * /enterprises/{enterprise}/network-settings/{network_settings_id}}).
     *
     * @param enterprise the enterprise
     * @param networkSettingsId the network settings id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} or {@code networkSettingsId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<GitHubNetworkSettings> getNetworkSettingsForEnterprise(
            final String enterprise, final String networkSettingsId) throws IOException {
        requireFlavor("hosted-compute/get-network-settings-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(networkSettingsId, "networkSettingsId");
        return caller.find(
                get(GET_NETWORK_SETTINGS_FOR_ENTERPRISE, enterprise, networkSettingsId), GitHubNetworkSettings.class);
    }
}
