package io.github.piotr_janczukowicz.github.api.codesecurity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.pagination.GitHubListSpec;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKindValidators;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class GitHubCodeSecurityApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate GET_CONFIGURATIONS_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/code-security/configurations");
    private static final PathTemplate GET_DEFAULT_CONFIGURATIONS_FOR_ENTERPRIS =
            PathTemplate.of("/enterprises/{enterprise}/code-security/configurations/defaults");
    private static final PathTemplate GET_SINGLE_CONFIGURATION_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/code-security/configurations/{configuration_id}");
    private static final PathTemplate ATTACH_ENTERPRISE_CONFIGURATION =
            PathTemplate.of("/enterprises/{enterprise}/code-security/configurations/{configuration_id}/attach");
    private static final PathTemplate SET_CONFIGURATION_AS_DEFAULT_FOR_ENTERPR =
            PathTemplate.of("/enterprises/{enterprise}/code-security/configurations/{configuration_id}/defaults");
    private static final PathTemplate GET_REPOSITORIES_FOR_ENTERPRISE_CONFIGUR =
            PathTemplate.of("/enterprises/{enterprise}/code-security/configurations/{configuration_id}/repositories");
    private static final PathTemplate GET_CONFIGURATIONS_FOR_ORG =
            PathTemplate.of("/orgs/{org}/code-security/configurations");
    private static final PathTemplate GET_DEFAULT_CONFIGURATIONS =
            PathTemplate.of("/orgs/{org}/code-security/configurations/defaults");
    private static final PathTemplate DETACH_CONFIGURATION =
            PathTemplate.of("/orgs/{org}/code-security/configurations/detach");
    private static final PathTemplate GET_CONFIGURATION =
            PathTemplate.of("/orgs/{org}/code-security/configurations/{configuration_id}");
    private static final PathTemplate ATTACH_CONFIGURATION =
            PathTemplate.of("/orgs/{org}/code-security/configurations/{configuration_id}/attach");
    private static final PathTemplate SET_CONFIGURATION_AS_DEFAULT =
            PathTemplate.of("/orgs/{org}/code-security/configurations/{configuration_id}/defaults");
    private static final PathTemplate GET_REPOSITORIES_FOR_CONFIGURATION =
            PathTemplate.of("/orgs/{org}/code-security/configurations/{configuration_id}/repositories");
    private static final PathTemplate GET_CONFIGURATION_FOR_REPOSITORY =
            PathTemplate.of("/repos/{owner}/{repo}/code-security-configuration");
    private static final JsonType<List<GitHubCodeSecurityConfiguration>> CODE_SECURITY_CONFIGURATION_LIST_TYPE =
            JsonTypes.listOf(GitHubCodeSecurityConfiguration.class);
    private static final JsonType<List<GitHubCodeSecurityDefaultConfiguration>>
            CODE_SECURITY_DEFAULT_CONFIGURATION_LIST_TYPE =
                    JsonTypes.listOf(GitHubCodeSecurityDefaultConfiguration.class);
    private static final JsonType<List<GitHubCodeSecurityConfigurationRepositories>>
            CODE_SECURITY_CONFIGURATION_REPOSITORIES_LIST_TYPE =
                    JsonTypes.listOf(GitHubCodeSecurityConfigurationRepositories.class);
    private static final GitHubListSpec<GitHubCodeSecurityConfiguration> CODE_SECURITY_CONFIGURATION_CURSOR_SPEC =
            GitHubListSpec.array(GitHubPageRequestKindValidators.CURSOR, CODE_SECURITY_CONFIGURATION_LIST_TYPE);
    private static final GitHubListSpec<GitHubCodeSecurityConfigurationRepositories>
            CODE_SECURITY_CONFIGURATION_REPOSITORIES_CURSOR_SPEC = GitHubListSpec.array(
                    GitHubPageRequestKindValidators.CURSOR, CODE_SECURITY_CONFIGURATION_REPOSITORIES_LIST_TYPE);

    public GitHubCodeSecurityApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get configurations for enterprise ({@code GET /enterprises/{enterprise}/code-security/configurations}).
     *
     * @param enterprise the enterprise
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCodeSecurityConfiguration> getConfigurationsForEnterprise(final String enterprise)
            throws IOException {
        return getConfigurationsForEnterprise(enterprise, GitHubPageRequest.byCursor());
    }

    /**
     * Get configurations for enterprise ({@code GET /enterprises/{enterprise}/code-security/configurations}).
     *
     * @param enterprise the enterprise
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCodeSecurityConfiguration> getConfigurationsForEnterprise(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                GET_CONFIGURATIONS_FOR_ENTERPRISE,
                Map.of(),
                request,
                CODE_SECURITY_CONFIGURATION_CURSOR_SPEC,
                enterprise);
    }

    /**
     * Create configuration for enterprise ({@code POST /enterprises/{enterprise}/code-security/configurations}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubCodeSecurityConfiguration createConfigurationForEnterprise(
            final String enterprise, final GitHubCreateConfigurationForEnterprisePayload payload) throws IOException {
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(GET_CONFIGURATIONS_FOR_ENTERPRISE, enterprise), payload),
                GitHubCodeSecurityConfiguration.class);
    }

    /**
     * Get default configurations for enterprise ({@code GET
     * /enterprises/{enterprise}/code-security/configurations/defaults}).
     *
     * @param enterprise the enterprise
     * @return the items
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubCodeSecurityDefaultConfiguration> getDefaultConfigurationsForEnterprise(final String enterprise)
            throws IOException {
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(GET_DEFAULT_CONFIGURATIONS_FOR_ENTERPRIS, enterprise),
                CODE_SECURITY_DEFAULT_CONFIGURATION_LIST_TYPE);
    }

    /**
     * Get single configuration for enterprise ({@code GET
     * /enterprises/{enterprise}/code-security/configurations/{configuration_id}}).
     *
     * @param enterprise the enterprise
     * @param configurationId the configuration_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubCodeSecurityConfiguration> getSingleConfigurationForEnterprise(
            final String enterprise, final long configurationId) throws IOException {
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.find(
                get(GET_SINGLE_CONFIGURATION_FOR_ENTERPRISE, enterprise, configurationId),
                GitHubCodeSecurityConfiguration.class);
    }

    /**
     * Update enterprise configuration ({@code PATCH
     * /enterprises/{enterprise}/code-security/configurations/{configuration_id}}).
     *
     * @param enterprise the enterprise
     * @param configurationId the configuration_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubCodeSecurityConfiguration updateEnterpriseConfiguration(
            final String enterprise,
            final long configurationId,
            final GitHubUpdateEnterpriseConfigurationPayload payload)
            throws IOException {
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_SINGLE_CONFIGURATION_FOR_ENTERPRISE, enterprise, configurationId), payload),
                GitHubCodeSecurityConfiguration.class);
    }

    /**
     * Delete configuration for enterprise ({@code DELETE
     * /enterprises/{enterprise}/code-security/configurations/{configuration_id}}).
     *
     * @param enterprise the enterprise
     * @param configurationId the configuration_id
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteConfigurationForEnterprise(final String enterprise, final long configurationId)
            throws IOException {
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        caller.send(delete(GET_SINGLE_CONFIGURATION_FOR_ENTERPRISE, enterprise, configurationId));
    }

    /**
     * Attach enterprise configuration ({@code POST
     * /enterprises/{enterprise}/code-security/configurations/{configuration_id}/attach}).
     *
     * @param enterprise the enterprise
     * @param configurationId the configuration_id
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void attachEnterpriseConfiguration(
            final String enterprise,
            final long configurationId,
            final GitHubAttachEnterpriseConfigurationPayload payload)
            throws IOException {
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(post(ATTACH_ENTERPRISE_CONFIGURATION, enterprise, configurationId), payload));
    }

    /**
     * Set configuration as default for enterprise ({@code PUT
     * /enterprises/{enterprise}/code-security/configurations/{configuration_id}/defaults}).
     *
     * @param enterprise the enterprise
     * @param configurationId the configuration_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @SuppressWarnings("PMD.LinguisticNaming")
    public GitHubSetConfigurationAsDefaultForEnterpriseResponse setConfigurationAsDefaultForEnterprise(
            final String enterprise,
            final long configurationId,
            final GitHubSetConfigurationAsDefaultForEnterprisePayload payload)
            throws IOException {
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(SET_CONFIGURATION_AS_DEFAULT_FOR_ENTERPR, enterprise, configurationId), payload),
                GitHubSetConfigurationAsDefaultForEnterpriseResponse.class);
    }

    /**
     * Get repositories for enterprise configuration ({@code GET
     * /enterprises/{enterprise}/code-security/configurations/{configuration_id}/repositories}).
     *
     * @param enterprise the enterprise
     * @param configurationId the configuration_id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCodeSecurityConfigurationRepositories> getRepositoriesForEnterpriseConfiguration(
            final String enterprise, final long configurationId) throws IOException {
        return getRepositoriesForEnterpriseConfiguration(
                enterprise,
                configurationId,
                GitHubGetRepositoriesForEnterpriseConfigurationFilter.empty(),
                GitHubPageRequest.byCursor());
    }

    /**
     * Get repositories for enterprise configuration ({@code GET
     * /enterprises/{enterprise}/code-security/configurations/{configuration_id}/repositories}).
     *
     * @param enterprise the enterprise
     * @param configurationId the configuration_id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCodeSecurityConfigurationRepositories> getRepositoriesForEnterpriseConfiguration(
            final String enterprise, final long configurationId, final GitHubPageRequest request) throws IOException {
        return getRepositoriesForEnterpriseConfiguration(
                enterprise, configurationId, GitHubGetRepositoriesForEnterpriseConfigurationFilter.empty(), request);
    }

    /**
     * Get repositories for enterprise configuration ({@code GET
     * /enterprises/{enterprise}/code-security/configurations/{configuration_id}/repositories}).
     *
     * @param enterprise the enterprise
     * @param configurationId the configuration_id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCodeSecurityConfigurationRepositories> getRepositoriesForEnterpriseConfiguration(
            final String enterprise,
            final long configurationId,
            final GitHubGetRepositoriesForEnterpriseConfigurationFilter filter)
            throws IOException {
        return getRepositoriesForEnterpriseConfiguration(
                enterprise, configurationId, filter, GitHubPageRequest.byCursor());
    }

    /**
     * Get repositories for enterprise configuration ({@code GET
     * /enterprises/{enterprise}/code-security/configurations/{configuration_id}/repositories}).
     *
     * @param enterprise the enterprise
     * @param configurationId the configuration_id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCodeSecurityConfigurationRepositories> getRepositoriesForEnterpriseConfiguration(
            final String enterprise,
            final long configurationId,
            final GitHubGetRepositoriesForEnterpriseConfigurationFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                GET_REPOSITORIES_FOR_ENTERPRISE_CONFIGUR,
                filter.toQueryParameters(),
                request,
                CODE_SECURITY_CONFIGURATION_REPOSITORIES_CURSOR_SPEC,
                enterprise,
                configurationId);
    }

    /**
     * Get configurations for org ({@code GET /orgs/{org}/code-security/configurations}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCodeSecurityConfiguration> getConfigurationsForOrg(final String org) throws IOException {
        return getConfigurationsForOrg(org, GitHubGetConfigurationsForOrgFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * Get configurations for org ({@code GET /orgs/{org}/code-security/configurations}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCodeSecurityConfiguration> getConfigurationsForOrg(
            final String org, final GitHubPageRequest request) throws IOException {
        return getConfigurationsForOrg(org, GitHubGetConfigurationsForOrgFilter.empty(), request);
    }

    /**
     * Get configurations for org ({@code GET /orgs/{org}/code-security/configurations}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCodeSecurityConfiguration> getConfigurationsForOrg(
            final String org, final GitHubGetConfigurationsForOrgFilter filter) throws IOException {
        return getConfigurationsForOrg(org, filter, GitHubPageRequest.byCursor());
    }

    /**
     * Get configurations for org ({@code GET /orgs/{org}/code-security/configurations}).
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
    public GitHubPage<GitHubCodeSecurityConfiguration> getConfigurationsForOrg(
            final String org, final GitHubGetConfigurationsForOrgFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                GET_CONFIGURATIONS_FOR_ORG,
                filter.toQueryParameters(),
                request,
                CODE_SECURITY_CONFIGURATION_CURSOR_SPEC,
                org);
    }

    /**
     * Create configuration ({@code POST /orgs/{org}/code-security/configurations}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubCodeSecurityConfiguration createConfiguration(
            final String org, final GitHubCreateConfigurationPayload payload) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(GET_CONFIGURATIONS_FOR_ORG, org), payload), GitHubCodeSecurityConfiguration.class);
    }

    /**
     * Get default configurations ({@code GET /orgs/{org}/code-security/configurations/defaults}).
     *
     * @param org the org
     * @return the items
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubCodeSecurityDefaultConfiguration> getDefaultConfigurations(final String org) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(GET_DEFAULT_CONFIGURATIONS, org), CODE_SECURITY_DEFAULT_CONFIGURATION_LIST_TYPE);
    }

    /**
     * Detach configuration ({@code DELETE /orgs/{org}/code-security/configurations/detach}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void detachConfiguration(final String org, final GitHubDetachConfigurationPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(delete(DETACH_CONFIGURATION, org), payload));
    }

    /**
     * Get configuration ({@code GET /orgs/{org}/code-security/configurations/{configuration_id}}).
     *
     * @param org the org
     * @param configurationId the configuration_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubCodeSecurityConfiguration> getConfiguration(final String org, final long configurationId)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.find(get(GET_CONFIGURATION, org, configurationId), GitHubCodeSecurityConfiguration.class);
    }

    /**
     * Update configuration ({@code PATCH /orgs/{org}/code-security/configurations/{configuration_id}}).
     *
     * @param org the org
     * @param configurationId the configuration_id
     * @param payload the request body
     * @return the resource, or empty when GitHub answers with no body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubCodeSecurityConfiguration> updateConfiguration(
            final String org, final long configurationId, final GitHubUpdateConfigurationPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetchOptional(
                caller.json(patch(GET_CONFIGURATION, org, configurationId), payload),
                GitHubCodeSecurityConfiguration.class);
    }

    /**
     * Delete configuration ({@code DELETE /orgs/{org}/code-security/configurations/{configuration_id}}).
     *
     * @param org the org
     * @param configurationId the configuration_id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteConfiguration(final String org, final long configurationId) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(GET_CONFIGURATION, org, configurationId));
    }

    /**
     * Attach configuration ({@code POST /orgs/{org}/code-security/configurations/{configuration_id}/attach}).
     *
     * @param org the org
     * @param configurationId the configuration_id
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void attachConfiguration(
            final String org, final long configurationId, final GitHubAttachConfigurationPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(post(ATTACH_CONFIGURATION, org, configurationId), payload));
    }

    /**
     * Set configuration as default ({@code PUT /orgs/{org}/code-security/configurations/{configuration_id}/defaults}).
     *
     * @param org the org
     * @param configurationId the configuration_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @SuppressWarnings("PMD.LinguisticNaming")
    public GitHubSetConfigurationAsDefaultResponse setConfigurationAsDefault(
            final String org, final long configurationId, final GitHubSetConfigurationAsDefaultPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(SET_CONFIGURATION_AS_DEFAULT, org, configurationId), payload),
                GitHubSetConfigurationAsDefaultResponse.class);
    }

    /**
     * Get repositories for configuration ({@code GET
     * /orgs/{org}/code-security/configurations/{configuration_id}/repositories}).
     *
     * @param org the org
     * @param configurationId the configuration_id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCodeSecurityConfigurationRepositories> getRepositoriesForConfiguration(
            final String org, final long configurationId) throws IOException {
        return getRepositoriesForConfiguration(
                org,
                configurationId,
                GitHubGetRepositoriesForConfigurationFilter.empty(),
                GitHubPageRequest.byCursor());
    }

    /**
     * Get repositories for configuration ({@code GET
     * /orgs/{org}/code-security/configurations/{configuration_id}/repositories}).
     *
     * @param org the org
     * @param configurationId the configuration_id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCodeSecurityConfigurationRepositories> getRepositoriesForConfiguration(
            final String org, final long configurationId, final GitHubPageRequest request) throws IOException {
        return getRepositoriesForConfiguration(
                org, configurationId, GitHubGetRepositoriesForConfigurationFilter.empty(), request);
    }

    /**
     * Get repositories for configuration ({@code GET
     * /orgs/{org}/code-security/configurations/{configuration_id}/repositories}).
     *
     * @param org the org
     * @param configurationId the configuration_id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCodeSecurityConfigurationRepositories> getRepositoriesForConfiguration(
            final String org, final long configurationId, final GitHubGetRepositoriesForConfigurationFilter filter)
            throws IOException {
        return getRepositoriesForConfiguration(org, configurationId, filter, GitHubPageRequest.byCursor());
    }

    /**
     * Get repositories for configuration ({@code GET
     * /orgs/{org}/code-security/configurations/{configuration_id}/repositories}).
     *
     * @param org the org
     * @param configurationId the configuration_id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCodeSecurityConfigurationRepositories> getRepositoriesForConfiguration(
            final String org,
            final long configurationId,
            final GitHubGetRepositoriesForConfigurationFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                GET_REPOSITORIES_FOR_CONFIGURATION,
                filter.toQueryParameters(),
                request,
                CODE_SECURITY_CONFIGURATION_REPOSITORIES_CURSOR_SPEC,
                org,
                configurationId);
    }

    /**
     * Get configuration for repository ({@code GET /repos/{owner}/{repo}/code-security-configuration}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource, or empty when GitHub answers with no body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubCodeSecurityConfigurationForRepository> getConfigurationForRepository(
            final String owner, final String repo) throws IOException {
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        return caller.fetchOptional(
                get(GET_CONFIGURATION_FOR_REPOSITORY, owner, repo), GitHubCodeSecurityConfigurationForRepository.class);
    }
}
