package io.github.piotr_janczukowicz.github.api.dependabot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.pagination.GitHubListSpec;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKindValidators;
import io.github.piotr_janczukowicz.http.HttpUpsertOutcome;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;

public final class GitHubDependabotSecretsApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final String PARAM_SECRETNAME = "secretName";
    private static final PathTemplate LIST_ORG_SECRETS = PathTemplate.of("/orgs/{org}/dependabot/secrets");
    private static final PathTemplate GET_ORG_PUBLIC_KEY = PathTemplate.of("/orgs/{org}/dependabot/secrets/public-key");
    private static final PathTemplate GET_ORG_SECRET = PathTemplate.of("/orgs/{org}/dependabot/secrets/{secret_name}");
    private static final PathTemplate LIST_SELECTED_REPOS_FOR_ORG_SECRET =
            PathTemplate.of("/orgs/{org}/dependabot/secrets/{secret_name}/repositories");
    private static final PathTemplate ADD_SELECTED_REPO_TO_ORG_SECRET =
            PathTemplate.of("/orgs/{org}/dependabot/secrets/{secret_name}/repositories/{repository_id}");
    private static final PathTemplate LIST_REPO_SECRETS = PathTemplate.of("/repos/{owner}/{repo}/dependabot/secrets");
    private static final PathTemplate GET_REPO_PUBLIC_KEY =
            PathTemplate.of("/repos/{owner}/{repo}/dependabot/secrets/public-key");
    private static final PathTemplate GET_REPO_SECRET =
            PathTemplate.of("/repos/{owner}/{repo}/dependabot/secrets/{secret_name}");
    private static final GitHubListSpec<GitHubOrgDependabotSecret> ORG_DEPENDABOT_SECRETS_PAGE_SPEC =
            GitHubListSpec.wrapped(
                    GitHubPageRequestKindValidators.PAGE,
                    GitHubOrgDependabotSecretsPage.class,
                    GitHubOrgDependabotSecretsPage::secrets,
                    GitHubOrgDependabotSecretsPage::totalCount);
    private static final GitHubListSpec<GitHubMinimalRepository> DEPENDABOT_SELECTED_REPOSITORIES_PAGE_SPEC =
            GitHubListSpec.wrapped(
                    GitHubPageRequestKindValidators.PAGE,
                    GitHubDependabotSelectedRepositoriesPage.class,
                    GitHubDependabotSelectedRepositoriesPage::repositories,
                    GitHubDependabotSelectedRepositoriesPage::totalCount);
    private static final GitHubListSpec<GitHubDependabotSecret> DEPENDABOT_SECRETS_PAGE_SPEC = GitHubListSpec.wrapped(
            GitHubPageRequestKindValidators.PAGE,
            GitHubDependabotSecretsPage.class,
            GitHubDependabotSecretsPage::secrets,
            GitHubDependabotSecretsPage::totalCount);

    public GitHubDependabotSecretsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List org secrets ({@code GET /orgs/{org}/dependabot/secrets}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrgDependabotSecret> listOrgSecrets(final String org) throws IOException {
        return listOrgSecrets(org, GitHubPageRequest.byPage());
    }

    /**
     * List org secrets ({@code GET /orgs/{org}/dependabot/secrets}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrgDependabotSecret> listOrgSecrets(final String org, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_ORG_SECRETS, Map.of(), request, ORG_DEPENDABOT_SECRETS_PAGE_SPEC, org);
    }

    /**
     * Get org public key ({@code GET /orgs/{org}/dependabot/secrets/public-key}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubDependabotPublicKey getOrgPublicKey(final String org) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(GET_ORG_PUBLIC_KEY, org), GitHubDependabotPublicKey.class);
    }

    /**
     * Get org secret ({@code GET /orgs/{org}/dependabot/secrets/{secret_name}}).
     *
     * @param org the org
     * @param secretName the secret_name
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} or {@code secretName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubOrgDependabotSecret> getOrgSecret(final String org, final String secretName)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        return caller.find(get(GET_ORG_SECRET, org, secretName), GitHubOrgDependabotSecret.class);
    }

    /**
     * Create or update org secret ({@code PUT /orgs/{org}/dependabot/secrets/{secret_name}}).
     *
     * @param org the org
     * @param secretName the secret_name
     * @param payload the request body
     * @return {@link HttpUpsertOutcome#CREATED} when GitHub created the resource (HTTP 201),
     *     {@link HttpUpsertOutcome#UPDATED} when it replaced an existing one (HTTP 204)
     * @throws IllegalArgumentException if {@code org} or {@code secretName} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public HttpUpsertOutcome createOrUpdateOrgSecret(
            final String org, final String secretName, final GitHubCreateOrUpdateOrgSecretPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.upsert(caller.json(put(GET_ORG_SECRET, org, secretName), payload));
    }

    /**
     * Delete org secret ({@code DELETE /orgs/{org}/dependabot/secrets/{secret_name}}).
     *
     * @param org the org
     * @param secretName the secret_name
     * @throws IllegalArgumentException if {@code org} or {@code secretName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteOrgSecret(final String org, final String secretName) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        caller.send(delete(GET_ORG_SECRET, org, secretName));
    }

    /**
     * List selected repos for org secret ({@code GET /orgs/{org}/dependabot/secrets/{secret_name}/repositories}).
     *
     * @param org the org
     * @param secretName the secret_name
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code secretName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listSelectedReposForOrgSecret(final String org, final String secretName)
            throws IOException {
        return listSelectedReposForOrgSecret(org, secretName, GitHubPageRequest.byPage());
    }

    /**
     * List selected repos for org secret ({@code GET /orgs/{org}/dependabot/secrets/{secret_name}/repositories}).
     *
     * @param org the org
     * @param secretName the secret_name
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code secretName} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> listSelectedReposForOrgSecret(
            final String org, final String secretName, final GitHubPageRequest request) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                LIST_SELECTED_REPOS_FOR_ORG_SECRET,
                Map.of(),
                request,
                DEPENDABOT_SELECTED_REPOSITORIES_PAGE_SPEC,
                org,
                secretName);
    }

    /**
     * Set selected repos for org secret ({@code PUT /orgs/{org}/dependabot/secrets/{secret_name}/repositories}).
     *
     * @param org the org
     * @param secretName the secret_name
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} or {@code secretName} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setSelectedReposForOrgSecret(
            final String org, final String secretName, final GitHubSetSelectedReposForOrgSecretPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(LIST_SELECTED_REPOS_FOR_ORG_SECRET, org, secretName), payload));
    }

    /**
     * Add selected repo to org secret ({@code PUT
     * /orgs/{org}/dependabot/secrets/{secret_name}/repositories/{repository_id}}).
     *
     * @param org the org
     * @param secretName the secret_name
     * @param repositoryId the repository_id
     * @throws IllegalArgumentException if {@code org} or {@code secretName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void addSelectedRepoToOrgSecret(final String org, final String secretName, final long repositoryId)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        caller.send(put(ADD_SELECTED_REPO_TO_ORG_SECRET, org, secretName, repositoryId));
    }

    /**
     * Remove selected repo from org secret ({@code DELETE
     * /orgs/{org}/dependabot/secrets/{secret_name}/repositories/{repository_id}}).
     *
     * @param org the org
     * @param secretName the secret_name
     * @param repositoryId the repository_id
     * @throws IllegalArgumentException if {@code org} or {@code secretName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void removeSelectedRepoFromOrgSecret(final String org, final String secretName, final long repositoryId)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        caller.send(delete(ADD_SELECTED_REPO_TO_ORG_SECRET, org, secretName, repositoryId));
    }

    /**
     * List repo secrets ({@code GET /repos/{owner}/{repo}/dependabot/secrets}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubDependabotSecret> listRepoSecrets(final String owner, final String repo)
            throws IOException {
        return listRepoSecrets(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List repo secrets ({@code GET /repos/{owner}/{repo}/dependabot/secrets}).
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
    public GitHubPage<GitHubDependabotSecret> listRepoSecrets(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_REPO_SECRETS, Map.of(), request, DEPENDABOT_SECRETS_PAGE_SPEC, owner, repo);
    }

    /**
     * Get repo public key ({@code GET /repos/{owner}/{repo}/dependabot/secrets/public-key}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubDependabotPublicKey getRepoPublicKey(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(get(GET_REPO_PUBLIC_KEY, owner, repo), GitHubDependabotPublicKey.class);
    }

    /**
     * Get repo secret ({@code GET /repos/{owner}/{repo}/dependabot/secrets/{secret_name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param secretName the secret_name
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code secretName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubDependabotSecret> getRepoSecret(
            final String owner, final String repo, final String secretName) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        return caller.find(get(GET_REPO_SECRET, owner, repo, secretName), GitHubDependabotSecret.class);
    }

    /**
     * Create or update repo secret ({@code PUT /repos/{owner}/{repo}/dependabot/secrets/{secret_name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param secretName the secret_name
     * @param payload the request body
     * @return {@link HttpUpsertOutcome#CREATED} when GitHub created the resource (HTTP 201),
     *     {@link HttpUpsertOutcome#UPDATED} when it replaced an existing one (HTTP 204)
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code secretName} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public HttpUpsertOutcome createOrUpdateRepoSecret(
            final String owner,
            final String repo,
            final String secretName,
            final GitHubCreateOrUpdateRepoSecretPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.upsert(caller.json(put(GET_REPO_SECRET, owner, repo, secretName), payload));
    }

    /**
     * Delete repo secret ({@code DELETE /repos/{owner}/{repo}/dependabot/secrets/{secret_name}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param secretName the secret_name
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code secretName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteRepoSecret(final String owner, final String repo, final String secretName) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        caller.send(delete(GET_REPO_SECRET, owner, repo, secretName));
    }
}
