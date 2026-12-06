package io.github.piotr_janczukowicz.github.api.codespaces;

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
import io.github.piotr_janczukowicz.http.HttpUpsertOutcome;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public final class GitHubCodespacesRepositorySecretsApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_SECRETNAME = "secretName";
    private static final PathTemplate LIST_REPO_SECRETS = PathTemplate.of("/repos/{owner}/{repo}/codespaces/secrets");
    private static final PathTemplate GET_REPO_PUBLIC_KEY =
            PathTemplate.of("/repos/{owner}/{repo}/codespaces/secrets/public-key");
    private static final PathTemplate GET_REPO_SECRET =
            PathTemplate.of("/repos/{owner}/{repo}/codespaces/secrets/{secret_name}");
    private static final GitHubListSpec<GitHubRepoCodespacesSecret> REPO_CODESPACES_SECRETS_PAGE_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubRepoCodespacesSecretsPage.class,
                    GitHubRepoCodespacesSecretsPage::secrets,
                    GitHubRepoCodespacesSecretsPage::totalCount);

    public GitHubCodespacesRepositorySecretsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List repo secrets ({@code GET /repos/{owner}/{repo}/codespaces/secrets}).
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
    public GitHubPage<GitHubRepoCodespacesSecret> listRepoSecrets(final String owner, final String repo)
            throws IOException {
        return listRepoSecrets(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List repo secrets ({@code GET /repos/{owner}/{repo}/codespaces/secrets}).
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
    public GitHubPage<GitHubRepoCodespacesSecret> listRepoSecrets(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireFlavor("codespaces/list-repo-secrets", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, "request");
        return list(LIST_REPO_SECRETS, Map.of(), request, REPO_CODESPACES_SECRETS_PAGE_SPEC, owner, repo);
    }

    /**
     * Get repo public key ({@code GET /repos/{owner}/{repo}/codespaces/secrets/public-key}).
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
    public GitHubCodespacesPublicKey getRepoPublicKey(final String owner, final String repo) throws IOException {
        requireFlavor("codespaces/get-repo-public-key", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(get(GET_REPO_PUBLIC_KEY, owner, repo), GitHubCodespacesPublicKey.class);
    }

    /**
     * Get repo secret ({@code GET /repos/{owner}/{repo}/codespaces/secrets/{secret_name}}).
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
    public Optional<GitHubRepoCodespacesSecret> getRepoSecret(
            final String owner, final String repo, final String secretName) throws IOException {
        requireFlavor("codespaces/get-repo-secret", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        return caller.find(get(GET_REPO_SECRET, owner, repo, secretName), GitHubRepoCodespacesSecret.class);
    }

    /**
     * Create or update repo secret ({@code PUT /repos/{owner}/{repo}/codespaces/secrets/{secret_name}}).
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
        requireFlavor("codespaces/create-or-update-repo-secret", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        requireNonNull(payload, "payload");
        return caller.upsert(caller.json(put(GET_REPO_SECRET, owner, repo, secretName), payload));
    }

    /**
     * Delete repo secret ({@code DELETE /repos/{owner}/{repo}/codespaces/secrets/{secret_name}}).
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
        requireFlavor("codespaces/delete-repo-secret", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        caller.send(delete(GET_REPO_SECRET, owner, repo, secretName));
    }
}
