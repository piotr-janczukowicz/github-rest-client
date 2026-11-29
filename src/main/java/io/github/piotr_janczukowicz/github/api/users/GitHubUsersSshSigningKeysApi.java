package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.pagination.GitHubListSpec;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class GitHubUsersSshSigningKeysApi extends GitHubResourceApi {
    private static final PathTemplate LIST_SSH_SIGNING_KEYS_FOR_AUTHENTICATED =
            PathTemplate.of("/user/ssh_signing_keys");
    private static final PathTemplate GET_SSH_SIGNING_KEY_FOR_AUTHENTICATED_US =
            PathTemplate.of("/user/ssh_signing_keys/{ssh_signing_key_id}");
    private static final PathTemplate LIST_SSH_SIGNING_KEYS_FOR_USER =
            PathTemplate.of("/users/{username}/ssh_signing_keys");
    private static final JsonType<List<GitHubSshSigningKey>> SSH_SIGNING_KEY_LIST_TYPE =
            JsonTypes.listOf(GitHubSshSigningKey.class);
    private static final GitHubListSpec<GitHubSshSigningKey> SSH_SIGNING_KEY_SPEC =
            GitHubListSpec.pages(SSH_SIGNING_KEY_LIST_TYPE);

    public GitHubUsersSshSigningKeysApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List ssh signing keys for authenticated user ({@code GET /user/ssh_signing_keys}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSshSigningKey> listSshSigningKeysForAuthenticatedUser() throws IOException {
        return listSshSigningKeysForAuthenticatedUser(GitHubPageRequest.byPage());
    }

    /**
     * List ssh signing keys for authenticated user ({@code GET /user/ssh_signing_keys}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSshSigningKey> listSshSigningKeysForAuthenticatedUser(final GitHubPageRequest request)
            throws IOException {
        requireNonNull(request, "request");
        return pageList(LIST_SSH_SIGNING_KEYS_FOR_AUTHENTICATED, Map.of(), request, SSH_SIGNING_KEY_SPEC);
    }

    /**
     * Create ssh signing key for authenticated user ({@code POST /user/ssh_signing_keys}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubSshSigningKey createSshSigningKeyForAuthenticatedUser(final GitHubCreateSshSigningKeyPayload payload)
            throws IOException {
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(LIST_SSH_SIGNING_KEYS_FOR_AUTHENTICATED), payload), GitHubSshSigningKey.class);
    }

    /**
     * Get ssh signing key for authenticated user ({@code GET /user/ssh_signing_keys/{ssh_signing_key_id}}).
     *
     * @param sshSigningKeyId the ssh_signing_key_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubSshSigningKey> getSshSigningKeyForAuthenticatedUser(final long sshSigningKeyId)
            throws IOException {
        return caller.find(get(GET_SSH_SIGNING_KEY_FOR_AUTHENTICATED_US, sshSigningKeyId), GitHubSshSigningKey.class);
    }

    /**
     * Delete ssh signing key for authenticated user ({@code DELETE /user/ssh_signing_keys/{ssh_signing_key_id}}).
     *
     * @param sshSigningKeyId the ssh_signing_key_id
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteSshSigningKeyForAuthenticatedUser(final long sshSigningKeyId) throws IOException {
        caller.send(delete(GET_SSH_SIGNING_KEY_FOR_AUTHENTICATED_US, sshSigningKeyId));
    }

    /**
     * List ssh signing keys for user ({@code GET /users/{username}/ssh_signing_keys}).
     *
     * @param username the username
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSshSigningKey> listSshSigningKeysForUser(final String username) throws IOException {
        return listSshSigningKeysForUser(username, GitHubPageRequest.byPage());
    }

    /**
     * List ssh signing keys for user ({@code GET /users/{username}/ssh_signing_keys}).
     *
     * @param username the username
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSshSigningKey> listSshSigningKeysForUser(
            final String username, final GitHubPageRequest request) throws IOException {
        requireNotBlank(username, "username");
        requireNonNull(request, "request");
        return pageList(LIST_SSH_SIGNING_KEYS_FOR_USER, Map.of(), request, SSH_SIGNING_KEY_SPEC, username);
    }
}
