package io.github.piotr_janczukowicz.github.api.codespaces;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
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

public final class GitHubCodespacesOrganizationSecretsApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final String PARAM_SECRETNAME = "secretName";
    private static final PathTemplate LIST_ORG_SECRETS = PathTemplate.of("/orgs/{org}/codespaces/secrets");
    private static final PathTemplate GET_ORG_PUBLIC_KEY = PathTemplate.of("/orgs/{org}/codespaces/secrets/public-key");
    private static final PathTemplate GET_ORG_SECRET = PathTemplate.of("/orgs/{org}/codespaces/secrets/{secret_name}");
    private static final PathTemplate LIST_SELECTED_REPOS_FOR_ORG_SECRET =
            PathTemplate.of("/orgs/{org}/codespaces/secrets/{secret_name}/repositories");
    private static final PathTemplate ADD_SELECTED_REPO_TO_ORG_SECRET =
            PathTemplate.of("/orgs/{org}/codespaces/secrets/{secret_name}/repositories/{repository_id}");
    private static final GitHubListSpec<GitHubCodespacesOrgSecret> ORG_CODESPACES_SECRETS_PAGE_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubOrgCodespacesSecretsPage.class,
                    GitHubOrgCodespacesSecretsPage::secrets,
                    GitHubOrgCodespacesSecretsPage::totalCount);
    private static final GitHubListSpec<GitHubMinimalRepository> CODESPACES_SELECTED_REPOSITORIES_PAGE_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubCodespacesSelectedRepositoriesPage.class,
                    GitHubCodespacesSelectedRepositoriesPage::repositories,
                    GitHubCodespacesSelectedRepositoriesPage::totalCount);

    public GitHubCodespacesOrganizationSecretsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List org secrets ({@code GET /orgs/{org}/codespaces/secrets}).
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
    public GitHubPage<GitHubCodespacesOrgSecret> listOrgSecrets(final String org) throws IOException {
        return listOrgSecrets(org, GitHubPageRequest.byPage());
    }

    /**
     * List org secrets ({@code GET /orgs/{org}/codespaces/secrets}).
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
    public GitHubPage<GitHubCodespacesOrgSecret> listOrgSecrets(final String org, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("codespaces/list-org-secrets", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, "request");
        return list(LIST_ORG_SECRETS, Map.of(), request, ORG_CODESPACES_SECRETS_PAGE_SPEC, org);
    }

    /**
     * Get org public key ({@code GET /orgs/{org}/codespaces/secrets/public-key}).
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
    public GitHubCodespacesPublicKey getOrgPublicKey(final String org) throws IOException {
        requireFlavor("codespaces/get-org-public-key", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(GET_ORG_PUBLIC_KEY, org), GitHubCodespacesPublicKey.class);
    }

    /**
     * Get org secret ({@code GET /orgs/{org}/codespaces/secrets/{secret_name}}).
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
    public Optional<GitHubCodespacesOrgSecret> getOrgSecret(final String org, final String secretName)
            throws IOException {
        requireFlavor("codespaces/get-org-secret", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        return caller.find(get(GET_ORG_SECRET, org, secretName), GitHubCodespacesOrgSecret.class);
    }

    /**
     * Create or update org secret ({@code PUT /orgs/{org}/codespaces/secrets/{secret_name}}).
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
        requireFlavor("codespaces/create-or-update-org-secret", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        requireNonNull(payload, "payload");
        return caller.upsert(caller.json(put(GET_ORG_SECRET, org, secretName), payload));
    }

    /**
     * Delete org secret ({@code DELETE /orgs/{org}/codespaces/secrets/{secret_name}}).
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
        requireFlavor("codespaces/delete-org-secret", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        caller.send(delete(GET_ORG_SECRET, org, secretName));
    }

    /**
     * List selected repos for org secret ({@code GET /orgs/{org}/codespaces/secrets/{secret_name}/repositories}).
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
     * List selected repos for org secret ({@code GET /orgs/{org}/codespaces/secrets/{secret_name}/repositories}).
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
        requireFlavor("codespaces/list-selected-repos-for-org-secret", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        requireNonNull(request, "request");
        return list(
                LIST_SELECTED_REPOS_FOR_ORG_SECRET,
                Map.of(),
                request,
                CODESPACES_SELECTED_REPOSITORIES_PAGE_SPEC,
                org,
                secretName);
    }

    /**
     * Set selected repos for org secret ({@code PUT /orgs/{org}/codespaces/secrets/{secret_name}/repositories}).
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
        requireFlavor("codespaces/set-selected-repos-for-org-secret", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        requireNonNull(payload, "payload");
        caller.send(caller.json(put(LIST_SELECTED_REPOS_FOR_ORG_SECRET, org, secretName), payload));
    }

    /**
     * Add selected repo to org secret ({@code PUT
     * /orgs/{org}/codespaces/secrets/{secret_name}/repositories/{repository_id}}).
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
        requireFlavor("codespaces/add-selected-repo-to-org-secret", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        caller.send(put(ADD_SELECTED_REPO_TO_ORG_SECRET, org, secretName, repositoryId));
    }

    /**
     * Remove selected repo from org secret ({@code DELETE
     * /orgs/{org}/codespaces/secrets/{secret_name}/repositories/{repository_id}}).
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
        requireFlavor("codespaces/remove-selected-repo-from-org-secret", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        caller.send(delete(ADD_SELECTED_REPO_TO_ORG_SECRET, org, secretName, repositoryId));
    }
}
