package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitHubCopilotCodeReviewApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final String PARAM_PAYLOAD = "payload";
    private static final PathTemplate GET_ENTERPRISE_CODE_REVIEW_POLICY =
            PathTemplate.of("/enterprises/{enterprise}/copilot/policies/code-review");
    private static final PathTemplate GET_ORGANIZATION_CODE_REVIEW_RUNNER =
            PathTemplate.of("/orgs/{org}/copilot/code-review/runner");
    private static final PathTemplate GET_ORGANIZATION_CODE_REVIEW_SETTINGS =
            PathTemplate.of("/orgs/{org}/copilot/code-review/settings");
    private static final PathTemplate GET_ORGANIZATION_CODE_REVIEW_POLICY =
            PathTemplate.of("/orgs/{org}/copilot/policies/code-review");
    private static final PathTemplate GET_REPOSITORY_CODE_REVIEW_SETTINGS =
            PathTemplate.of("/repos/{owner}/{repo}/copilot/code-review/settings");

    public GitHubCopilotCodeReviewApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get enterprise code review policy ({@code GET /enterprises/{enterprise}/copilot/policies/code-review}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubEnterpriseCopilotCodeReviewPolicy getEnterpriseCodeReviewPolicy(final String enterprise)
            throws IOException {
        requireFlavor("copilot/get-enterprise-code-review-policy", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(enterprise, "enterprise");
        return caller.fetch(
                get(GET_ENTERPRISE_CODE_REVIEW_POLICY, enterprise), GitHubEnterpriseCopilotCodeReviewPolicy.class);
    }

    /**
     * Set enterprise code review policy ({@code PUT /enterprises/{enterprise}/copilot/policies/code-review}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void setEnterpriseCodeReviewPolicy(
            final String enterprise, final GitHubSetEnterpriseCodeReviewPolicyPayload payload) throws IOException {
        requireFlavor("copilot/set-enterprise-code-review-policy", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(enterprise, "enterprise");
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_ENTERPRISE_CODE_REVIEW_POLICY, enterprise), payload));
    }

    /**
     * Get organization code review runner ({@code GET /orgs/{org}/copilot/code-review/runner}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubOrganizationCopilotCodeReviewRunner getOrganizationCodeReviewRunner(final String org)
            throws IOException {
        requireFlavor("copilot/get-organization-code-review-runner", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(
                get(GET_ORGANIZATION_CODE_REVIEW_RUNNER, org), GitHubOrganizationCopilotCodeReviewRunner.class);
    }

    /**
     * Set organization code review runner ({@code PUT /orgs/{org}/copilot/code-review/runner}).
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
    @SuppressWarnings("PMD.LinguisticNaming")
    public GitHubOrganizationCopilotCodeReviewRunner setOrganizationCodeReviewRunner(
            final String org, final GitHubSetOrganizationCodeReviewRunnerPayload payload) throws IOException {
        requireFlavor("copilot/set-organization-code-review-runner", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_ORGANIZATION_CODE_REVIEW_RUNNER, org), payload),
                GitHubOrganizationCopilotCodeReviewRunner.class);
    }

    /**
     * Get organization code review settings ({@code GET /orgs/{org}/copilot/code-review/settings}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubOrganizationCopilotCodeReviewSettings getOrganizationCodeReviewSettings(final String org)
            throws IOException {
        requireFlavor("copilot/get-organization-code-review-settings", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(
                get(GET_ORGANIZATION_CODE_REVIEW_SETTINGS, org), GitHubOrganizationCopilotCodeReviewSettings.class);
    }

    /**
     * Update organization code review settings ({@code PATCH /orgs/{org}/copilot/code-review/settings}).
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
    public GitHubOrganizationCopilotCodeReviewSettings updateOrganizationCodeReviewSettings(
            final String org, final GitHubUpdateOrganizationCodeReviewSettingsPayload payload) throws IOException {
        requireFlavor("copilot/update-organization-code-review-settings", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_ORGANIZATION_CODE_REVIEW_SETTINGS, org), payload),
                GitHubOrganizationCopilotCodeReviewSettings.class);
    }

    /**
     * Get organization code review policy ({@code GET /orgs/{org}/copilot/policies/code-review}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubOrganizationCopilotCodeReviewPolicy getOrganizationCodeReviewPolicy(final String org)
            throws IOException {
        requireFlavor("copilot/get-organization-code-review-policy", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(
                get(GET_ORGANIZATION_CODE_REVIEW_POLICY, org), GitHubOrganizationCopilotCodeReviewPolicy.class);
    }

    /**
     * Set organization code review policy ({@code PUT /orgs/{org}/copilot/policies/code-review}).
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
    public void setOrganizationCodeReviewPolicy(
            final String org, final GitHubSetOrganizationCodeReviewPolicyPayload payload) throws IOException {
        requireFlavor("copilot/set-organization-code-review-policy", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_ORGANIZATION_CODE_REVIEW_POLICY, org), payload));
    }

    /**
     * Get repository code review settings ({@code GET /repos/{owner}/{repo}/copilot/code-review/settings}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubRepositoryCopilotCodeReviewSettings getRepositoryCodeReviewSettings(
            final String owner, final String repo) throws IOException {
        requireFlavor("copilot/get-repository-code-review-settings", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        return caller.fetch(
                get(GET_REPOSITORY_CODE_REVIEW_SETTINGS, owner, repo), GitHubRepositoryCopilotCodeReviewSettings.class);
    }

    /**
     * Update repository code review settings ({@code PATCH /repos/{owner}/{repo}/copilot/code-review/settings}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubRepositoryCopilotCodeReviewSettings updateRepositoryCodeReviewSettings(
            final String owner, final String repo, final GitHubUpdateRepositoryCodeReviewSettingsPayload payload)
            throws IOException {
        requireFlavor("copilot/update-repository-code-review-settings", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_REPOSITORY_CODE_REVIEW_SETTINGS, owner, repo), payload),
                GitHubRepositoryCopilotCodeReviewSettings.class);
    }
}
