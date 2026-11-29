package io.github.piotr_janczukowicz.github.api.privateregistries;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.pagination.GitHubListSpec;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKindValidators;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;

public final class GitHubPrivateRegistriesApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final String PARAM_SECRETNAME = "secretName";
    private static final PathTemplate LIST_ORG_PRIVATE_REGISTRIES = PathTemplate.of("/orgs/{org}/private-registries");
    private static final PathTemplate GET_ORG_PUBLIC_KEY = PathTemplate.of("/orgs/{org}/private-registries/public-key");
    private static final PathTemplate GET_ORG_PRIVATE_REGISTRY =
            PathTemplate.of("/orgs/{org}/private-registries/{secret_name}");
    private static final GitHubListSpec<GitHubOrgPrivateRegistryConfiguration>
            ORG_PRIVATE_REGISTRY_CONFIGURATIONS_PAGE_SPEC = GitHubListSpec.wrapped(
                    GitHubPageRequestKindValidators.PAGE,
                    GitHubOrgPrivateRegistryConfigurationsPage.class,
                    GitHubOrgPrivateRegistryConfigurationsPage::configurations,
                    GitHubOrgPrivateRegistryConfigurationsPage::totalCount);

    public GitHubPrivateRegistriesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List org private registries ({@code GET /orgs/{org}/private-registries}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrgPrivateRegistryConfiguration> listOrgPrivateRegistries(final String org)
            throws IOException {
        return listOrgPrivateRegistries(org, GitHubPageRequest.byPage());
    }

    /**
     * List org private registries ({@code GET /orgs/{org}/private-registries}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrgPrivateRegistryConfiguration> listOrgPrivateRegistries(
            final String org, final GitHubPageRequest request) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, "request");
        return pageList(
                LIST_ORG_PRIVATE_REGISTRIES, Map.of(), request, ORG_PRIVATE_REGISTRY_CONFIGURATIONS_PAGE_SPEC, org);
    }

    /**
     * Create org private registry ({@code POST /orgs/{org}/private-registries}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubOrgPrivateRegistryConfigurationWithSelectedRepositories createOrgPrivateRegistry(
            final String org, final GitHubCreateOrgPrivateRegistryPayload payload) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(LIST_ORG_PRIVATE_REGISTRIES, org), payload),
                GitHubOrgPrivateRegistryConfigurationWithSelectedRepositories.class);
    }

    /**
     * Get org public key ({@code GET /orgs/{org}/private-registries/public-key}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPrivateRegistriesPublicKey getOrgPublicKey(final String org) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(GET_ORG_PUBLIC_KEY, org), GitHubPrivateRegistriesPublicKey.class);
    }

    /**
     * Get org private registry ({@code GET /orgs/{org}/private-registries/{secret_name}}).
     *
     * @param org the org
     * @param secretName the secret_name
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} or {@code secretName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubOrgPrivateRegistryConfiguration> getOrgPrivateRegistry(
            final String org, final String secretName) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        return caller.find(get(GET_ORG_PRIVATE_REGISTRY, org, secretName), GitHubOrgPrivateRegistryConfiguration.class);
    }

    /**
     * Update org private registry ({@code PATCH /orgs/{org}/private-registries/{secret_name}}).
     *
     * @param org the org
     * @param secretName the secret_name
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} or {@code secretName} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void updateOrgPrivateRegistry(
            final String org, final String secretName, final GitHubUpdateOrgPrivateRegistryPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        requireNonNull(payload, "payload");
        caller.send(caller.json(patch(GET_ORG_PRIVATE_REGISTRY, org, secretName), payload));
    }

    /**
     * Delete org private registry ({@code DELETE /orgs/{org}/private-registries/{secret_name}}).
     *
     * @param org the org
     * @param secretName the secret_name
     * @throws IllegalArgumentException if {@code org} or {@code secretName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteOrgPrivateRegistry(final String org, final String secretName) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        caller.send(delete(GET_ORG_PRIVATE_REGISTRY, org, secretName));
    }
}
