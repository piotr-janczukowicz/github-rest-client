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

public final class GitHubUsersKeysApi extends GitHubResourceApi {
    private static final PathTemplate LIST_PUBLIC_SSH_KEYS_FOR_AUTHENTICATED_U = PathTemplate.of("/user/keys");
    private static final PathTemplate GET_PUBLIC_SSH_KEY_FOR_AUTHENTICATED_USE = PathTemplate.of("/user/keys/{key_id}");
    private static final PathTemplate LIST_PUBLIC_KEYS_FOR_USER = PathTemplate.of("/users/{username}/keys");
    private static final JsonType<List<GitHubKey>> KEY_LIST_TYPE = JsonTypes.listOf(GitHubKey.class);
    private static final JsonType<List<GitHubKeySimple>> KEY_SIMPLE_LIST_TYPE = JsonTypes.listOf(GitHubKeySimple.class);
    private static final GitHubListSpec<GitHubKey> KEY_SPEC = GitHubListSpec.pages(KEY_LIST_TYPE);
    private static final GitHubListSpec<GitHubKeySimple> KEY_SIMPLE_SPEC = GitHubListSpec.pages(KEY_SIMPLE_LIST_TYPE);

    public GitHubUsersKeysApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List public ssh keys for authenticated user ({@code GET /user/keys}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubKey> listPublicSshKeysForAuthenticatedUser() throws IOException {
        return listPublicSshKeysForAuthenticatedUser(GitHubPageRequest.byPage());
    }

    /**
     * List public ssh keys for authenticated user ({@code GET /user/keys}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubKey> listPublicSshKeysForAuthenticatedUser(final GitHubPageRequest request)
            throws IOException {
        requireNonNull(request, "request");
        return pageList(LIST_PUBLIC_SSH_KEYS_FOR_AUTHENTICATED_U, Map.of(), request, KEY_SPEC);
    }

    /**
     * Create public ssh key for authenticated user ({@code POST /user/keys}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubKey createPublicSshKeyForAuthenticatedUser(final GitHubCreatePublicSshKeyPayload payload)
            throws IOException {
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST_PUBLIC_SSH_KEYS_FOR_AUTHENTICATED_U), payload), GitHubKey.class);
    }

    /**
     * Get public ssh key for authenticated user ({@code GET /user/keys/{key_id}}).
     *
     * @param keyId the key_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubKey> getPublicSshKeyForAuthenticatedUser(final long keyId) throws IOException {
        return caller.find(get(GET_PUBLIC_SSH_KEY_FOR_AUTHENTICATED_USE, keyId), GitHubKey.class);
    }

    /**
     * Delete public ssh key for authenticated user ({@code DELETE /user/keys/{key_id}}).
     *
     * @param keyId the key_id
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deletePublicSshKeyForAuthenticatedUser(final long keyId) throws IOException {
        caller.send(delete(GET_PUBLIC_SSH_KEY_FOR_AUTHENTICATED_USE, keyId));
    }

    /**
     * List public keys for user ({@code GET /users/{username}/keys}).
     *
     * @param username the username
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubKeySimple> listPublicKeysForUser(final String username) throws IOException {
        return listPublicKeysForUser(username, GitHubPageRequest.byPage());
    }

    /**
     * List public keys for user ({@code GET /users/{username}/keys}).
     *
     * @param username the username
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubKeySimple> listPublicKeysForUser(final String username, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(username, "username");
        requireNonNull(request, "request");
        return pageList(LIST_PUBLIC_KEYS_FOR_USER, Map.of(), request, KEY_SIMPLE_SPEC, username);
    }
}
