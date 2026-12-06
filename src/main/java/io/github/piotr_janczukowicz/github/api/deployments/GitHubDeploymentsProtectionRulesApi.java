package io.github.piotr_janczukowicz.github.api.deployments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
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

public final class GitHubDeploymentsProtectionRulesApi extends GitHubResourceApi {
    private static final String PARAM_ENVIRONMENTNAME = "environmentName";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate GET_ALL_DEPLOYMENT_PROTECTION_RULES =
            PathTemplate.of("/repos/{owner}/{repo}/environments/{environment_name}/deployment_protection_rules");
    private static final PathTemplate LIST_CUSTOM_DEPLOYMENT_RULE_INTEGRATIONS =
            PathTemplate.of("/repos/{owner}/{repo}/environments/{environment_name}/deployment_protection_rules/apps");
    private static final PathTemplate GET_CUSTOM_DEPLOYMENT_PROTECTION_RULE = PathTemplate.of(
            "/repos/{owner}/{repo}/environments/{environment_name}/deployment_protection_rules/{protection_rule_id}");
    private static final GitHubListSpec<GitHubCustomDeploymentRuleApp> CUSTOM_DEPLOYMENT_RULE_INTEGRATIONS_PAGE_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubCustomDeploymentRuleIntegrationsPage.class,
                    GitHubCustomDeploymentRuleIntegrationsPage::availableCustomDeploymentProtectionRuleIntegrations,
                    GitHubCustomDeploymentRuleIntegrationsPage::totalCount);

    public GitHubDeploymentsProtectionRulesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get all deployment protection rules ({@code GET
     * /repos/{owner}/{repo}/environments/{environment_name}/deployment_protection_rules}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param environmentName the environment name
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code environmentName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubDeploymentProtectionRulesPage> getAllDeploymentProtectionRules(
            final String owner, final String repo, final String environmentName) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(environmentName, PARAM_ENVIRONMENTNAME);
        return caller.find(
                get(GET_ALL_DEPLOYMENT_PROTECTION_RULES, owner, repo, environmentName),
                GitHubDeploymentProtectionRulesPage.class);
    }

    /**
     * Create deployment protection rule ({@code POST
     * /repos/{owner}/{repo}/environments/{environment_name}/deployment_protection_rules}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param environmentName the environment name
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code environmentName} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubDeploymentProtectionRule createDeploymentProtectionRule(
            final String owner,
            final String repo,
            final String environmentName,
            final GitHubCreateDeploymentProtectionRulePayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(environmentName, PARAM_ENVIRONMENTNAME);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(GET_ALL_DEPLOYMENT_PROTECTION_RULES, owner, repo, environmentName), payload),
                GitHubDeploymentProtectionRule.class);
    }

    /**
     * List custom deployment rule integrations ({@code GET
     * /repos/{owner}/{repo}/environments/{environment_name}/deployment_protection_rules/apps}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param environmentName the environment name
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code environmentName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCustomDeploymentRuleApp> listCustomDeploymentRuleIntegrations(
            final String owner, final String repo, final String environmentName) throws IOException {
        return listCustomDeploymentRuleIntegrations(owner, repo, environmentName, GitHubPageRequest.byPage());
    }

    /**
     * List custom deployment rule integrations ({@code GET
     * /repos/{owner}/{repo}/environments/{environment_name}/deployment_protection_rules/apps}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param environmentName the environment name
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code environmentName} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCustomDeploymentRuleApp> listCustomDeploymentRuleIntegrations(
            final String owner, final String repo, final String environmentName, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(environmentName, PARAM_ENVIRONMENTNAME);
        requireNonNull(request, "request");
        return list(
                LIST_CUSTOM_DEPLOYMENT_RULE_INTEGRATIONS,
                Map.of(),
                request,
                CUSTOM_DEPLOYMENT_RULE_INTEGRATIONS_PAGE_SPEC,
                owner,
                repo,
                environmentName);
    }

    /**
     * Get custom deployment protection rule ({@code GET
     * /repos/{owner}/{repo}/environments/{environment_name}/deployment_protection_rules/{protection_rule_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param environmentName the environment name
     * @param protectionRuleId the protection rule id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code environmentName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubDeploymentProtectionRule> getCustomDeploymentProtectionRule(
            final String owner, final String repo, final String environmentName, final long protectionRuleId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(environmentName, PARAM_ENVIRONMENTNAME);
        return caller.find(
                get(GET_CUSTOM_DEPLOYMENT_PROTECTION_RULE, owner, repo, environmentName, protectionRuleId),
                GitHubDeploymentProtectionRule.class);
    }

    /**
     * Disable deployment protection rule ({@code DELETE
     * /repos/{owner}/{repo}/environments/{environment_name}/deployment_protection_rules/{protection_rule_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param environmentName the environment name
     * @param protectionRuleId the protection rule id
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code environmentName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void disableDeploymentProtectionRule(
            final String owner, final String repo, final String environmentName, final long protectionRuleId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(environmentName, PARAM_ENVIRONMENTNAME);
        caller.send(delete(GET_CUSTOM_DEPLOYMENT_PROTECTION_RULE, owner, repo, environmentName, protectionRuleId));
    }
}
