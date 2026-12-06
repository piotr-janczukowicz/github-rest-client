package io.github.piotr_janczukowicz.github.api.agents;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubActionsPublicKey;
import io.github.piotr_janczukowicz.github.api.common.GitHubActionsSecret;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationActionsSecret;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKind;
import io.github.piotr_janczukowicz.http.HttpUpsertOutcome;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public final class GitHubAgentsSecretsApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final String PARAM_SECRETNAME = "secretName";
    private static final PathTemplate LIST_ORG_SECRETS = PathTemplate.of("/orgs/{org}/agents/secrets");
    private static final PathTemplate GET_ORG_PUBLIC_KEY = PathTemplate.of("/orgs/{org}/agents/secrets/public-key");
    private static final PathTemplate GET_ORG_SECRET = PathTemplate.of("/orgs/{org}/agents/secrets/{secret_name}");
    private static final PathTemplate LIST_SELECTED_REPOS_FOR_ORG_SECRET =
            PathTemplate.of("/orgs/{org}/agents/secrets/{secret_name}/repositories");
    private static final PathTemplate ADD_SELECTED_REPO_TO_ORG_SECRET =
            PathTemplate.of("/orgs/{org}/agents/secrets/{secret_name}/repositories/{repository_id}");
    private static final PathTemplate LIST_REPO_ORGANIZATION_SECRETS =
            PathTemplate.of("/repos/{owner}/{repo}/agents/organization-secrets");
    private static final PathTemplate LIST_REPO_SECRETS = PathTemplate.of("/repos/{owner}/{repo}/agents/secrets");
    private static final PathTemplate GET_REPO_PUBLIC_KEY =
            PathTemplate.of("/repos/{owner}/{repo}/agents/secrets/public-key");
    private static final PathTemplate GET_REPO_SECRET =
            PathTemplate.of("/repos/{owner}/{repo}/agents/secrets/{secret_name}");
    private static final GitHubListSpec<GitHubOrganizationActionsSecret> ORG_ACTIONS_SECRETS_PAGE_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubOrgActionsSecretsPage.class,
                    GitHubOrgActionsSecretsPage::secrets,
                    GitHubOrgActionsSecretsPage::totalCount);
    private static final GitHubListSpec<GitHubMinimalRepository> ORG_SECRET_SELECTED_REPOSITORIES_PAGE_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubOrgSecretSelectedRepositoriesPage.class,
                    GitHubOrgSecretSelectedRepositoriesPage::repositories,
                    GitHubOrgSecretSelectedRepositoriesPage::totalCount);
    private static final GitHubListSpec<GitHubActionsSecret> REPO_ORGANIZATION_SECRETS_PAGE_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubRepoOrganizationSecretsPage.class,
                    GitHubRepoOrganizationSecretsPage::secrets,
                    GitHubRepoOrganizationSecretsPage::totalCount);
    private static final GitHubListSpec<GitHubActionsSecret> ACTIONS_SECRETS_PAGE_SPEC = GitHubListSpec.wrapped(
            Set.of(GitHubPageRequestKind.PAGE),
            GitHubActionsSecretsPage.class,
            GitHubActionsSecretsPage::secrets,
            GitHubActionsSecretsPage::totalCount);

    public GitHubAgentsSecretsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List org secrets ({@code GET /orgs/{org}/agents/secrets}).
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
    public GitHubPage<GitHubOrganizationActionsSecret> listOrgSecrets(final String org) throws IOException {
        return listOrgSecrets(org, GitHubPageRequest.byPage());
    }

    /**
     * List org secrets ({@code GET /orgs/{org}/agents/secrets}).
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
    public GitHubPage<GitHubOrganizationActionsSecret> listOrgSecrets(final String org, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("agents/list-org-secrets", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_ORG_SECRETS, Map.of(), request, ORG_ACTIONS_SECRETS_PAGE_SPEC, org);
    }

    /**
     * Get org public key ({@code GET /orgs/{org}/agents/secrets/public-key}).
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
    public GitHubActionsPublicKey getOrgPublicKey(final String org) throws IOException {
        requireFlavor("agents/get-org-public-key", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(GET_ORG_PUBLIC_KEY, org), GitHubActionsPublicKey.class);
    }

    /**
     * Get org secret ({@code GET /orgs/{org}/agents/secrets/{secret_name}}).
     *
     * @param org the org
     * @param secretName the secret name
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} or {@code secretName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubOrganizationActionsSecret> getOrgSecret(final String org, final String secretName)
            throws IOException {
        requireFlavor("agents/get-org-secret", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        return caller.find(get(GET_ORG_SECRET, org, secretName), GitHubOrganizationActionsSecret.class);
    }

    /**
     * Create or update org secret ({@code PUT /orgs/{org}/agents/secrets/{secret_name}}).
     *
     * @param org the org
     * @param secretName the secret name
     * @param payload the request body
     * @return {@link HttpUpsertOutcome#CREATED} when GitHub created the resource (HTTP 201),
     *     {@link HttpUpsertOutcome#UPDATED} when it replaced an existing one (HTTP 204)
     * @throws IllegalArgumentException if {@code org} or {@code secretName} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public HttpUpsertOutcome createOrUpdateOrgSecret(
            final String org, final String secretName, final GitHubCreateOrUpdateOrgSecretPayload payload)
            throws IOException {
        requireFlavor("agents/create-or-update-org-secret", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.upsert(caller.json(put(GET_ORG_SECRET, org, secretName), payload));
    }

    /**
     * Delete org secret ({@code DELETE /orgs/{org}/agents/secrets/{secret_name}}).
     *
     * @param org the org
     * @param secretName the secret name
     * @throws IllegalArgumentException if {@code org} or {@code secretName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteOrgSecret(final String org, final String secretName) throws IOException {
        requireFlavor("agents/delete-org-secret", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        caller.send(delete(GET_ORG_SECRET, org, secretName));
    }

    /**
     * List selected repos for org secret ({@code GET /orgs/{org}/agents/secrets/{secret_name}/repositories}).
     *
     * @param org the org
     * @param secretName the secret name
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code secretName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubMinimalRepository> listSelectedReposForOrgSecret(final String org, final String secretName)
            throws IOException {
        return listSelectedReposForOrgSecret(org, secretName, GitHubPageRequest.byPage());
    }

    /**
     * List selected repos for org secret ({@code GET /orgs/{org}/agents/secrets/{secret_name}/repositories}).
     *
     * @param org the org
     * @param secretName the secret name
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code secretName} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubMinimalRepository> listSelectedReposForOrgSecret(
            final String org, final String secretName, final GitHubPageRequest request) throws IOException {
        requireFlavor("agents/list-selected-repos-for-org-secret", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_SELECTED_REPOS_FOR_ORG_SECRET,
                Map.of(),
                request,
                ORG_SECRET_SELECTED_REPOSITORIES_PAGE_SPEC,
                org,
                secretName);
    }

    /**
     * Set selected repos for org secret ({@code PUT /orgs/{org}/agents/secrets/{secret_name}/repositories}).
     *
     * @param org the org
     * @param secretName the secret name
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} or {@code secretName} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void setSelectedReposForOrgSecret(
            final String org, final String secretName, final GitHubSetSelectedReposForOrgSecretPayload payload)
            throws IOException {
        requireFlavor("agents/set-selected-repos-for-org-secret", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(LIST_SELECTED_REPOS_FOR_ORG_SECRET, org, secretName), payload));
    }

    /**
     * Add selected repo to org secret ({@code PUT
     * /orgs/{org}/agents/secrets/{secret_name}/repositories/{repository_id}}).
     *
     * @param org the org
     * @param secretName the secret name
     * @param repositoryId the repository id
     * @throws IllegalArgumentException if {@code org} or {@code secretName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void addSelectedRepoToOrgSecret(final String org, final String secretName, final long repositoryId)
            throws IOException {
        requireFlavor("agents/add-selected-repo-to-org-secret", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        caller.send(put(ADD_SELECTED_REPO_TO_ORG_SECRET, org, secretName, repositoryId));
    }

    /**
     * Remove selected repo from org secret ({@code DELETE
     * /orgs/{org}/agents/secrets/{secret_name}/repositories/{repository_id}}).
     *
     * @param org the org
     * @param secretName the secret name
     * @param repositoryId the repository id
     * @throws IllegalArgumentException if {@code org} or {@code secretName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void removeSelectedRepoFromOrgSecret(final String org, final String secretName, final long repositoryId)
            throws IOException {
        requireFlavor("agents/remove-selected-repo-from-org-secret", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        caller.send(delete(ADD_SELECTED_REPO_TO_ORG_SECRET, org, secretName, repositoryId));
    }

    /**
     * List repo organization secrets ({@code GET /repos/{owner}/{repo}/agents/organization-secrets}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubActionsSecret> listRepoOrganizationSecrets(final String owner, final String repo)
            throws IOException {
        return listRepoOrganizationSecrets(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List repo organization secrets ({@code GET /repos/{owner}/{repo}/agents/organization-secrets}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubActionsSecret> listRepoOrganizationSecrets(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireFlavor("agents/list-repo-organization-secrets", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_REPO_ORGANIZATION_SECRETS, Map.of(), request, REPO_ORGANIZATION_SECRETS_PAGE_SPEC, owner, repo);
    }

    /**
     * List repo secrets ({@code GET /repos/{owner}/{repo}/agents/secrets}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubActionsSecret> listRepoSecrets(final String owner, final String repo) throws IOException {
        return listRepoSecrets(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List repo secrets ({@code GET /repos/{owner}/{repo}/agents/secrets}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubActionsSecret> listRepoSecrets(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireFlavor("agents/list-repo-secrets", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_REPO_SECRETS, Map.of(), request, ACTIONS_SECRETS_PAGE_SPEC, owner, repo);
    }

    /**
     * Get repo public key ({@code GET /repos/{owner}/{repo}/agents/secrets/public-key}).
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
    public GitHubActionsPublicKey getRepoPublicKey(final String owner, final String repo) throws IOException {
        requireFlavor("agents/get-repo-public-key", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(get(GET_REPO_PUBLIC_KEY, owner, repo), GitHubActionsPublicKey.class);
    }

    /**
     * Get repo secret ({@code GET /repos/{owner}/{repo}/agents/secrets/{secret_name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param secretName the secret name
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code secretName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubActionsSecret> getRepoSecret(final String owner, final String repo, final String secretName)
            throws IOException {
        requireFlavor("agents/get-repo-secret", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        return caller.find(get(GET_REPO_SECRET, owner, repo, secretName), GitHubActionsSecret.class);
    }

    /**
     * Create or update repo secret ({@code PUT /repos/{owner}/{repo}/agents/secrets/{secret_name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param secretName the secret name
     * @param payload the request body
     * @return {@link HttpUpsertOutcome#CREATED} when GitHub created the resource (HTTP 201),
     *     {@link HttpUpsertOutcome#UPDATED} when it replaced an existing one (HTTP 204)
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code secretName} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public HttpUpsertOutcome createOrUpdateRepoSecret(
            final String owner,
            final String repo,
            final String secretName,
            final GitHubCreateOrUpdateRepoSecretPayload payload)
            throws IOException {
        requireFlavor("agents/create-or-update-repo-secret", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.upsert(caller.json(put(GET_REPO_SECRET, owner, repo, secretName), payload));
    }

    /**
     * Delete repo secret ({@code DELETE /repos/{owner}/{repo}/agents/secrets/{secret_name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param secretName the secret name
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code secretName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteRepoSecret(final String owner, final String repo, final String secretName) throws IOException {
        requireFlavor("agents/delete-repo-secret", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        caller.send(delete(GET_REPO_SECRET, owner, repo, secretName));
    }
}
