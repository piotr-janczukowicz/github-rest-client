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
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@SuppressWarnings("PMD.LinguisticNaming")
public final class GitHubActionsSelfHostedRunnersApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_NAME = "name";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final String PARAM_VERSION = "version";
    private static final PathTemplate LIST_SELF_HOSTED_RUNNERS_FOR_ORG = PathTemplate.of("/orgs/{org}/actions/runners");
    private static final PathTemplate GET_RUNNER_VERSION_DEPRECATION_FOR_ORG =
            PathTemplate.of("/orgs/{org}/actions/runners/deprecations/{version}");
    private static final PathTemplate LIST_RUNNER_APPLICATIONS_FOR_ORG =
            PathTemplate.of("/orgs/{org}/actions/runners/downloads");
    private static final PathTemplate GENERATE_RUNNER_JITCONFIG_FOR_ORG =
            PathTemplate.of("/orgs/{org}/actions/runners/generate-jitconfig");
    private static final PathTemplate CREATE_REGISTRATION_TOKEN_FOR_ORG =
            PathTemplate.of("/orgs/{org}/actions/runners/registration-token");
    private static final PathTemplate CREATE_REMOVE_TOKEN_FOR_ORG =
            PathTemplate.of("/orgs/{org}/actions/runners/remove-token");
    private static final PathTemplate GET_SELF_HOSTED_RUNNER_FOR_ORG =
            PathTemplate.of("/orgs/{org}/actions/runners/{runner_id}");
    private static final PathTemplate LIST_LABELS_FOR_SELF_HOSTED_RUNNER_FOR_O =
            PathTemplate.of("/orgs/{org}/actions/runners/{runner_id}/labels");
    private static final PathTemplate REMOVE_CUSTOM_LABEL_FROM_SELF_HOSTED_RUN =
            PathTemplate.of("/orgs/{org}/actions/runners/{runner_id}/labels/{name}");
    private static final PathTemplate LIST_SELF_HOSTED_RUNNERS_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runners");
    private static final PathTemplate GET_RUNNER_VERSION_DEPRECATION_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runners/deprecations/{version}");
    private static final PathTemplate LIST_RUNNER_APPLICATIONS_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runners/downloads");
    private static final PathTemplate GENERATE_RUNNER_JITCONFIG_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runners/generate-jitconfig");
    private static final PathTemplate CREATE_REGISTRATION_TOKEN_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runners/registration-token");
    private static final PathTemplate CREATE_REMOVE_TOKEN_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runners/remove-token");
    private static final PathTemplate GET_SELF_HOSTED_RUNNER_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runners/{runner_id}");
    private static final PathTemplate LIST_LABELS_FOR_SELF_HOSTED_RUNNER_FOR_R =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runners/{runner_id}/labels");
    private static final PathTemplate REMOVE_CUSTOM_LABEL_FROM_SELF_HOSTED_R_2 =
            PathTemplate.of("/repos/{owner}/{repo}/actions/runners/{runner_id}/labels/{name}");
    private static final PathTemplate LIST_SELF_HOSTED_RUNNERS_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/actions/runners");
    private static final PathTemplate GET_RUNNER_VERSION_DEPRECATION_FOR_ENTER =
            PathTemplate.of("/enterprises/{enterprise}/actions/runners/deprecations/{version}");
    private static final PathTemplate LIST_RUNNER_APPLICATIONS_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/actions/runners/downloads");
    private static final PathTemplate GENERATE_RUNNER_JITCONFIG_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/actions/runners/generate-jitconfig");
    private static final PathTemplate CREATE_REGISTRATION_TOKEN_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/actions/runners/registration-token");
    private static final PathTemplate CREATE_REMOVE_TOKEN_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/actions/runners/remove-token");
    private static final PathTemplate GET_SELF_HOSTED_RUNNER_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/actions/runners/{runner_id}");
    private static final PathTemplate LIST_LABELS_FOR_SELF_HOSTED_RUNNER_FOR_E =
            PathTemplate.of("/enterprises/{enterprise}/actions/runners/{runner_id}/labels");
    private static final PathTemplate REMOVE_CUSTOM_LABEL_FROM_SELF_HOSTED_R_3 =
            PathTemplate.of("/enterprises/{enterprise}/actions/runners/{runner_id}/labels/{name}");
    private static final JsonType<List<GitHubRunnerApplication>> RUNNER_APPLICATION_LIST_TYPE =
            JsonTypes.listOf(GitHubRunnerApplication.class);
    private static final GitHubListSpec<GitHubRunner> RUNNERS_SPEC = GitHubListSpec.wrapped(
            Set.of(GitHubPageRequestKind.PAGE), GitHubRunners.class, GitHubRunners::runners, GitHubRunners::totalCount);
    private static final GitHubListSpec<GitHubRunner> RUNNERS_FOR_ENTERPRISE_SPEC = GitHubListSpec.wrapped(
            Set.of(GitHubPageRequestKind.PAGE),
            GitHubRunnersForEnterprise.class,
            GitHubRunnersForEnterprise::runners,
            GitHubRunnersForEnterprise::totalCount);

    public GitHubActionsSelfHostedRunnersApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List self hosted runners for org ({@code GET /orgs/{org}/actions/runners}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRunner> listSelfHostedRunnersForOrg(final String org) throws IOException {
        return listSelfHostedRunnersForOrg(
                org, GitHubListSelfHostedRunnersForOrgFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List self hosted runners for org ({@code GET /orgs/{org}/actions/runners}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRunner> listSelfHostedRunnersForOrg(final String org, final GitHubPageRequest request)
            throws IOException {
        return listSelfHostedRunnersForOrg(org, GitHubListSelfHostedRunnersForOrgFilter.empty(), request);
    }

    /**
     * List self hosted runners for org ({@code GET /orgs/{org}/actions/runners}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRunner> listSelfHostedRunnersForOrg(
            final String org, final GitHubListSelfHostedRunnersForOrgFilter filter) throws IOException {
        return listSelfHostedRunnersForOrg(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * List self hosted runners for org ({@code GET /orgs/{org}/actions/runners}).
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
    public GitHubPage<GitHubRunner> listSelfHostedRunnersForOrg(
            final String org, final GitHubListSelfHostedRunnersForOrgFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_SELF_HOSTED_RUNNERS_FOR_ORG, filter.toQueryParameters(), request, RUNNERS_SPEC, org);
    }

    /**
     * Get runner version deprecation for org ({@code GET /orgs/{org}/actions/runners/deprecations/{version}}).
     *
     * @param org the org
     * @param version the version
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} or {@code version} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubRunnerVersionDeprecation> getRunnerVersionDeprecationForOrg(
            final String org, final String version) throws IOException {
        requireFlavor("actions/get-runner-version-deprecation-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(version, PARAM_VERSION);
        return caller.find(
                get(GET_RUNNER_VERSION_DEPRECATION_FOR_ORG, org, version), GitHubRunnerVersionDeprecation.class);
    }

    /**
     * List runner applications for org ({@code GET /orgs/{org}/actions/runners/downloads}).
     *
     * @param org the org
     * @return the items
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubRunnerApplication> listRunnerApplicationsForOrg(final String org) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(LIST_RUNNER_APPLICATIONS_FOR_ORG, org), RUNNER_APPLICATION_LIST_TYPE);
    }

    /**
     * Generate runner jitconfig for org ({@code POST /orgs/{org}/actions/runners/generate-jitconfig}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubRunnerJitConfig generateRunnerJitconfigForOrg(
            final String org, final GitHubGenerateRunnerJitconfigForOrgPayload payload) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(GENERATE_RUNNER_JITCONFIG_FOR_ORG, org), payload), GitHubRunnerJitConfig.class);
    }

    /**
     * Create registration token for org ({@code POST /orgs/{org}/actions/runners/registration-token}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubAuthenticationToken createRegistrationTokenForOrg(final String org) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(post(CREATE_REGISTRATION_TOKEN_FOR_ORG, org), GitHubAuthenticationToken.class);
    }

    /**
     * Create remove token for org ({@code POST /orgs/{org}/actions/runners/remove-token}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubAuthenticationToken createRemoveTokenForOrg(final String org) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(post(CREATE_REMOVE_TOKEN_FOR_ORG, org), GitHubAuthenticationToken.class);
    }

    /**
     * Get self hosted runner for org ({@code GET /orgs/{org}/actions/runners/{runner_id}}).
     *
     * @param org the org
     * @param runnerId the runner id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubRunner> getSelfHostedRunnerForOrg(final String org, final long runnerId) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.find(get(GET_SELF_HOSTED_RUNNER_FOR_ORG, org, runnerId), GitHubRunner.class);
    }

    /**
     * Delete self hosted runner from org ({@code DELETE /orgs/{org}/actions/runners/{runner_id}}).
     *
     * @param org the org
     * @param runnerId the runner id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteSelfHostedRunnerFromOrg(final String org, final long runnerId) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(GET_SELF_HOSTED_RUNNER_FOR_ORG, org, runnerId));
    }

    /**
     * List labels for self hosted runner for org ({@code GET /orgs/{org}/actions/runners/{runner_id}/labels}).
     *
     * @param org the org
     * @param runnerId the runner id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubRunnerLabels> listLabelsForSelfHostedRunnerForOrg(final String org, final long runnerId)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.find(get(LIST_LABELS_FOR_SELF_HOSTED_RUNNER_FOR_O, org, runnerId), GitHubRunnerLabels.class);
    }

    /**
     * Add custom labels to self hosted runner for org ({@code POST /orgs/{org}/actions/runners/{runner_id}/labels}).
     *
     * @param org the org
     * @param runnerId the runner id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubRunnerLabels addCustomLabelsToSelfHostedRunnerForOrg(
            final String org, final long runnerId, final GitHubAddCustomLabelsToSelfHostedRunnerForOrgPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_LABELS_FOR_SELF_HOSTED_RUNNER_FOR_O, org, runnerId), payload),
                GitHubRunnerLabels.class);
    }

    /**
     * Set custom labels for self hosted runner for org ({@code PUT /orgs/{org}/actions/runners/{runner_id}/labels}).
     *
     * @param org the org
     * @param runnerId the runner id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubRunnerLabels setCustomLabelsForSelfHostedRunnerForOrg(
            final String org, final long runnerId, final GitHubSetCustomLabelsForSelfHostedRunnerForOrgPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(LIST_LABELS_FOR_SELF_HOSTED_RUNNER_FOR_O, org, runnerId), payload),
                GitHubRunnerLabels.class);
    }

    /**
     * Remove all custom labels from self hosted runner for org ({@code DELETE
     * /orgs/{org}/actions/runners/{runner_id}/labels}).
     *
     * @param org the org
     * @param runnerId the runner id
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubRunnerLabels removeAllCustomLabelsFromSelfHostedRunnerForOrg(final String org, final long runnerId)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(delete(LIST_LABELS_FOR_SELF_HOSTED_RUNNER_FOR_O, org, runnerId), GitHubRunnerLabels.class);
    }

    /**
     * Remove custom label from self hosted runner for org ({@code DELETE
     * /orgs/{org}/actions/runners/{runner_id}/labels/{name}}).
     *
     * @param org the org
     * @param runnerId the runner id
     * @param name the name
     * @return the resource
     * @throws IllegalArgumentException if {@code org} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubRunnerLabels removeCustomLabelFromSelfHostedRunnerForOrg(
            final String org, final long runnerId, final String name) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(name, PARAM_NAME);
        return caller.fetch(
                delete(REMOVE_CUSTOM_LABEL_FROM_SELF_HOSTED_RUN, org, runnerId, name), GitHubRunnerLabels.class);
    }

    /**
     * List self hosted runners for repo ({@code GET /repos/{owner}/{repo}/actions/runners}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRunner> listSelfHostedRunnersForRepo(final String owner, final String repo)
            throws IOException {
        return listSelfHostedRunnersForRepo(
                owner, repo, GitHubListSelfHostedRunnersForRepoFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List self hosted runners for repo ({@code GET /repos/{owner}/{repo}/actions/runners}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRunner> listSelfHostedRunnersForRepo(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listSelfHostedRunnersForRepo(owner, repo, GitHubListSelfHostedRunnersForRepoFilter.empty(), request);
    }

    /**
     * List self hosted runners for repo ({@code GET /repos/{owner}/{repo}/actions/runners}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRunner> listSelfHostedRunnersForRepo(
            final String owner, final String repo, final GitHubListSelfHostedRunnersForRepoFilter filter)
            throws IOException {
        return listSelfHostedRunnersForRepo(owner, repo, filter, GitHubPageRequest.byPage());
    }

    /**
     * List self hosted runners for repo ({@code GET /repos/{owner}/{repo}/actions/runners}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRunner> listSelfHostedRunnersForRepo(
            final String owner,
            final String repo,
            final GitHubListSelfHostedRunnersForRepoFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_SELF_HOSTED_RUNNERS_FOR_REPO, filter.toQueryParameters(), request, RUNNERS_SPEC, owner, repo);
    }

    /**
     * Get runner version deprecation for repo ({@code GET
     * /repos/{owner}/{repo}/actions/runners/deprecations/{version}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param version the version
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code version} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubRunnerVersionDeprecation> getRunnerVersionDeprecationForRepo(
            final String owner, final String repo, final String version) throws IOException {
        requireFlavor("actions/get-runner-version-deprecation-for-repo", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(version, PARAM_VERSION);
        return caller.find(
                get(GET_RUNNER_VERSION_DEPRECATION_FOR_REPO, owner, repo, version),
                GitHubRunnerVersionDeprecation.class);
    }

    /**
     * List runner applications for repo ({@code GET /repos/{owner}/{repo}/actions/runners/downloads}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the items
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubRunnerApplication> listRunnerApplicationsForRepo(final String owner, final String repo)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(get(LIST_RUNNER_APPLICATIONS_FOR_REPO, owner, repo), RUNNER_APPLICATION_LIST_TYPE);
    }

    /**
     * Generate runner jitconfig for repo ({@code POST /repos/{owner}/{repo}/actions/runners/generate-jitconfig}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubRunnerJitConfig generateRunnerJitconfigForRepo(
            final String owner, final String repo, final GitHubGenerateRunnerJitconfigForRepoPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(GENERATE_RUNNER_JITCONFIG_FOR_REPO, owner, repo), payload),
                GitHubRunnerJitConfig.class);
    }

    /**
     * Create registration token for repo ({@code POST /repos/{owner}/{repo}/actions/runners/registration-token}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubAuthenticationToken createRegistrationTokenForRepo(final String owner, final String repo)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(post(CREATE_REGISTRATION_TOKEN_FOR_REPO, owner, repo), GitHubAuthenticationToken.class);
    }

    /**
     * Create remove token for repo ({@code POST /repos/{owner}/{repo}/actions/runners/remove-token}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubAuthenticationToken createRemoveTokenForRepo(final String owner, final String repo)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(post(CREATE_REMOVE_TOKEN_FOR_REPO, owner, repo), GitHubAuthenticationToken.class);
    }

    /**
     * Get self hosted runner for repo ({@code GET /repos/{owner}/{repo}/actions/runners/{runner_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runnerId the runner id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubRunner> getSelfHostedRunnerForRepo(final String owner, final String repo, final long runnerId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_SELF_HOSTED_RUNNER_FOR_REPO, owner, repo, runnerId), GitHubRunner.class);
    }

    /**
     * Delete self hosted runner from repo ({@code DELETE /repos/{owner}/{repo}/actions/runners/{runner_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runnerId the runner id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteSelfHostedRunnerFromRepo(final String owner, final String repo, final long runnerId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(GET_SELF_HOSTED_RUNNER_FOR_REPO, owner, repo, runnerId));
    }

    /**
     * List labels for self hosted runner for repo ({@code GET
     * /repos/{owner}/{repo}/actions/runners/{runner_id}/labels}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runnerId the runner id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubRunnerLabels> listLabelsForSelfHostedRunnerForRepo(
            final String owner, final String repo, final long runnerId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(
                get(LIST_LABELS_FOR_SELF_HOSTED_RUNNER_FOR_R, owner, repo, runnerId), GitHubRunnerLabels.class);
    }

    /**
     * Add custom labels to self hosted runner for repo ({@code POST
     * /repos/{owner}/{repo}/actions/runners/{runner_id}/labels}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runnerId the runner id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubRunnerLabels addCustomLabelsToSelfHostedRunnerForRepo(
            final String owner,
            final String repo,
            final long runnerId,
            final GitHubAddCustomLabelsToSelfHostedRunnerForRepoPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_LABELS_FOR_SELF_HOSTED_RUNNER_FOR_R, owner, repo, runnerId), payload),
                GitHubRunnerLabels.class);
    }

    /**
     * Set custom labels for self hosted runner for repo ({@code PUT
     * /repos/{owner}/{repo}/actions/runners/{runner_id}/labels}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runnerId the runner id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubRunnerLabels setCustomLabelsForSelfHostedRunnerForRepo(
            final String owner,
            final String repo,
            final long runnerId,
            final GitHubSetCustomLabelsForSelfHostedRunnerForRepoPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(LIST_LABELS_FOR_SELF_HOSTED_RUNNER_FOR_R, owner, repo, runnerId), payload),
                GitHubRunnerLabels.class);
    }

    /**
     * Remove all custom labels from self hosted runner for repo ({@code DELETE
     * /repos/{owner}/{repo}/actions/runners/{runner_id}/labels}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runnerId the runner id
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubRunnerLabels removeAllCustomLabelsFromSelfHostedRunnerForRepo(
            final String owner, final String repo, final long runnerId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(
                delete(LIST_LABELS_FOR_SELF_HOSTED_RUNNER_FOR_R, owner, repo, runnerId), GitHubRunnerLabels.class);
    }

    /**
     * Remove custom label from self hosted runner for repo ({@code DELETE
     * /repos/{owner}/{repo}/actions/runners/{runner_id}/labels/{name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param runnerId the runner id
     * @param name the name
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubRunnerLabels removeCustomLabelFromSelfHostedRunnerForRepo(
            final String owner, final String repo, final long runnerId, final String name) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(name, PARAM_NAME);
        return caller.fetch(
                delete(REMOVE_CUSTOM_LABEL_FROM_SELF_HOSTED_R_2, owner, repo, runnerId, name),
                GitHubRunnerLabels.class);
    }

    /**
     * List self hosted runners for enterprise ({@code GET /enterprises/{enterprise}/actions/runners}).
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
    public GitHubPage<GitHubRunner> listSelfHostedRunnersForEnterprise(final String enterprise) throws IOException {
        return listSelfHostedRunnersForEnterprise(
                enterprise, GitHubListSelfHostedRunnersForEnterpriseFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List self hosted runners for enterprise ({@code GET /enterprises/{enterprise}/actions/runners}).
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
    public GitHubPage<GitHubRunner> listSelfHostedRunnersForEnterprise(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        return listSelfHostedRunnersForEnterprise(
                enterprise, GitHubListSelfHostedRunnersForEnterpriseFilter.empty(), request);
    }

    /**
     * List self hosted runners for enterprise ({@code GET /enterprises/{enterprise}/actions/runners}).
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
    public GitHubPage<GitHubRunner> listSelfHostedRunnersForEnterprise(
            final String enterprise, final GitHubListSelfHostedRunnersForEnterpriseFilter filter) throws IOException {
        return listSelfHostedRunnersForEnterprise(enterprise, filter, GitHubPageRequest.byPage());
    }

    /**
     * List self hosted runners for enterprise ({@code GET /enterprises/{enterprise}/actions/runners}).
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
    public GitHubPage<GitHubRunner> listSelfHostedRunnersForEnterprise(
            final String enterprise,
            final GitHubListSelfHostedRunnersForEnterpriseFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("enterprise-admin/list-self-hosted-runners-for-enterprise", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_SELF_HOSTED_RUNNERS_FOR_ENTERPRISE,
                filter.toQueryParameters(),
                request,
                RUNNERS_FOR_ENTERPRISE_SPEC,
                enterprise);
    }

    /**
     * Get runner version deprecation for enterprise ({@code GET
     * /enterprises/{enterprise}/actions/runners/deprecations/{version}}).
     *
     * @param enterprise the enterprise
     * @param version the version
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} or {@code version} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<GitHubRunnerVersionDeprecationForEnterprise> getRunnerVersionDeprecationForEnterprise(
            final String enterprise, final String version) throws IOException {
        requireFlavor("enterprise-admin/get-runner-version-deprecation-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(version, PARAM_VERSION);
        return caller.find(
                get(GET_RUNNER_VERSION_DEPRECATION_FOR_ENTER, enterprise, version),
                GitHubRunnerVersionDeprecationForEnterprise.class);
    }

    /**
     * List runner applications for enterprise ({@code GET /enterprises/{enterprise}/actions/runners/downloads}).
     *
     * @param enterprise the enterprise
     * @return the items
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public List<GitHubRunnerApplication> listRunnerApplicationsForEnterprise(final String enterprise)
            throws IOException {
        requireFlavor("enterprise-admin/list-runner-applications-for-enterprise", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(get(LIST_RUNNER_APPLICATIONS_FOR_ENTERPRISE, enterprise), RUNNER_APPLICATION_LIST_TYPE);
    }

    /**
     * Generate runner jitconfig for enterprise ({@code POST
     * /enterprises/{enterprise}/actions/runners/generate-jitconfig}).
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
    public GitHubRunnerJitConfigForEnterprise generateRunnerJitconfigForEnterprise(
            final String enterprise, final GitHubGenerateRunnerJitconfigForEnterprisePayload payload)
            throws IOException {
        requireFlavor("actions/generate-runner-jitconfig-for-enterprise", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(GENERATE_RUNNER_JITCONFIG_FOR_ENTERPRISE, enterprise), payload),
                GitHubRunnerJitConfigForEnterprise.class);
    }

    /**
     * Create registration token for enterprise ({@code POST
     * /enterprises/{enterprise}/actions/runners/registration-token}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubAuthenticationToken createRegistrationTokenForEnterprise(final String enterprise) throws IOException {
        requireFlavor(
                "enterprise-admin/create-registration-token-for-enterprise", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                post(CREATE_REGISTRATION_TOKEN_FOR_ENTERPRISE, enterprise), GitHubAuthenticationToken.class);
    }

    /**
     * Create remove token for enterprise ({@code POST /enterprises/{enterprise}/actions/runners/remove-token}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubAuthenticationToken createRemoveTokenForEnterprise(final String enterprise) throws IOException {
        requireFlavor("enterprise-admin/create-remove-token-for-enterprise", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(post(CREATE_REMOVE_TOKEN_FOR_ENTERPRISE, enterprise), GitHubAuthenticationToken.class);
    }

    /**
     * Get self hosted runner for enterprise ({@code GET /enterprises/{enterprise}/actions/runners/{runner_id}}).
     *
     * @param enterprise the enterprise
     * @param runnerId the runner id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public Optional<GitHubRunner> getSelfHostedRunnerForEnterprise(final String enterprise, final long runnerId)
            throws IOException {
        requireFlavor("enterprise-admin/get-self-hosted-runner-for-enterprise", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.find(get(GET_SELF_HOSTED_RUNNER_FOR_ENTERPRISE, enterprise, runnerId), GitHubRunner.class);
    }

    /**
     * Delete self hosted runner from enterprise ({@code DELETE /enterprises/{enterprise}/actions/runners/{runner_id}}).
     *
     * @param enterprise the enterprise
     * @param runnerId the runner id
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void deleteSelfHostedRunnerFromEnterprise(final String enterprise, final long runnerId) throws IOException {
        requireFlavor(
                "enterprise-admin/delete-self-hosted-runner-from-enterprise", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        caller.send(delete(GET_SELF_HOSTED_RUNNER_FOR_ENTERPRISE, enterprise, runnerId));
    }

    /**
     * List labels for self hosted runner for enterprise ({@code GET
     * /enterprises/{enterprise}/actions/runners/{runner_id}/labels}).
     *
     * @param enterprise the enterprise
     * @param runnerId the runner id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public Optional<GitHubRunnerLabelsForEnterprise> listLabelsForSelfHostedRunnerForEnterprise(
            final String enterprise, final long runnerId) throws IOException {
        requireFlavor(
                "enterprise-admin/list-labels-for-self-hosted-runner-for-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.find(
                get(LIST_LABELS_FOR_SELF_HOSTED_RUNNER_FOR_E, enterprise, runnerId),
                GitHubRunnerLabelsForEnterprise.class);
    }

    /**
     * Add custom labels to self hosted runner for enterprise ({@code POST
     * /enterprises/{enterprise}/actions/runners/{runner_id}/labels}).
     *
     * @param enterprise the enterprise
     * @param runnerId the runner id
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
    public GitHubRunnerLabelsForEnterprise addCustomLabelsToSelfHostedRunnerForEnterprise(
            final String enterprise,
            final long runnerId,
            final GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayload payload)
            throws IOException {
        requireFlavor(
                "enterprise-admin/add-custom-labels-to-self-hosted-runner-for-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_LABELS_FOR_SELF_HOSTED_RUNNER_FOR_E, enterprise, runnerId), payload),
                GitHubRunnerLabelsForEnterprise.class);
    }

    /**
     * Set custom labels for self hosted runner for enterprise ({@code PUT
     * /enterprises/{enterprise}/actions/runners/{runner_id}/labels}).
     *
     * @param enterprise the enterprise
     * @param runnerId the runner id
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
    public GitHubRunnerLabelsForEnterprise setCustomLabelsForSelfHostedRunnerForEnterprise(
            final String enterprise,
            final long runnerId,
            final GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayload payload)
            throws IOException {
        requireFlavor(
                "enterprise-admin/set-custom-labels-for-self-hosted-runner-for-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(LIST_LABELS_FOR_SELF_HOSTED_RUNNER_FOR_E, enterprise, runnerId), payload),
                GitHubRunnerLabelsForEnterprise.class);
    }

    /**
     * Remove all custom labels from self hosted runner for enterprise ({@code DELETE
     * /enterprises/{enterprise}/actions/runners/{runner_id}/labels}).
     *
     * @param enterprise the enterprise
     * @param runnerId the runner id
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubRunnerLabelsForEnterprise removeAllCustomLabelsFromSelfHostedRunnerForEnterprise(
            final String enterprise, final long runnerId) throws IOException {
        requireFlavor(
                "enterprise-admin/remove-all-custom-labels-from-self-hosted-runner-for-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                delete(LIST_LABELS_FOR_SELF_HOSTED_RUNNER_FOR_E, enterprise, runnerId),
                GitHubRunnerLabelsForEnterprise.class);
    }

    /**
     * Remove custom label from self hosted runner for enterprise ({@code DELETE
     * /enterprises/{enterprise}/actions/runners/{runner_id}/labels/{name}}).
     *
     * @param enterprise the enterprise
     * @param runnerId the runner id
     * @param name the name
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} or {@code name} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubRunnerLabelsForEnterprise removeCustomLabelFromSelfHostedRunnerForEnterprise(
            final String enterprise, final long runnerId, final String name) throws IOException {
        requireFlavor(
                "enterprise-admin/remove-custom-label-from-self-hosted-runner-for-enterprise",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(name, PARAM_NAME);
        return caller.fetch(
                delete(REMOVE_CUSTOM_LABEL_FROM_SELF_HOSTED_R_3, enterprise, runnerId, name),
                GitHubRunnerLabelsForEnterprise.class);
    }
}
