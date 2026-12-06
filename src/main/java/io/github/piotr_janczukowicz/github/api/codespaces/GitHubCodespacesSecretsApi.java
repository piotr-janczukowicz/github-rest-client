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

public final class GitHubCodespacesSecretsApi extends GitHubResourceApi {
    private static final String PARAM_SECRETNAME = "secretName";
    private static final PathTemplate LIST_SECRETS_FOR_AUTHENTICATED_USER = PathTemplate.of("/user/codespaces/secrets");
    private static final PathTemplate GET_PUBLIC_KEY_FOR_AUTHENTICATED_USER =
            PathTemplate.of("/user/codespaces/secrets/public-key");
    private static final PathTemplate GET_SECRET_FOR_AUTHENTICATED_USER =
            PathTemplate.of("/user/codespaces/secrets/{secret_name}");
    private static final PathTemplate LIST_REPOSITORIES_FOR_SECRET_FOR_AUTHENT =
            PathTemplate.of("/user/codespaces/secrets/{secret_name}/repositories");
    private static final PathTemplate ADD_REPOSITORY_FOR_SECRET_FOR_AUTHENTICA =
            PathTemplate.of("/user/codespaces/secrets/{secret_name}/repositories/{repository_id}");
    private static final GitHubListSpec<GitHubCodespacesSecret> CODESPACES_SECRETS_PAGE_SPEC = GitHubListSpec.wrapped(
            Set.of(GitHubPageRequestKind.PAGE),
            GitHubCodespacesSecretsPage.class,
            GitHubCodespacesSecretsPage::secrets,
            GitHubCodespacesSecretsPage::totalCount);

    public GitHubCodespacesSecretsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List secrets for authenticated user ({@code GET /user/codespaces/secrets}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubCodespacesSecret> listSecretsForAuthenticatedUser() throws IOException {
        return listSecretsForAuthenticatedUser(GitHubPageRequest.byPage());
    }

    /**
     * List secrets for authenticated user ({@code GET /user/codespaces/secrets}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubCodespacesSecret> listSecretsForAuthenticatedUser(final GitHubPageRequest request)
            throws IOException {
        requireFlavor("codespaces/list-secrets-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNonNull(request, "request");
        return list(LIST_SECRETS_FOR_AUTHENTICATED_USER, Map.of(), request, CODESPACES_SECRETS_PAGE_SPEC);
    }

    /**
     * Get public key for authenticated user ({@code GET /user/codespaces/secrets/public-key}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCodespacesUserPublicKey getPublicKeyForAuthenticatedUser() throws IOException {
        requireFlavor("codespaces/get-public-key-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        return caller.fetch(get(GET_PUBLIC_KEY_FOR_AUTHENTICATED_USER), GitHubCodespacesUserPublicKey.class);
    }

    /**
     * Get secret for authenticated user ({@code GET /user/codespaces/secrets/{secret_name}}).
     *
     * @param secretName the secret name
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code secretName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubCodespacesSecret> getSecretForAuthenticatedUser(final String secretName) throws IOException {
        requireFlavor("codespaces/get-secret-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        return caller.find(get(GET_SECRET_FOR_AUTHENTICATED_USER, secretName), GitHubCodespacesSecret.class);
    }

    /**
     * Create or update secret for authenticated user ({@code PUT /user/codespaces/secrets/{secret_name}}).
     *
     * @param secretName the secret name
     * @param payload the request body
     * @return {@link HttpUpsertOutcome#CREATED} when GitHub created the resource (HTTP 201),
     *     {@link HttpUpsertOutcome#UPDATED} when it replaced an existing one (HTTP 204)
     * @throws IllegalArgumentException if {@code secretName} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public HttpUpsertOutcome createOrUpdateSecretForAuthenticatedUser(
            final String secretName, final GitHubCreateOrUpdateSecretForAuthenticatedUserPayload payload)
            throws IOException {
        requireFlavor(
                "codespaces/create-or-update-secret-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        requireNonNull(payload, "payload");
        return caller.upsert(caller.json(put(GET_SECRET_FOR_AUTHENTICATED_USER, secretName), payload));
    }

    /**
     * Delete secret for authenticated user ({@code DELETE /user/codespaces/secrets/{secret_name}}).
     *
     * @param secretName the secret name
     * @throws IllegalArgumentException if {@code secretName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteSecretForAuthenticatedUser(final String secretName) throws IOException {
        requireFlavor("codespaces/delete-secret-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        caller.send(delete(GET_SECRET_FOR_AUTHENTICATED_USER, secretName));
    }

    /**
     * List repositories for secret for authenticated user ({@code GET
     * /user/codespaces/secrets/{secret_name}/repositories}).
     *
     * @param secretName the secret name
     * @return the resource
     * @throws IllegalArgumentException if {@code secretName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCodespacesSelectedRepositoriesPage listRepositoriesForSecretForAuthenticatedUser(
            final String secretName) throws IOException {
        requireFlavor(
                "codespaces/list-repositories-for-secret-for-authenticated-user",
                GitHubFlavor.CLOUD,
                GitHubFlavor.GHEC);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        return caller.fetch(
                get(LIST_REPOSITORIES_FOR_SECRET_FOR_AUTHENT, secretName),
                GitHubCodespacesSelectedRepositoriesPage.class);
    }

    /**
     * Set repositories for secret for authenticated user ({@code PUT
     * /user/codespaces/secrets/{secret_name}/repositories}).
     *
     * @param secretName the secret name
     * @param payload the request body
     * @throws IllegalArgumentException if {@code secretName} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void setRepositoriesForSecretForAuthenticatedUser(
            final String secretName, final GitHubSetRepositoriesForSecretForAuthenticatedUserPayload payload)
            throws IOException {
        requireFlavor(
                "codespaces/set-repositories-for-secret-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        requireNonNull(payload, "payload");
        caller.send(caller.json(put(LIST_REPOSITORIES_FOR_SECRET_FOR_AUTHENT, secretName), payload));
    }

    /**
     * Add repository for secret for authenticated user ({@code PUT
     * /user/codespaces/secrets/{secret_name}/repositories/{repository_id}}).
     *
     * @param secretName the secret name
     * @param repositoryId the repository id
     * @throws IllegalArgumentException if {@code secretName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void addRepositoryForSecretForAuthenticatedUser(final String secretName, final long repositoryId)
            throws IOException {
        requireFlavor(
                "codespaces/add-repository-for-secret-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        caller.send(put(ADD_REPOSITORY_FOR_SECRET_FOR_AUTHENTICA, secretName, repositoryId));
    }

    /**
     * Remove repository for secret for authenticated user ({@code DELETE
     * /user/codespaces/secrets/{secret_name}/repositories/{repository_id}}).
     *
     * @param secretName the secret name
     * @param repositoryId the repository id
     * @throws IllegalArgumentException if {@code secretName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void removeRepositoryForSecretForAuthenticatedUser(final String secretName, final long repositoryId)
            throws IOException {
        requireFlavor(
                "codespaces/remove-repository-for-secret-for-authenticated-user",
                GitHubFlavor.CLOUD,
                GitHubFlavor.GHEC);
        requireNotBlank(secretName, PARAM_SECRETNAME);
        caller.send(delete(ADD_REPOSITORY_FOR_SECRET_FOR_AUTHENTICA, secretName, repositoryId));
    }
}
