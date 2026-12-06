package io.github.piotr_janczukowicz.github.api.actions;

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
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKind;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public final class GitHubActionsHostedRunnersApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_VERSION = "version";
    private static final PathTemplate LIST_HOSTED_RUNNERS_FOR_ORG =
            PathTemplate.of("/orgs/{org}/actions/hosted-runners");
    private static final PathTemplate LIST_CUSTOM_IMAGES_FOR_ORG =
            PathTemplate.of("/orgs/{org}/actions/hosted-runners/images/custom");
    private static final PathTemplate GET_CUSTOM_IMAGE_FOR_ORG =
            PathTemplate.of("/orgs/{org}/actions/hosted-runners/images/custom/{image_definition_id}");
    private static final PathTemplate LIST_CUSTOM_IMAGE_VERSIONS_FOR_ORG =
            PathTemplate.of("/orgs/{org}/actions/hosted-runners/images/custom/{image_definition_id}/versions");
    private static final PathTemplate GET_CUSTOM_IMAGE_VERSION_FOR_ORG = PathTemplate.of(
            "/orgs/{org}/actions/hosted-runners/images/custom/{image_definition_id}/versions/{version}");
    private static final PathTemplate GET_HOSTED_RUNNERS_GITHUB_OWNED_IMAGES_F =
            PathTemplate.of("/orgs/{org}/actions/hosted-runners/images/github-owned");
    private static final PathTemplate GET_HOSTED_RUNNERS_PARTNER_IMAGES_FOR_OR =
            PathTemplate.of("/orgs/{org}/actions/hosted-runners/images/partner");
    private static final PathTemplate GET_HOSTED_RUNNERS_LIMITS_FOR_ORG =
            PathTemplate.of("/orgs/{org}/actions/hosted-runners/limits");
    private static final PathTemplate GET_HOSTED_RUNNERS_MACHINE_SPECS_FOR_ORG =
            PathTemplate.of("/orgs/{org}/actions/hosted-runners/machine-sizes");
    private static final PathTemplate GET_HOSTED_RUNNERS_PLATFORMS_FOR_ORG =
            PathTemplate.of("/orgs/{org}/actions/hosted-runners/platforms");
    private static final PathTemplate GET_HOSTED_RUNNER_FOR_ORG =
            PathTemplate.of("/orgs/{org}/actions/hosted-runners/{hosted_runner_id}");
    private static final PathTemplate LIST_HOSTED_RUNNERS_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/actions/hosted-runners");
    private static final PathTemplate LIST_CUSTOM_IMAGES_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/actions/hosted-runners/images/custom");
    private static final PathTemplate GET_CUSTOM_IMAGE_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/actions/hosted-runners/images/custom/{image_definition_id}");
    private static final PathTemplate LIST_CUSTOM_IMAGE_VERSIONS_FOR_ENTERPRIS = PathTemplate.of(
            "/enterprises/{enterprise}/actions/hosted-runners/images/custom/{image_definition_id}/versions");
    private static final PathTemplate GET_CUSTOM_IMAGE_VERSION_FOR_ENTERPRISE = PathTemplate.of(
            "/enterprises/{enterprise}/actions/hosted-runners/images/custom/{image_definition_id}/versions/{version}");
    private static final PathTemplate GET_HOSTED_RUNNERS_GITHUB_OWNED_IMAGES_2 =
            PathTemplate.of("/enterprises/{enterprise}/actions/hosted-runners/images/github-owned");
    private static final PathTemplate GET_HOSTED_RUNNERS_PARTNER_IMAGES_FOR_EN =
            PathTemplate.of("/enterprises/{enterprise}/actions/hosted-runners/images/partner");
    private static final PathTemplate GET_HOSTED_RUNNERS_LIMITS_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/actions/hosted-runners/limits");
    private static final PathTemplate GET_HOSTED_RUNNERS_MACHINE_SPECS_FOR_ENT =
            PathTemplate.of("/enterprises/{enterprise}/actions/hosted-runners/machine-sizes");
    private static final PathTemplate GET_HOSTED_RUNNERS_PLATFORMS_FOR_ENTERPR =
            PathTemplate.of("/enterprises/{enterprise}/actions/hosted-runners/platforms");
    private static final PathTemplate GET_HOSTED_RUNNER_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/actions/hosted-runners/{hosted_runner_id}");
    private static final GitHubListSpec<GitHubActionsHostedRunner> ACTIONS_HOSTED_RUNNERS_SPEC = GitHubListSpec.wrapped(
            Set.of(GitHubPageRequestKind.PAGE),
            GitHubActionsHostedRunners.class,
            GitHubActionsHostedRunners::runners,
            GitHubActionsHostedRunners::totalCount);
    private static final GitHubListSpec<GitHubActionsHostedRunner> ACTIONS_HOSTED_RUNNERS_FOR_ENTERPRISE_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubActionsHostedRunnersForEnterprise.class,
                    GitHubActionsHostedRunnersForEnterprise::runners,
                    GitHubActionsHostedRunnersForEnterprise::totalCount);

    public GitHubActionsHostedRunnersApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List hosted runners for org ({@code GET /orgs/{org}/actions/hosted-runners}).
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
    public GitHubPage<GitHubActionsHostedRunner> listHostedRunnersForOrg(final String org) throws IOException {
        return listHostedRunnersForOrg(org, GitHubPageRequest.byPage());
    }

    /**
     * List hosted runners for org ({@code GET /orgs/{org}/actions/hosted-runners}).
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
    public GitHubPage<GitHubActionsHostedRunner> listHostedRunnersForOrg(
            final String org, final GitHubPageRequest request) throws IOException {
        requireFlavor("actions/list-hosted-runners-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, "request");
        return list(LIST_HOSTED_RUNNERS_FOR_ORG, Map.of(), request, ACTIONS_HOSTED_RUNNERS_SPEC, org);
    }

    /**
     * Create hosted runner for org ({@code POST /orgs/{org}/actions/hosted-runners}).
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
    public GitHubActionsHostedRunner createHostedRunnerForOrg(
            final String org, final GitHubCreateHostedRunnerForOrgPayload payload) throws IOException {
        requireFlavor("actions/create-hosted-runner-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_HOSTED_RUNNERS_FOR_ORG, org), payload), GitHubActionsHostedRunner.class);
    }

    /**
     * List custom images for org ({@code GET /orgs/{org}/actions/hosted-runners/images/custom}).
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
    public GitHubActionsCustomImages listCustomImagesForOrg(final String org) throws IOException {
        requireFlavor("actions/list-custom-images-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(LIST_CUSTOM_IMAGES_FOR_ORG, org), GitHubActionsCustomImages.class);
    }

    /**
     * Get custom image for org ({@code GET /orgs/{org}/actions/hosted-runners/images/custom/{image_definition_id}}).
     *
     * @param org the org
     * @param imageDefinitionId the image definition id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubActionsHostedRunnerCustomImage> getCustomImageForOrg(
            final String org, final long imageDefinitionId) throws IOException {
        requireFlavor("actions/get-custom-image-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.find(
                get(GET_CUSTOM_IMAGE_FOR_ORG, org, imageDefinitionId), GitHubActionsHostedRunnerCustomImage.class);
    }

    /**
     * Delete custom image from org ({@code DELETE
     * /orgs/{org}/actions/hosted-runners/images/custom/{image_definition_id}}).
     *
     * @param org the org
     * @param imageDefinitionId the image definition id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteCustomImageFromOrg(final String org, final long imageDefinitionId) throws IOException {
        requireFlavor("actions/delete-custom-image-from-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(GET_CUSTOM_IMAGE_FOR_ORG, org, imageDefinitionId));
    }

    /**
     * List custom image versions for org ({@code GET
     * /orgs/{org}/actions/hosted-runners/images/custom/{image_definition_id}/versions}).
     *
     * @param org the org
     * @param imageDefinitionId the image definition id
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubActionsCustomImageVersions listCustomImageVersionsForOrg(
            final String org, final long imageDefinitionId) throws IOException {
        requireFlavor("actions/list-custom-image-versions-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(
                get(LIST_CUSTOM_IMAGE_VERSIONS_FOR_ORG, org, imageDefinitionId),
                GitHubActionsCustomImageVersions.class);
    }

    /**
     * Get custom image version for org ({@code GET
     * /orgs/{org}/actions/hosted-runners/images/custom/{image_definition_id}/versions/{version}}).
     *
     * @param org the org
     * @param imageDefinitionId the image definition id
     * @param version the version
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} or {@code version} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubActionsHostedRunnerCustomImageVersion> getCustomImageVersionForOrg(
            final String org, final long imageDefinitionId, final String version) throws IOException {
        requireFlavor("actions/get-custom-image-version-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(version, PARAM_VERSION);
        return caller.find(
                get(GET_CUSTOM_IMAGE_VERSION_FOR_ORG, org, imageDefinitionId, version),
                GitHubActionsHostedRunnerCustomImageVersion.class);
    }

    /**
     * Delete custom image version from org ({@code DELETE
     * /orgs/{org}/actions/hosted-runners/images/custom/{image_definition_id}/versions/{version}}).
     *
     * @param org the org
     * @param imageDefinitionId the image definition id
     * @param version the version
     * @throws IllegalArgumentException if {@code org} or {@code version} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteCustomImageVersionFromOrg(final String org, final long imageDefinitionId, final String version)
            throws IOException {
        requireFlavor("actions/delete-custom-image-version-from-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(version, PARAM_VERSION);
        caller.send(delete(GET_CUSTOM_IMAGE_VERSION_FOR_ORG, org, imageDefinitionId, version));
    }

    /**
     * Get hosted runners github owned images for org ({@code GET
     * /orgs/{org}/actions/hosted-runners/images/github-owned}).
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
    public GitHubActionsHostedRunnerImages getHostedRunnersGithubOwnedImagesForOrg(final String org)
            throws IOException {
        requireFlavor("actions/get-hosted-runners-github-owned-images-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(GET_HOSTED_RUNNERS_GITHUB_OWNED_IMAGES_F, org), GitHubActionsHostedRunnerImages.class);
    }

    /**
     * Get hosted runners partner images for org ({@code GET /orgs/{org}/actions/hosted-runners/images/partner}).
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
    public GitHubActionsHostedRunnerImages getHostedRunnersPartnerImagesForOrg(final String org) throws IOException {
        requireFlavor("actions/get-hosted-runners-partner-images-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(GET_HOSTED_RUNNERS_PARTNER_IMAGES_FOR_OR, org), GitHubActionsHostedRunnerImages.class);
    }

    /**
     * Get hosted runners limits for org ({@code GET /orgs/{org}/actions/hosted-runners/limits}).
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
    public GitHubActionsHostedRunnerLimits getHostedRunnersLimitsForOrg(final String org) throws IOException {
        requireFlavor("actions/get-hosted-runners-limits-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(GET_HOSTED_RUNNERS_LIMITS_FOR_ORG, org), GitHubActionsHostedRunnerLimits.class);
    }

    /**
     * Get hosted runners machine specs for org ({@code GET /orgs/{org}/actions/hosted-runners/machine-sizes}).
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
    public GitHubActionsHostedRunnerMachineSpecs getHostedRunnersMachineSpecsForOrg(final String org)
            throws IOException {
        requireFlavor("actions/get-hosted-runners-machine-specs-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(
                get(GET_HOSTED_RUNNERS_MACHINE_SPECS_FOR_ORG, org), GitHubActionsHostedRunnerMachineSpecs.class);
    }

    /**
     * Get hosted runners platforms for org ({@code GET /orgs/{org}/actions/hosted-runners/platforms}).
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
    public GitHubActionsHostedRunnerPlatforms getHostedRunnersPlatformsForOrg(final String org) throws IOException {
        requireFlavor("actions/get-hosted-runners-platforms-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(GET_HOSTED_RUNNERS_PLATFORMS_FOR_ORG, org), GitHubActionsHostedRunnerPlatforms.class);
    }

    /**
     * Get hosted runner for org ({@code GET /orgs/{org}/actions/hosted-runners/{hosted_runner_id}}).
     *
     * @param org the org
     * @param hostedRunnerId the hosted runner id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubActionsHostedRunner> getHostedRunnerForOrg(final String org, final long hostedRunnerId)
            throws IOException {
        requireFlavor("actions/get-hosted-runner-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.find(get(GET_HOSTED_RUNNER_FOR_ORG, org, hostedRunnerId), GitHubActionsHostedRunner.class);
    }

    /**
     * Update hosted runner for org ({@code PATCH /orgs/{org}/actions/hosted-runners/{hosted_runner_id}}).
     *
     * @param org the org
     * @param hostedRunnerId the hosted runner id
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
    public GitHubActionsHostedRunner updateHostedRunnerForOrg(
            final String org, final long hostedRunnerId, final GitHubUpdateHostedRunnerForOrgPayload payload)
            throws IOException {
        requireFlavor("actions/update-hosted-runner-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_HOSTED_RUNNER_FOR_ORG, org, hostedRunnerId), payload),
                GitHubActionsHostedRunner.class);
    }

    /**
     * Delete hosted runner for org ({@code DELETE /orgs/{org}/actions/hosted-runners/{hosted_runner_id}}).
     *
     * @param org the org
     * @param hostedRunnerId the hosted runner id
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubActionsHostedRunner deleteHostedRunnerForOrg(final String org, final long hostedRunnerId)
            throws IOException {
        requireFlavor("actions/delete-hosted-runner-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(delete(GET_HOSTED_RUNNER_FOR_ORG, org, hostedRunnerId), GitHubActionsHostedRunner.class);
    }

    /**
     * List hosted runners for enterprise ({@code GET /enterprises/{enterprise}/actions/hosted-runners}).
     *
     * @param enterprise the enterprise
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubActionsHostedRunner> listHostedRunnersForEnterprise(final String enterprise)
            throws IOException {
        return listHostedRunnersForEnterprise(enterprise, GitHubPageRequest.byPage());
    }

    /**
     * List hosted runners for enterprise ({@code GET /enterprises/{enterprise}/actions/hosted-runners}).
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
    public GitHubPage<GitHubActionsHostedRunner> listHostedRunnersForEnterprise(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        requireFlavor("actions/list-hosted-runners-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(request, "request");
        return list(
                LIST_HOSTED_RUNNERS_FOR_ENTERPRISE,
                Map.of(),
                request,
                ACTIONS_HOSTED_RUNNERS_FOR_ENTERPRISE_SPEC,
                enterprise);
    }

    /**
     * Create hosted runner for enterprise ({@code POST /enterprises/{enterprise}/actions/hosted-runners}).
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
    public GitHubActionsHostedRunner createHostedRunnerForEnterprise(
            final String enterprise, final GitHubCreateHostedRunnerForEnterprisePayload payload) throws IOException {
        requireFlavor("actions/create-hosted-runner-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_HOSTED_RUNNERS_FOR_ENTERPRISE, enterprise), payload),
                GitHubActionsHostedRunner.class);
    }

    /**
     * List custom images for enterprise ({@code GET /enterprises/{enterprise}/actions/hosted-runners/images/custom}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubActionsCustomImagesForEnterprise listCustomImagesForEnterprise(final String enterprise)
            throws IOException {
        requireFlavor("actions/list-custom-images-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(LIST_CUSTOM_IMAGES_FOR_ENTERPRISE, enterprise), GitHubActionsCustomImagesForEnterprise.class);
    }

    /**
     * Get custom image for enterprise ({@code GET
     * /enterprises/{enterprise}/actions/hosted-runners/images/custom/{image_definition_id}}).
     *
     * @param enterprise the enterprise
     * @param imageDefinitionId the image definition id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<GitHubActionsHostedRunnerCustomImage> getCustomImageForEnterprise(
            final String enterprise, final long imageDefinitionId) throws IOException {
        requireFlavor("actions/get-custom-image-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.find(
                get(GET_CUSTOM_IMAGE_FOR_ENTERPRISE, enterprise, imageDefinitionId),
                GitHubActionsHostedRunnerCustomImage.class);
    }

    /**
     * Delete custom image from enterprise ({@code DELETE
     * /enterprises/{enterprise}/actions/hosted-runners/images/custom/{image_definition_id}}).
     *
     * @param enterprise the enterprise
     * @param imageDefinitionId the image definition id
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public void deleteCustomImageFromEnterprise(final String enterprise, final long imageDefinitionId)
            throws IOException {
        requireFlavor("actions/delete-custom-image-from-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        caller.send(delete(GET_CUSTOM_IMAGE_FOR_ENTERPRISE, enterprise, imageDefinitionId));
    }

    /**
     * List custom image versions for enterprise ({@code GET
     * /enterprises/{enterprise}/actions/hosted-runners/images/custom/{image_definition_id}/versions}).
     *
     * @param enterprise the enterprise
     * @param imageDefinitionId the image definition id
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubActionsCustomImageVersionsForEnterprise listCustomImageVersionsForEnterprise(
            final String enterprise, final long imageDefinitionId) throws IOException {
        requireFlavor("actions/list-custom-image-versions-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(LIST_CUSTOM_IMAGE_VERSIONS_FOR_ENTERPRIS, enterprise, imageDefinitionId),
                GitHubActionsCustomImageVersionsForEnterprise.class);
    }

    /**
     * Get custom image version for enterprise ({@code GET
     * /enterprises/{enterprise}/actions/hosted-runners/images/custom/{image_definition_id}/versions/{version}}).
     *
     * @param enterprise the enterprise
     * @param imageDefinitionId the image definition id
     * @param version the version
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} or {@code version} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<GitHubActionsHostedRunnerCustomImageVersion> getCustomImageVersionForEnterprise(
            final String enterprise, final long imageDefinitionId, final String version) throws IOException {
        requireFlavor("actions/get-custom-image-version-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(version, PARAM_VERSION);
        return caller.find(
                get(GET_CUSTOM_IMAGE_VERSION_FOR_ENTERPRISE, enterprise, imageDefinitionId, version),
                GitHubActionsHostedRunnerCustomImageVersion.class);
    }

    /**
     * Delete custom image version from enterprise ({@code DELETE
     * /enterprises/{enterprise}/actions/hosted-runners/images/custom/{image_definition_id}/versions/{version}}).
     *
     * @param enterprise the enterprise
     * @param imageDefinitionId the image definition id
     * @param version the version
     * @throws IllegalArgumentException if {@code enterprise} or {@code version} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public void deleteCustomImageVersionFromEnterprise(
            final String enterprise, final long imageDefinitionId, final String version) throws IOException {
        requireFlavor("actions/delete-custom-image-version-from-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(version, PARAM_VERSION);
        caller.send(delete(GET_CUSTOM_IMAGE_VERSION_FOR_ENTERPRISE, enterprise, imageDefinitionId, version));
    }

    /**
     * Get hosted runners github owned images for enterprise ({@code GET
     * /enterprises/{enterprise}/actions/hosted-runners/images/github-owned}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubActionsGitHubOwnedImagesForEnterprise getHostedRunnersGithubOwnedImagesForEnterprise(
            final String enterprise) throws IOException {
        requireFlavor("actions/get-hosted-runners-github-owned-images-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(GET_HOSTED_RUNNERS_GITHUB_OWNED_IMAGES_2, enterprise),
                GitHubActionsGitHubOwnedImagesForEnterprise.class);
    }

    /**
     * Get hosted runners partner images for enterprise ({@code GET
     * /enterprises/{enterprise}/actions/hosted-runners/images/partner}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubActionsPartnerImagesForEnterprise getHostedRunnersPartnerImagesForEnterprise(final String enterprise)
            throws IOException {
        requireFlavor("actions/get-hosted-runners-partner-images-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(GET_HOSTED_RUNNERS_PARTNER_IMAGES_FOR_EN, enterprise),
                GitHubActionsPartnerImagesForEnterprise.class);
    }

    /**
     * Get hosted runners limits for enterprise ({@code GET /enterprises/{enterprise}/actions/hosted-runners/limits}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubActionsHostedRunnerLimits getHostedRunnersLimitsForEnterprise(final String enterprise)
            throws IOException {
        requireFlavor("actions/get-hosted-runners-limits-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(GET_HOSTED_RUNNERS_LIMITS_FOR_ENTERPRISE, enterprise), GitHubActionsHostedRunnerLimits.class);
    }

    /**
     * Get hosted runners machine specs for enterprise ({@code GET
     * /enterprises/{enterprise}/actions/hosted-runners/machine-sizes}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubActionsHostedRunnerMachineSpecsForEnterprise getHostedRunnersMachineSpecsForEnterprise(
            final String enterprise) throws IOException {
        requireFlavor("actions/get-hosted-runners-machine-specs-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(GET_HOSTED_RUNNERS_MACHINE_SPECS_FOR_ENT, enterprise),
                GitHubActionsHostedRunnerMachineSpecsForEnterprise.class);
    }

    /**
     * Get hosted runners platforms for enterprise ({@code GET
     * /enterprises/{enterprise}/actions/hosted-runners/platforms}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubActionsHostedRunnerPlatformsForEnterprise getHostedRunnersPlatformsForEnterprise(
            final String enterprise) throws IOException {
        requireFlavor("actions/get-hosted-runners-platforms-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(GET_HOSTED_RUNNERS_PLATFORMS_FOR_ENTERPR, enterprise),
                GitHubActionsHostedRunnerPlatformsForEnterprise.class);
    }

    /**
     * Get hosted runner for enterprise ({@code GET
     * /enterprises/{enterprise}/actions/hosted-runners/{hosted_runner_id}}).
     *
     * @param enterprise the enterprise
     * @param hostedRunnerId the hosted runner id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<GitHubActionsHostedRunner> getHostedRunnerForEnterprise(
            final String enterprise, final long hostedRunnerId) throws IOException {
        requireFlavor("actions/get-hosted-runner-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.find(
                get(GET_HOSTED_RUNNER_FOR_ENTERPRISE, enterprise, hostedRunnerId), GitHubActionsHostedRunner.class);
    }

    /**
     * Update hosted runner for enterprise ({@code PATCH
     * /enterprises/{enterprise}/actions/hosted-runners/{hosted_runner_id}}).
     *
     * @param enterprise the enterprise
     * @param hostedRunnerId the hosted runner id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubActionsHostedRunner updateHostedRunnerForEnterprise(
            final String enterprise,
            final long hostedRunnerId,
            final GitHubUpdateHostedRunnerForEnterprisePayload payload)
            throws IOException {
        requireFlavor("actions/update-hosted-runner-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_HOSTED_RUNNER_FOR_ENTERPRISE, enterprise, hostedRunnerId), payload),
                GitHubActionsHostedRunner.class);
    }

    /**
     * Delete hosted runner for enterprise ({@code DELETE
     * /enterprises/{enterprise}/actions/hosted-runners/{hosted_runner_id}}).
     *
     * @param enterprise the enterprise
     * @param hostedRunnerId the hosted runner id
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubActionsHostedRunner deleteHostedRunnerForEnterprise(final String enterprise, final long hostedRunnerId)
            throws IOException {
        requireFlavor("actions/delete-hosted-runner-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                delete(GET_HOSTED_RUNNER_FOR_ENTERPRISE, enterprise, hostedRunnerId), GitHubActionsHostedRunner.class);
    }
}
