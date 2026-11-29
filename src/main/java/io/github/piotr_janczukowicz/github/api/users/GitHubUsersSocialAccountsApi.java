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

public final class GitHubUsersSocialAccountsApi extends GitHubResourceApi {
    private static final PathTemplate LIST_SOCIAL_ACCOUNTS_FOR_AUTHENTICATED_U =
            PathTemplate.of("/user/social_accounts");
    private static final PathTemplate LIST_SOCIAL_ACCOUNTS_FOR_USER =
            PathTemplate.of("/users/{username}/social_accounts");
    private static final JsonType<List<GitHubSocialAccount>> SOCIAL_ACCOUNT_LIST_TYPE =
            JsonTypes.listOf(GitHubSocialAccount.class);
    private static final GitHubListSpec<GitHubSocialAccount> SOCIAL_ACCOUNT_SPEC =
            GitHubListSpec.pages(SOCIAL_ACCOUNT_LIST_TYPE);

    public GitHubUsersSocialAccountsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List social accounts for authenticated user ({@code GET /user/social_accounts}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSocialAccount> listSocialAccountsForAuthenticatedUser() throws IOException {
        return listSocialAccountsForAuthenticatedUser(GitHubPageRequest.byPage());
    }

    /**
     * List social accounts for authenticated user ({@code GET /user/social_accounts}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSocialAccount> listSocialAccountsForAuthenticatedUser(final GitHubPageRequest request)
            throws IOException {
        requireNonNull(request, "request");
        return pageList(LIST_SOCIAL_ACCOUNTS_FOR_AUTHENTICATED_U, Map.of(), request, SOCIAL_ACCOUNT_SPEC);
    }

    /**
     * Add social account for authenticated user ({@code POST /user/social_accounts}).
     *
     * @param payload the request body
     * @return the items
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubSocialAccount> addSocialAccountForAuthenticatedUser(
            final GitHubUpdateSocialAccountsPayload payload) throws IOException {
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(LIST_SOCIAL_ACCOUNTS_FOR_AUTHENTICATED_U), payload), SOCIAL_ACCOUNT_LIST_TYPE);
    }

    /**
     * Delete social account for authenticated user ({@code DELETE /user/social_accounts}).
     *
     * @param payload the request body
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteSocialAccountForAuthenticatedUser(final GitHubUpdateSocialAccountsPayload payload)
            throws IOException {
        requireNonNull(payload, "payload");
        caller.send(caller.json(delete(LIST_SOCIAL_ACCOUNTS_FOR_AUTHENTICATED_U), payload));
    }

    /**
     * List social accounts for user ({@code GET /users/{username}/social_accounts}).
     *
     * @param username the username
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSocialAccount> listSocialAccountsForUser(final String username) throws IOException {
        return listSocialAccountsForUser(username, GitHubPageRequest.byPage());
    }

    /**
     * List social accounts for user ({@code GET /users/{username}/social_accounts}).
     *
     * @param username the username
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSocialAccount> listSocialAccountsForUser(
            final String username, final GitHubPageRequest request) throws IOException {
        requireNotBlank(username, "username");
        requireNonNull(request, "request");
        return pageList(LIST_SOCIAL_ACCOUNTS_FOR_USER, Map.of(), request, SOCIAL_ACCOUNT_SPEC, username);
    }
}
