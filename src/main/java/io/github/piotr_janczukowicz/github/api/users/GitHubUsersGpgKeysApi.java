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

public final class GitHubUsersGpgKeysApi extends GitHubResourceApi {
    private static final PathTemplate LIST_GPG_KEYS_FOR_AUTHENTICATED_USER = PathTemplate.of("/user/gpg_keys");
    private static final PathTemplate GET_GPG_KEY_FOR_AUTHENTICATED_USER =
            PathTemplate.of("/user/gpg_keys/{gpg_key_id}");
    private static final PathTemplate LIST_GPG_KEYS_FOR_USER = PathTemplate.of("/users/{username}/gpg_keys");
    private static final JsonType<List<GitHubGpgKey>> GPG_KEY_LIST_TYPE = JsonTypes.listOf(GitHubGpgKey.class);
    private static final GitHubListSpec<GitHubGpgKey> GPG_KEY_SPEC = GitHubListSpec.pages(GPG_KEY_LIST_TYPE);

    public GitHubUsersGpgKeysApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List gpg keys for authenticated user ({@code GET /user/gpg_keys}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubGpgKey> listGpgKeysForAuthenticatedUser() throws IOException {
        return listGpgKeysForAuthenticatedUser(GitHubPageRequest.byPage());
    }

    /**
     * List gpg keys for authenticated user ({@code GET /user/gpg_keys}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubGpgKey> listGpgKeysForAuthenticatedUser(final GitHubPageRequest request)
            throws IOException {
        requireNonNull(request, "request");
        return pageList(LIST_GPG_KEYS_FOR_AUTHENTICATED_USER, Map.of(), request, GPG_KEY_SPEC);
    }

    /**
     * Create gpg key for authenticated user ({@code POST /user/gpg_keys}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubGpgKey createGpgKeyForAuthenticatedUser(final GitHubCreateGpgKeyPayload payload) throws IOException {
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST_GPG_KEYS_FOR_AUTHENTICATED_USER), payload), GitHubGpgKey.class);
    }

    /**
     * Get gpg key for authenticated user ({@code GET /user/gpg_keys/{gpg_key_id}}).
     *
     * @param gpgKeyId the gpg_key_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubGpgKey> getGpgKeyForAuthenticatedUser(final long gpgKeyId) throws IOException {
        return caller.find(get(GET_GPG_KEY_FOR_AUTHENTICATED_USER, gpgKeyId), GitHubGpgKey.class);
    }

    /**
     * Delete gpg key for authenticated user ({@code DELETE /user/gpg_keys/{gpg_key_id}}).
     *
     * @param gpgKeyId the gpg_key_id
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteGpgKeyForAuthenticatedUser(final long gpgKeyId) throws IOException {
        caller.send(delete(GET_GPG_KEY_FOR_AUTHENTICATED_USER, gpgKeyId));
    }

    /**
     * List gpg keys for user ({@code GET /users/{username}/gpg_keys}).
     *
     * @param username the username
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubGpgKey> listGpgKeysForUser(final String username) throws IOException {
        return listGpgKeysForUser(username, GitHubPageRequest.byPage());
    }

    /**
     * List gpg keys for user ({@code GET /users/{username}/gpg_keys}).
     *
     * @param username the username
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubGpgKey> listGpgKeysForUser(final String username, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(username, "username");
        requireNonNull(request, "request");
        return pageList(LIST_GPG_KEYS_FOR_USER, Map.of(), request, GPG_KEY_SPEC, username);
    }
}
