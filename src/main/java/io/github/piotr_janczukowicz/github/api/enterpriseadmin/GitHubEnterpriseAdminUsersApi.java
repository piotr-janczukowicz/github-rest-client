package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorization;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public final class GitHubEnterpriseAdminUsersApi extends GitHubResourceApi {
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_USERNAME = "username";
    private static final PathTemplate LIST_PUBLIC_KEYS = PathTemplate.of("/admin/keys");
    private static final PathTemplate DELETE_PUBLIC_KEY = PathTemplate.of("/admin/keys/{key_ids}");
    private static final PathTemplate LIST_PERSONAL_ACCESS_TOKENS = PathTemplate.of("/admin/tokens");
    private static final PathTemplate DELETE_PERSONAL_ACCESS_TOKEN = PathTemplate.of("/admin/tokens/{token_id}");
    private static final PathTemplate CREATE_USER = PathTemplate.of("/admin/users");
    private static final PathTemplate UPDATE_USERNAME_FOR_USER = PathTemplate.of("/admin/users/{username}");
    private static final PathTemplate CREATE_IMPERSONATION_OAUTH_TOKEN =
            PathTemplate.of("/admin/users/{username}/authorizations");
    private static final PathTemplate PROMOTE_USER_TO_BE_SITE_ADMINISTRATOR =
            PathTemplate.of("/users/{username}/site_admin");
    private static final PathTemplate SUSPEND_USER = PathTemplate.of("/users/{username}/suspended");
    private static final JsonType<List<GitHubPublicKeyFull>> PUBLIC_KEY_FULL_LIST_TYPE =
            JsonTypes.listOf(GitHubPublicKeyFull.class);
    private static final JsonType<List<GitHubAuthorization>> AUTHORIZATION_LIST_TYPE =
            JsonTypes.listOf(GitHubAuthorization.class);
    private static final GitHubListSpec<GitHubPublicKeyFull> PUBLIC_KEY_FULL_SPEC =
            GitHubListSpec.pages(PUBLIC_KEY_FULL_LIST_TYPE);
    private static final GitHubListSpec<GitHubAuthorization> AUTHORIZATION_SPEC =
            GitHubListSpec.pages(AUTHORIZATION_LIST_TYPE);

    public GitHubEnterpriseAdminUsersApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List public keys ({@code GET /admin/keys}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubPublicKeyFull> listPublicKeys() throws IOException {
        return listPublicKeys(GitHubListPublicKeysFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List public keys ({@code GET /admin/keys}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubPublicKeyFull> listPublicKeys(final GitHubPageRequest request) throws IOException {
        return listPublicKeys(GitHubListPublicKeysFilter.empty(), request);
    }

    /**
     * List public keys ({@code GET /admin/keys}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubPublicKeyFull> listPublicKeys(final GitHubListPublicKeysFilter filter) throws IOException {
        return listPublicKeys(filter, GitHubPageRequest.byPage());
    }

    /**
     * List public keys ({@code GET /admin/keys}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubPublicKeyFull> listPublicKeys(
            final GitHubListPublicKeysFilter filter, final GitHubPageRequest request) throws IOException {
        requireFlavor("enterprise-admin/list-public-keys", GitHubFlavor.GHES);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(LIST_PUBLIC_KEYS, filter.toQueryParameters(), request, PUBLIC_KEY_FULL_SPEC);
    }

    /**
     * Delete public key ({@code DELETE /admin/keys/{key_ids}}).
     *
     * @param keyIds the key ids
     * @throws IllegalArgumentException if {@code keyIds} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void deletePublicKey(final String keyIds) throws IOException {
        requireFlavor("enterprise-admin/delete-public-key", GitHubFlavor.GHES);
        requireNotBlank(keyIds, "keyIds");
        caller.send(delete(DELETE_PUBLIC_KEY, keyIds));
    }

    /**
     * List personal access tokens ({@code GET /admin/tokens}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubAuthorization> listPersonalAccessTokens() throws IOException {
        return listPersonalAccessTokens(GitHubPageRequest.byPage());
    }

    /**
     * List personal access tokens ({@code GET /admin/tokens}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubAuthorization> listPersonalAccessTokens(final GitHubPageRequest request)
            throws IOException {
        requireFlavor("enterprise-admin/list-personal-access-tokens", GitHubFlavor.GHES);
        requireNonNull(request, "request");
        return list(LIST_PERSONAL_ACCESS_TOKENS, Map.of(), request, AUTHORIZATION_SPEC);
    }

    /**
     * Delete personal access token ({@code DELETE /admin/tokens/{token_id}}).
     *
     * @param tokenId the token id
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void deletePersonalAccessToken(final long tokenId) throws IOException {
        requireFlavor("enterprise-admin/delete-personal-access-token", GitHubFlavor.GHES);
        caller.send(delete(DELETE_PERSONAL_ACCESS_TOKEN, tokenId));
    }

    /**
     * Create user ({@code POST /admin/users}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubSimpleUser createUser(final GitHubCreateUserPayload payload) throws IOException {
        requireFlavor("enterprise-admin/create-user", GitHubFlavor.GHES);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(CREATE_USER), payload), GitHubSimpleUser.class);
    }

    /**
     * Update username for user ({@code PATCH /admin/users/{username}}).
     *
     * @param username the username
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubUpdateUsernameForUserResponse updateUsernameForUser(
            final String username, final GitHubUpdateUsernameForUserPayload payload) throws IOException {
        requireFlavor("enterprise-admin/update-username-for-user", GitHubFlavor.GHES);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(UPDATE_USERNAME_FOR_USER, username), payload),
                GitHubUpdateUsernameForUserResponse.class);
    }

    /**
     * Delete user ({@code DELETE /admin/users/{username}}).
     *
     * @param username the username
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void deleteUser(final String username) throws IOException {
        requireFlavor("enterprise-admin/delete-user", GitHubFlavor.GHES);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(delete(UPDATE_USERNAME_FOR_USER, username));
    }

    /**
     * Create impersonation oauth token ({@code POST /admin/users/{username}/authorizations}).
     *
     * @param username the username
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubAuthorization createImpersonationOAuthToken(
            final String username, final GitHubCreateImpersonationOAuthTokenPayload payload) throws IOException {
        requireFlavor("enterprise-admin/create-impersonation-o-auth-token", GitHubFlavor.GHES);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(CREATE_IMPERSONATION_OAUTH_TOKEN, username), payload), GitHubAuthorization.class);
    }

    /**
     * Delete impersonation oauth token ({@code DELETE /admin/users/{username}/authorizations}).
     *
     * @param username the username
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void deleteImpersonationOAuthToken(final String username) throws IOException {
        requireFlavor("enterprise-admin/delete-impersonation-o-auth-token", GitHubFlavor.GHES);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(delete(CREATE_IMPERSONATION_OAUTH_TOKEN, username));
    }

    /**
     * Promote user to be site administrator ({@code PUT /users/{username}/site_admin}).
     *
     * @param username the username
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void promoteUserToBeSiteAdministrator(final String username) throws IOException {
        requireFlavor("enterprise-admin/promote-user-to-be-site-administrator", GitHubFlavor.GHES);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(put(PROMOTE_USER_TO_BE_SITE_ADMINISTRATOR, username));
    }

    /**
     * Demote site administrator ({@code DELETE /users/{username}/site_admin}).
     *
     * @param username the username
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void demoteSiteAdministrator(final String username) throws IOException {
        requireFlavor("enterprise-admin/demote-site-administrator", GitHubFlavor.GHES);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(delete(PROMOTE_USER_TO_BE_SITE_ADMINISTRATOR, username));
    }

    /**
     * Suspend user ({@code PUT /users/{username}/suspended}).
     *
     * @param username the username
     * @param payload the request body
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void suspendUser(final String username, final GitHubSuspendUserPayload payload) throws IOException {
        requireFlavor("enterprise-admin/suspend-user", GitHubFlavor.GHES);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(SUSPEND_USER, username), payload));
    }

    /**
     * Suspend user ({@code PUT /users/{username}/suspended}).
     *
     * @param username the username
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void suspendUser(final String username) throws IOException {
        requireFlavor("enterprise-admin/suspend-user", GitHubFlavor.GHES);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(put(SUSPEND_USER, username));
    }

    /**
     * Unsuspend user ({@code DELETE /users/{username}/suspended}).
     *
     * @param username the username
     * @param payload the request body
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void unsuspendUser(final String username, final GitHubUnsuspendUserPayload payload) throws IOException {
        requireFlavor("enterprise-admin/unsuspend-user", GitHubFlavor.GHES);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(delete(SUSPEND_USER, username), payload));
    }

    /**
     * Unsuspend user ({@code DELETE /users/{username}/suspended}).
     *
     * @param username the username
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void unsuspendUser(final String username) throws IOException {
        requireFlavor("enterprise-admin/unsuspend-user", GitHubFlavor.GHES);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(delete(SUSPEND_USER, username));
    }
}
